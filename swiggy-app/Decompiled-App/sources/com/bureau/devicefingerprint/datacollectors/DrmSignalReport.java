package com.bureau.devicefingerprint.datacollectors;

import androidx.annotation.Keep;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001BÃ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\u0002\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001fR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\b\n\u0000\u001a\u0004\b0\u0010(R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\b\n\u0000\u001a\u0004\b1\u0010(R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001f¨\u00065"}, d2 = {"Lcom/bureau/devicefingerprint/datacollectors/DrmSignalReport;", "", "dpv", "", "dpvt", "", "dpvnd", "dpvndt", "dpd", "dpdt", "sa", "sat", "chdcp", "", "chdcpT", "mhdcp", "mhdcpT", "ssl", "sslT", "ks", "", "ksT", "ssi", "", "ssiT", "se", "er", "(Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;JLjava/lang/String;JIJIJIJLjava/util/Map;JLjava/util/List;JLjava/util/List;Ljava/util/List;)V", "getChdcp", "()I", "getChdcpT", "()J", "getDpd", "()Ljava/lang/String;", "getDpdt", "getDpv", "getDpvnd", "getDpvndt", "getDpvt", "getEr", "()Ljava/util/List;", "getKs", "()Ljava/util/Map;", "getKsT", "getMhdcp", "getMhdcpT", "getSa", "getSat", "getSe", "getSsi", "getSsiT", "getSsl", "getSslT", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DrmSignalReport {
    private final int chdcp;
    private final long chdcpT;

    @NotNull
    private final String dpd;
    private final long dpdt;

    @NotNull
    private final String dpv;

    @NotNull
    private final String dpvnd;
    private final long dpvndt;
    private final long dpvt;

    @NotNull
    private final List<String> er;

    @NotNull
    private final Map<String, String> ks;
    private final long ksT;
    private final int mhdcp;
    private final long mhdcpT;

    @NotNull
    private final String sa;
    private final long sat;

    @NotNull
    private final List<String> se;

    @NotNull
    private final List<String> ssi;
    private final long ssiT;
    private final int ssl;
    private final long sslT;

    public DrmSignalReport(@NotNull String str, long j2, @NotNull String str2, long j3, @NotNull String str3, long j4, @NotNull String str4, long j5, int i2, long j6, int i3, long j7, int i4, long j8, @NotNull Map<String, String> map, long j9, @NotNull List<String> list, long j10, @NotNull List<String> list2, @NotNull List<String> list3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        map.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.dpv = str;
        this.dpvt = j2;
        this.dpvnd = str2;
        this.dpvndt = j3;
        this.dpd = str3;
        this.dpdt = j4;
        this.sa = str4;
        this.sat = j5;
        this.chdcp = i2;
        this.chdcpT = j6;
        this.mhdcp = i3;
        this.mhdcpT = j7;
        this.ssl = i4;
        this.sslT = j8;
        this.ks = map;
        this.ksT = j9;
        this.ssi = list;
        this.ssiT = j10;
        this.se = list2;
        this.er = list3;
    }

    public final int getChdcp() {
        return this.chdcp;
    }

    public final long getChdcpT() {
        return this.chdcpT;
    }

    @NotNull
    public final String getDpd() {
        return this.dpd;
    }

    public final long getDpdt() {
        return this.dpdt;
    }

    @NotNull
    public final String getDpv() {
        return this.dpv;
    }

    @NotNull
    public final String getDpvnd() {
        return this.dpvnd;
    }

    public final long getDpvndt() {
        return this.dpvndt;
    }

    public final long getDpvt() {
        return this.dpvt;
    }

    @NotNull
    public final List<String> getEr() {
        return this.er;
    }

    @NotNull
    public final Map<String, String> getKs() {
        return this.ks;
    }

    public final long getKsT() {
        return this.ksT;
    }

    public final int getMhdcp() {
        return this.mhdcp;
    }

    public final long getMhdcpT() {
        return this.mhdcpT;
    }

    @NotNull
    public final String getSa() {
        return this.sa;
    }

    public final long getSat() {
        return this.sat;
    }

    @NotNull
    public final List<String> getSe() {
        return this.se;
    }

    @NotNull
    public final List<String> getSsi() {
        return this.ssi;
    }

    public final long getSsiT() {
        return this.ssiT;
    }

    public final int getSsl() {
        return this.ssl;
    }

    public final long getSslT() {
        return this.sslT;
    }
}
