package com.bureau.base.models;

import androidx.annotation.Keep;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\u0002\u0010\u0010J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u0085\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\rHÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010 R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010$R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u00067"}, d2 = {"Lcom/bureau/base/models/ApponomicsAppInfo;", "", RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, "", "firstInstallTime", "", "lastUpdateTime", "lastModifiedTime", "stats", "", "appLabel", "installerPackage", "uid", "", "splitApkDirs", "declaredPermissions", "(Ljava/lang/String;JJJLjava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/List;)V", "getAppLabel", "()Ljava/lang/String;", "getDeclaredPermissions", "()Ljava/util/List;", "getFirstInstallTime", "()J", "setFirstInstallTime", "(J)V", "getInstallerPackage", "getLastModifiedTime", "setLastModifiedTime", "getLastUpdateTime", "setLastUpdateTime", "getPackageName", "setPackageName", "(Ljava/lang/String;)V", "getSplitApkDirs", "getStats", "setStats", "(Ljava/util/List;)V", "getUid", "()I", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "base_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ApponomicsAppInfo {

    @NotNull
    private final String appLabel;
    private final List<String> declaredPermissions;
    private long firstInstallTime;
    private final String installerPackage;
    private long lastModifiedTime;
    private long lastUpdateTime;

    @NotNull
    private String packageName;

    @NotNull
    private final List<String> splitApkDirs;
    private List<String> stats;
    private final int uid;

    public ApponomicsAppInfo(@NotNull String str, long j2, long j3, long j4, List<String> list, @NotNull String str2, String str3, int i2, @NotNull List<String> list2, List<String> list3) {
        str.getClass();
        str2.getClass();
        list2.getClass();
        this.packageName = str;
        this.firstInstallTime = j2;
        this.lastUpdateTime = j3;
        this.lastModifiedTime = j4;
        this.stats = list;
        this.appLabel = str2;
        this.installerPackage = str3;
        this.uid = i2;
        this.splitApkDirs = list2;
        this.declaredPermissions = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApponomicsAppInfo copy$default(ApponomicsAppInfo apponomicsAppInfo, String str, long j2, long j3, long j4, List list, String str2, String str3, int i2, List list2, List list3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = apponomicsAppInfo.packageName;
        }
        return apponomicsAppInfo.copy(str, (i3 & 2) != 0 ? apponomicsAppInfo.firstInstallTime : j2, (i3 & 4) != 0 ? apponomicsAppInfo.lastUpdateTime : j3, (i3 & 8) != 0 ? apponomicsAppInfo.lastModifiedTime : j4, (i3 & 16) != 0 ? apponomicsAppInfo.stats : list, (i3 & 32) != 0 ? apponomicsAppInfo.appLabel : str2, (i3 & 64) != 0 ? apponomicsAppInfo.installerPackage : str3, (i3 & 128) != 0 ? apponomicsAppInfo.uid : i2, (i3 & 256) != 0 ? apponomicsAppInfo.splitApkDirs : list2, (i3 & 512) != 0 ? apponomicsAppInfo.declaredPermissions : list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    public final List<String> component10() {
        return this.declaredPermissions;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getFirstInstallTime() {
        return this.firstInstallTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getLastModifiedTime() {
        return this.lastModifiedTime;
    }

    public final List<String> component5() {
        return this.stats;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAppLabel() {
        return this.appLabel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getInstallerPackage() {
        return this.installerPackage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getUid() {
        return this.uid;
    }

    @NotNull
    public final List<String> component9() {
        return this.splitApkDirs;
    }

    @NotNull
    public final ApponomicsAppInfo copy(@NotNull String packageName, long firstInstallTime, long lastUpdateTime, long lastModifiedTime, List<String> stats, @NotNull String appLabel, String installerPackage, int uid, @NotNull List<String> splitApkDirs, List<String> declaredPermissions) {
        packageName.getClass();
        appLabel.getClass();
        splitApkDirs.getClass();
        return new ApponomicsAppInfo(packageName, firstInstallTime, lastUpdateTime, lastModifiedTime, stats, appLabel, installerPackage, uid, splitApkDirs, declaredPermissions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApponomicsAppInfo)) {
            return false;
        }
        ApponomicsAppInfo apponomicsAppInfo = (ApponomicsAppInfo) other;
        return Intrinsics.e(this.packageName, apponomicsAppInfo.packageName) && this.firstInstallTime == apponomicsAppInfo.firstInstallTime && this.lastUpdateTime == apponomicsAppInfo.lastUpdateTime && this.lastModifiedTime == apponomicsAppInfo.lastModifiedTime && Intrinsics.e(this.stats, apponomicsAppInfo.stats) && Intrinsics.e(this.appLabel, apponomicsAppInfo.appLabel) && Intrinsics.e(this.installerPackage, apponomicsAppInfo.installerPackage) && this.uid == apponomicsAppInfo.uid && Intrinsics.e(this.splitApkDirs, apponomicsAppInfo.splitApkDirs) && Intrinsics.e(this.declaredPermissions, apponomicsAppInfo.declaredPermissions);
    }

    @NotNull
    public final String getAppLabel() {
        return this.appLabel;
    }

    public final List<String> getDeclaredPermissions() {
        return this.declaredPermissions;
    }

    public final long getFirstInstallTime() {
        return this.firstInstallTime;
    }

    public final String getInstallerPackage() {
        return this.installerPackage;
    }

    public final long getLastModifiedTime() {
        return this.lastModifiedTime;
    }

    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    @NotNull
    public final List<String> getSplitApkDirs() {
        return this.splitApkDirs;
    }

    public final List<String> getStats() {
        return this.stats;
    }

    public final int getUid() {
        return this.uid;
    }

    public int hashCode() {
        int iC = l.c(l.c(l.c(this.packageName.hashCode() * 31, 31, this.firstInstallTime), 31, this.lastUpdateTime), 31, this.lastModifiedTime);
        List<String> list = this.stats;
        int iB = w.b((iC + (list == null ? 0 : list.hashCode())) * 31, 31, this.appLabel);
        String str = this.installerPackage;
        int iD = l.d(l.b(this.uid, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.splitApkDirs);
        List<String> list2 = this.declaredPermissions;
        return iD + (list2 != null ? list2.hashCode() : 0);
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

    public final void setPackageName(@NotNull String str) {
        str.getClass();
        this.packageName = str;
    }

    public final void setStats(List<String> list) {
        this.stats = list;
    }

    @NotNull
    public String toString() {
        String str = this.packageName;
        long j2 = this.firstInstallTime;
        long j3 = this.lastUpdateTime;
        long j4 = this.lastModifiedTime;
        List<String> list = this.stats;
        String str2 = this.appLabel;
        String str3 = this.installerPackage;
        int i2 = this.uid;
        List<String> list2 = this.splitApkDirs;
        List<String> list3 = this.declaredPermissions;
        StringBuilder sbO = a.o(j2, "ApponomicsAppInfo(packageName=", str, ", firstInstallTime=");
        l.C(j3, ", lastUpdateTime=", ", lastModifiedTime=", sbO);
        sbO.append(j4);
        sbO.append(", stats=");
        sbO.append(list);
        a.z(sbO, ", appLabel=", str2, ", installerPackage=", str3);
        sbO.append(", uid=");
        sbO.append(i2);
        sbO.append(", splitApkDirs=");
        sbO.append(list2);
        sbO.append(", declaredPermissions=");
        sbO.append(list3);
        sbO.append(")");
        return sbO.toString();
    }
}
