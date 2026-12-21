# Code Review Decisions

This document records review suggestions that were considered and intentionally
not applied, so the reasoning is available to future readers.

## Keep `IpParserUtil` aligned with the JDK source

- Location: [`IpParserUtil.ip2ByteArray`](../library/src/main/java/com/alibaba/dcm/internal/IpParserUtil.java)
- Decision: keep the implementation as-is; do not refactor it for style.
- Reason: the method is copied from the JDK `InetAddress` / `IPAddressUtil`
  implementation. Keeping it close to upstream makes it easier to audit and
  re-sync with JDK changes. Only modify it if a real bug is found.

## Scan the whole `expirySet` when removing a host from the cache

- Location: [`InetAddressCacheUtilForNew.removeHostFromExpirySetOfInetAddress`](../library/src/main/java/com/alibaba/dcm/internal/InetAddressCacheUtilForNew.java)
- Decision: do not stop the scan after removing the first matching entry.
- Reason: in JDK 9+, `expirySet` entries (`CachedAddresses` / `CachedLookup`) are
  ordered by expiry time with a unique id tie-breaker, and
  `setInetAddressCache` puts a new cache value and adds a new `expirySet` entry
  without removing the old one. Multiple entries for the same host can exist.
  Stopping at the first match would leave stale entries in the JVM's `expirySet`
  (especially entries with `NEVER_EXPIRATION`). Scanning the whole set is cheap
  and keeps removal complete.

## Don't introduce a strategy for the new/old InetAddress branching

- Location: [`DnsCacheManipulator`](../library/src/main/java/com/alibaba/dcm/DnsCacheManipulator.java)
- Decision: keep the `if (isNewInetAddressImpl()) { ... } else { ... }` branches.
- Reason: each branch is a single-line static method delegation. A strategy
  object or functional delegate would add an abstraction layer (interface,
  resolution logic, indirection) that costs more than the duplication. The
  repeated pattern is infrastructure boilerplate that is easy to grep and
  modify. Adding a third JDK generation would require editing 6 methods, which
  is acceptable given how simple each edit is.

## Don't deduplicate `getConfig()` across modules

- Location: [`DcmAgent`](../library/src/main/java/com/alibaba/dcm/agent/DcmAgent.java) and [`DcmTool`](../tool/src/main/java/com/alibaba/dcm/tool/DcmTool.java)
- Decision: keep the two `getConfig()` methods separate.
- Reason: they differ in missing-value behavior (`DcmAgent` returns `null`,
  `DcmTool` throws `IllegalStateException`). Sharing the core logic would
  require a utility class in the library module, while each caller would still
  need its own wrapper. Both methods are 6-8 lines, so the shared utility
  overhead outweighs the DRY benefit.

## Don't extract a date format constant

- Location: [`DnsCacheEntry`](../library/src/main/java/com/alibaba/dcm/DnsCacheEntry.java) and [`DcmAgent`](../library/src/main/java/com/alibaba/dcm/agent/DcmAgent.java)
- Decision: keep the format string `"yyyy-MM-dd'T'HH:mm:ss.SSSZ"` inline.
- Reason: the string is 28 characters and used in 3 places across 2 modules.
  Extracting a constant would require cross-module access or duplicating the
  constant itself. The string is short and unlikely to change, so the
  structural cost is not worth it.

## Don't extract constructor-retrieval boilerplate

- Location: [`InetAddressCacheUtilForNew`](../library/src/main/java/com/alibaba/dcm/internal/InetAddressCacheUtilForNew.java) and [`InetAddressCacheUtilForOld`](../library/src/main/java/com/alibaba/dcm/internal/InetAddressCacheUtilForOld.java)
- Decision: keep the per-class double-checked locking constructor lookup.
- Reason: both methods follow the same DCL pattern, but each resolves a
  different class name. A `getFirstDeclaredConstructorOrThrow(Class<?>)` helper
  in `ReflectionUtils` would save 2 lines per call site, but the DCL wrapper
  and class resolution logic must remain per class. The net savings don't
  justify the added indirection.

## Don't replace the cached `Object[]` with a typed inner class

- Location: [`InetAddressCacheUtilForNew`](../library/src/main/java/com/alibaba/dcm/internal/InetAddressCacheUtilForNew.java) and [`InetAddressCacheUtilForOld`](../library/src/main/java/com/alibaba/dcm/internal/InetAddressCacheUtilForOld.java)
- Decision: keep caching the two related fields in a `volatile Object[]`.
- Reason: a typed inner class would prevent index-swapping bugs, but the array
  is created once and read via dedicated getters, the code is internal-only,
  and adding a class increases code volume for marginal safety. The risk of
  swapping `[0]`/`[1]` is low given the getter abstraction.

## Keep `SimpleDateFormat` in `DnsCacheEntry.toString()`

- Location: [`DnsCacheEntry`](../library/src/main/java/com/alibaba/dcm/DnsCacheEntry.java)
- Decision: keep creating `SimpleDateFormat` per `toString()` call.
- Reason: `SimpleDateFormat` is expensive to create, but `toString()` is only
  called in diagnostic/logging paths, never in production hot paths.
  Switching to `DateTimeFormatter` or `ThreadLocal<SimpleDateFormat>` adds
  complexity for negligible performance gain.

## Keep the stream version of `hasDeclaredField()`

- Location: [`ReflectionUtils`](../library/src/main/java/com/alibaba/dcm/internal/ReflectionUtils.java)
- Decision: keep `Arrays.stream().anyMatch()` for the linear search.
- Reason: a for-loop would be marginally faster, but the method is called
  exactly once during `isNewInetAddressImpl()` class-init and then cached. The
  stream version is readable and the one-time cost is negligible.
