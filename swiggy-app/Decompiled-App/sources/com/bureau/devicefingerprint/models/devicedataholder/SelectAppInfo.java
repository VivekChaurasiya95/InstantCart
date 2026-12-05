package com.bureau.devicefingerprint.models.devicedataholder;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0012\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\u0002\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/SelectAppInfo;", "", RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, "", "firstInstallTime", "", "lastUpdateTime", "lastModifiedTime", "stats", "", "(Ljava/lang/String;JJJLjava/util/List;)V", "getFirstInstallTime", "()J", "setFirstInstallTime", "(J)V", "getLastModifiedTime", "setLastModifiedTime", "getLastUpdateTime", "setLastUpdateTime", "getPackageName", "()Ljava/lang/String;", "setPackageName", "(Ljava/lang/String;)V", "getStats", "()Ljava/util/List;", "setStats", "(Ljava/util/List;)V", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SelectAppInfo {
    private long firstInstallTime;
    private long lastModifiedTime;
    private long lastUpdateTime;
    private String packageName;
    private List<String> stats;

    public /* synthetic */ SelectAppInfo(String str, long j2, long j3, long j4, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? -1L : j2, (i2 & 4) != 0 ? -1L : j3, (i2 & 8) != 0 ? -1L : j4, (i2 & 16) != 0 ? null : list);
    }

    public final long getFirstInstallTime() {
        return this.firstInstallTime;
    }

    public final long getLastModifiedTime() {
        return this.lastModifiedTime;
    }

    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final List<String> getStats() {
        return this.stats;
    }

    public final void setFirstInstallTime(long j2) {
        this.firstInstallTime = j2;
    }

    public final void setLastModifiedTime(long j2) {
        this.lastModifiedTime = j2;
    }

    public final void setLastUpdateTime(long j2) {
        this.lastUpdateTime = j2;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setStats(List<String> list) {
        this.stats = list;
    }

    public SelectAppInfo(String str, long j2, long j3, long j4, List<String> list) {
        this.packageName = str;
        this.firstInstallTime = j2;
        this.lastUpdateTime = j3;
        this.lastModifiedTime = j4;
        this.stats = list;
    }

    public SelectAppInfo() {
        this(null, 0L, 0L, 0L, null, 31, null);
    }
}
