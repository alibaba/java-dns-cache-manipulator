# 🎓 Developer Guide

<p align="center">
<a href="https://github.com/alibaba/java-dns-cache-manipulator/actions/workflows/ci.yaml"><img src="https://img.shields.io/github/actions/workflow/status/alibaba/java-dns-cache-manipulator/ci.yaml?branch=main&logo=github&logoColor=white&label=fast%20ci" alt="Fast Build CI"></a>
<a href="https://github.com/alibaba/java-dns-cache-manipulator/actions/workflows/strong_ci.yaml"><img src="https://img.shields.io/github/actions/workflow/status/alibaba/java-dns-cache-manipulator/strong_ci.yaml?branch=main&logo=github&logoColor=white&label=strong%20ci" alt="Strong Build CI"></a>
<a href="https://codecov.io/gh/alibaba/java-dns-cache-manipulator/branch/main"><img src="https://img.shields.io/codecov/c/github/alibaba/java-dns-cache-manipulator/main?logo=codecov&logoColor=white" alt="Coverage Status"></a>
<a href="https://openjdk.java.net/"><img src="https://img.shields.io/badge/Java-8+-339933?logo=openjdk&logoColor=white" alt="Java support"></a>
<a href="https://www.apache.org/licenses/LICENSE-2.0.html"><img src="https://img.shields.io/github/license/alibaba/java-dns-cache-manipulator?color=4D7A97&logo=apache" alt="License"></a>
<a href="https://central.sonatype.com/artifact/com.alibaba/dns-cache-manipulator"><img src="https://img.shields.io/maven-central/v/com.alibaba/dns-cache-manipulator?color=2d545e&logo=apache-maven&logoColor=white" alt="Maven Central"></a>
<a href="https://github.com/alibaba/java-dns-cache-manipulator/releases"><img src="https://img.shields.io/github/release/alibaba/java-dns-cache-manipulator.svg?logo=data:image/svg%2bxml;base64,PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIGlkPSJtZGktcm9ja2V0LWxhdW5jaCIgdmlld0JveD0iMCAwIDI0IDI0IiBmaWxsPSIjZmZmZmZmIj48cGF0aCBkPSJNMTMuMTMgMjIuMTlMMTEuNSAxOC4zNkMxMy4wNyAxNy43OCAxNC41NCAxNyAxNS45IDE2LjA5TDEzLjEzIDIyLjE5TTUuNjQgMTIuNUwxLjgxIDEwLjg3TDcuOTEgOC4xQzcgOS40NiA2LjIyIDEwLjkzIDUuNjQgMTIuNU0yMS42MSAyLjM5QzIxLjYxIDIuMzkgMTYuNjYgLjI2OSAxMSA1LjkzQzguODEgOC4xMiA3LjUgMTAuNTMgNi42NSAxMi42NEM2LjM3IDEzLjM5IDYuNTYgMTQuMjEgNy4xMSAxNC43N0w5LjI0IDE2Ljg5QzkuNzkgMTcuNDUgMTAuNjEgMTcuNjMgMTEuMzYgMTcuMzVDMTMuNSAxNi41MyAxNS44OCAxNS4xOSAxOC4wNyAxM0MyMy43MyA3LjM0IDIxLjYxIDIuMzkgMjEuNjEgMi4zOU0xNC41NCA5LjQ2QzEzLjc2IDguNjggMTMuNzYgNy40MSAxNC41NCA2LjYzUzE2LjU5IDUuODUgMTcuMzcgNi42M0MxOC4xNCA3LjQxIDE4LjE1IDguNjggMTcuMzcgOS40NkMxNi41OSAxMC4yNCAxNS4zMiAxMC4yNCAxNC41NCA5LjQ2TTguODggMTYuNTNMNy40NyAxNS4xMkw4Ljg4IDE2LjUzTTYuMjQgMjJMOS44OCAxOC4zNkM5LjU0IDE4LjI3IDkuMjEgMTguMTIgOC45MSAxNy45MUw0LjgzIDIySDYuMjRNMiAyMkgzLjQxTDguMTggMTcuMjRMNi43NiAxNS44M0wyIDIwLjU5VjIyTTIgMTkuMTdMNi4wOSAxNS4wOUM1Ljg4IDE0Ljc5IDUuNzMgMTQuNDcgNS42NCAxNC4xMkwyIDE3Ljc2VjE5LjE3WiIgLz48L3N2Zz4%3D" alt="GitHub release"></a>
<a href="https://alibaba.github.io/java-dns-cache-manipulator/apidocs/"><img src="https://img.shields.io/github/release/alibaba/java-dns-cache-manipulator?label=javadoc&logo=data:image/svg%2bxml;base64,PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIGlkPSJtZGktYm9vay1vcGVuLXZhcmlhbnQiIHZpZXdCb3g9IjAgMCAyNCAyNCIgZmlsbD0iI2ZmZmZmZiI%2BPHBhdGggZD0iTTEyIDIxLjVDMTAuNjUgMjAuNjUgOC4yIDIwIDYuNSAyMEM0Ljg1IDIwIDMuMTUgMjAuMyAxLjc1IDIxLjA1QzEuNjUgMjEuMSAxLjYgMjEuMSAxLjUgMjEuMUMxLjI1IDIxLjEgMSAyMC44NSAxIDIwLjZWNkMxLjYgNS41NSAyLjI1IDUuMjUgMyA1QzQuMTEgNC42NSA1LjMzIDQuNSA2LjUgNC41QzguNDUgNC41IDEwLjU1IDQuOSAxMiA2QzEzLjQ1IDQuOSAxNS41NSA0LjUgMTcuNSA0LjVDMTguNjcgNC41IDE5Ljg5IDQuNjUgMjEgNUMyMS43NSA1LjI1IDIyLjQgNS41NSAyMyA2VjIwLjZDMjMgMjAuODUgMjIuNzUgMjEuMSAyMi41IDIxLjFDMjIuNCAyMS4xIDIyLjM1IDIxLjEgMjIuMjUgMjEuMDVDMjAuODUgMjAuMyAxOS4xNSAyMCAxNy41IDIwQzE1LjggMjAgMTMuMzUgMjAuNjUgMTIgMjEuNU0xMiA4VjE5LjVDMTMuMzUgMTguNjUgMTUuOCAxOCAxNy41IDE4QzE4LjcgMTggMTkuOSAxOC4xNSAyMSAxOC41VjdDMTkuOSA2LjY1IDE4LjcgNi41IDE3LjUgNi41QzE1LjggNi41IDEzLjM1IDcuMTUgMTIgOE0xMyAxMS41QzE0LjExIDEwLjgyIDE1LjYgMTAuNSAxNy41IDEwLjVDMTguNDEgMTAuNSAxOS4yNiAxMC41OSAyMCAxMC43OFY5LjIzQzE5LjEzIDkuMDggMTguMjkgOSAxNy41IDlDMTUuNzMgOSAxNC4yMyA5LjI4IDEzIDkuODRWMTEuNU0xNy41IDExLjY3QzE1Ljc5IDExLjY3IDE0LjI5IDExLjkzIDEzIDEyLjQ2VjE0LjE1QzE0LjExIDEzLjUgMTUuNiAxMy4xNiAxNy41IDEzLjE2QzE4LjU0IDEzLjE2IDE5LjM4IDEzLjI0IDIwIDEzLjRWMTEuOUMxOS4xMyAxMS43NCAxOC4yOSAxMS42NyAxNy41IDExLjY3TTIwIDE0LjU3QzE5LjEzIDE0LjQxIDE4LjI5IDE0LjMzIDE3LjUgMTQuMzNDMTUuNjcgMTQuMzMgMTQuMTcgMTQuNiAxMyAxNS4xM1YxNi44MkMxNC4xMSAxNi4xNiAxNS42IDE1LjgzIDE3LjUgMTUuODNDMTguNTQgMTUuODMgMTkuMzggMTUuOTEgMjAgMTYuMDdWMTQuNTdaIiAvPjwvc3ZnPg%3D%3D" alt="Javadocs"></a>
<a href="https://github.com/alibaba/java-dns-cache-manipulator/stargazers"><img src="https://img.shields.io/github/stars/alibaba/java-dns-cache-manipulator?style=flat" alt="GitHub Stars"></a>
<a href="https://github.com/alibaba/java-dns-cache-manipulator/fork"><img src="https://img.shields.io/github/forks/alibaba/java-dns-cache-manipulator?style=flat" alt="GitHub Forks"></a>
<a href="https://github.com/alibaba/java-dns-cache-manipulator/issues"><img src="https://img.shields.io/github/issues/alibaba/java-dns-cache-manipulator" alt="GitHub issues"></a>
<a href="https://github.com/alibaba/java-dns-cache-manipulator/network/dependents"><img src="https://badgen.net/github/dependents-repo/alibaba/java-dns-cache-manipulator?label=user%20repos" alt="user repos"></a>
<a href="https://github.com/alibaba/java-dns-cache-manipulator/graphs/contributors"><img src="https://img.shields.io/github/contributors/alibaba/java-dns-cache-manipulator" alt="GitHub Contributors"></a>
<a href="https://github.com/alibaba/java-dns-cache-manipulator"><img src="https://img.shields.io/github/repo-size/alibaba/java-dns-cache-manipulator" alt="GitHub repo size"></a>
<a href="https://gitpod.io/#https://github.com/alibaba/java-dns-cache-manipulator"><img src="https://img.shields.io/badge/Gitpod-ready to code-339933?label=gitpod&logo=gitpod&logoColor=white" alt="gitpod: Ready to Code"></a>
<a href="https://github.com/alibaba/java-dns-cache-manipulator/releases/download/v1.8.4/dcm-1.8.4.tar.gz"><img src="https://img.shields.io/github/downloads/alibaba/java-dns-cache-manipulator/v1.8.4/dcm-1.8.4.tar.gz.svg?logo=data:image/svg%2bxml;base64,PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIGlkPSJtZGktdHJheS1hcnJvdy1kb3duIiB2aWV3Qm94PSIwIDAgMjQgMjQiIGZpbGw9IiNmZmZmZmYiPjxwYXRoIGQ9Ik0yIDEySDRWMTdIMjBWMTJIMjJWMTdDMjIgMTguMTEgMjEuMTEgMTkgMjAgMTlINEMyLjkgMTkgMiAxOC4xMSAyIDE3VjEyTTEyIDE1TDE3LjU1IDkuNTRMMTYuMTMgOC4xM0wxMyAxMS4yNVYySDExVjExLjI1TDcuODggOC4xM0w2LjQ2IDkuNTVMMTIgMTVaIiAvPjwvc3ZnPg%3D%3D" alt="GitHub release download - dcm.tar.gz)"></a>
</p>

## How to set the DNS Cache of `JVM` safely

The DNS Cache of the JVM is maintained in the private field of the InetAddress class and is set by reflection. For specific implementation, see


- [`InetAddressCacheUtilCommons.java`](../library/src/main/java/com/alibaba/dcm/internal/InetAddressCacheUtilCommons.java)
- [`InetAddressCacheUtilForOld.java`](../library/src/main/java/com/alibaba/dcm/internal/InetAddressCacheUtilForOld.java)
- [`InetAddressCacheUtilForNew.java`](../library/src/main/java/com/alibaba/dcm/internal/InetAddressCacheUtilForNew.java)

Pay attention to the thread safety of setting the DNS Cache of JVM
The DNS Cache of the JVM is obviously shared globally, so the setting is guaranteed to be thread-safe and there is no concurrency problem.

Taking JDK 8 as an example, by looking at the implementation of the InetAddress class, it can be determined that thread safety is ensured by the synchronized block with the addressCache field as the lock.

The key code is as follows:

```java
/*
 * Cache the given hostname and addresses.
 */
private static void cacheAddresses(String hostname,
                                   InetAddress[] addresses,
                                   boolean success) {
    hostname = hostname.toLowerCase();
    synchronized (addressCache) {
        cacheInitIfNeeded();
        if (success) {
            addressCache.put(hostname, addresses);
        } else {
            negativeCache.put(hostname, addresses);
        }
    }
}
```

In the [`InetAddressCacheUtilForOld`](../library/src/main/java/com/alibaba/dcm/internal/InetAddressCacheUtilForOld.java) class, the read and write to the DNS Cache also consistently adds a synchronized block with `addressCache` field as the lock to ensure thread safety.

## Need test different `JDK` versions

The implementation of this library uses the non-public API of the `JDK`, and different `JDK` implementations will be different, that is, compatible logic is required, and different versions of `JDK` are tested to ensure functionality.

The LTS `JDK` versions(8/11/17) and recent versions are tested , other `JDK` versions should work properly.

## 📚 Related Resources

- The source code of the class `InetAddress`:
    - `JDK 8` [`InetAddress`](https://github.com/openjdk/jdk8u/blob/master/jdk/src/share/classes/java/net/InetAddress.java)
    - `JDK 9` [`InetAddress`](https://github.com/openjdk/jdk9/blob/master/jdk/src/java.base/share/classes/java/net/InetAddress.java)
    - `JDK 11` [`InetAddress`](https://github.com/openjdk/jdk11u/blob/master/src/java.base/share/classes/java/net/InetAddress.java)
- [`JVM Networking Properties` - `java docs`](http://docs.oracle.com/javase/8/docs/technotes/guides/net/properties.html)
- [Domain Name System - wikipedia](http://en.wikipedia.org/wiki/Domain_Name_System)
- `Java DNS` FAQ
    - [`Java DNS cache` viewer - stackoverflow](http://stackoverflow.com/questions/1835421/java-dns-cache-viewer)
    - [Disable `DNS caching`](http://www.rgagnon.com/javadetails/java-0445.html)
    - [FileOutput Node - Java DNS caching pitfall - quick clarification and tips](https://www.ibm.com/developerworks/community/blogs/aimsupport/entry/fileoutput_node_dns_caching_pitfall?lang=en)
- The [`javahost`](https://github.com/tanhaichao/javahost) project of [`@tanhaichao`](https://github.com/tanhaichao) (Thanks for your work!)
    - The solution of how to set up Java DNS Cache comes from this project. When I first encountered the host binding problem in the continuous integration project, I also used the project to solve it 👍
