package com.alibaba.dcm;

import javax.annotation.concurrent.Immutable;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Objects;

import static java.util.Objects.requireNonNull;

/**
 * DNS cache entry(DNS record).
 *
 * @author Jerry Lee (oldratlee at gmail dot com)
 * @see DnsCache
 */
@Immutable
public final class DnsCacheEntry implements Serializable {
    private static final long serialVersionUID = -7476648934387757732L;

    private final String host;
    private final String[] ips;
    private final long expiration;

    /**
     * Construct a {@link DnsCacheEntry}.
     *
     * @deprecated use {@link #DnsCacheEntry(String, String[], long)} instead
     */
    @Deprecated
    public DnsCacheEntry(String host, String[] ips, Date expiration) {
        this(host, ips, expiration.getTime());
    }

    /**
     * Construct a {@link DnsCacheEntry}.
     *
     * @since 1.6.0
     */
    public DnsCacheEntry(String host, String[] ips, long expiration) {
        if (requireNonNull(host, "host is null").trim().isEmpty()) {
            throw new IllegalArgumentException("host is blank");
        }
        this.host = host;
        this.ips = requireNonNull(ips, "ips is null").clone();
        this.expiration = expiration;
    }

    /**
     * get host name/domain name of DNS cache entry(DNS record).
     */
    public String getHost() {
        return host;
    }

    /**
     * get ips of DNS cache entry(DNS record).
     */
    public String[] getIps() {
        return ips.clone();
    }

    /**
     * Whether this entry has at least one IP address.
     * <p>
     * A negative cache entry (a failed DNS lookup) has no IPs, so this returns
     * {@code false}. Entries read from the JVM DNS cache for successful
     * lookups always have at least one IP.
     */
    public boolean hasIps() {
        return ips.length > 0;
    }

    /**
     * get the first ip of {@link #getIps()}
     *
     * @throws ArrayIndexOutOfBoundsException if this entry has no IPs, i.e. a negative cache entry
     */
    public String getIp() {
        return ips[0];
    }

    /**
     * get the expiration of DNS cache entry(DNS record).
     * <p>
     * return value {@link Long#MAX_VALUE} means "never expiration".
     */
    public Date getExpiration() {
        return new Date(expiration);
    }

    @Override
    public String toString() {
        final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");

        return "DnsCacheEntry{host='" + host + '\'' + ", ips=" + Arrays.toString(ips) +
                ", expiration=" + dateFormat.format(expiration) + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        DnsCacheEntry that = (DnsCacheEntry) o;

        if (expiration != that.expiration) return false;
        if (!Objects.equals(host, that.host)) return false;
        return Arrays.equals(ips, that.ips);
    }

    @Override
    public int hashCode() {
        int result = host.hashCode();
        result = 31 * result + Arrays.hashCode(ips);
        result = 31 * result + Long.hashCode(expiration);
        return result;
    }
}
