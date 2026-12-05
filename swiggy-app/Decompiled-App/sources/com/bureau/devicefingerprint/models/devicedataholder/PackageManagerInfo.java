package com.bureau.devicefingerprint.models.devicedataholder;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0002\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0002\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016¨\u0006#"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/PackageManagerInfo;", "", "isPackageDebuggable_", "", "packageVersion_", "", "clientAppInstallTime", "", "selectedAppsInfo", "", "Lcom/bureau/devicefingerprint/models/devicedataholder/SelectAppInfo;", "missingSystemApps", "extraSystemApps", "Lcom/bureau/devicefingerprint/models/devicedataholder/BApplicationInfo;", "(Ljava/lang/Boolean;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;)V", "getClientAppInstallTime", "()J", "setClientAppInstallTime", "(J)V", "getExtraSystemApps", "()Ljava/util/List;", "setExtraSystemApps", "(Ljava/util/List;)V", "()Ljava/lang/Boolean;", "setPackageDebuggable_", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getMissingSystemApps", "setMissingSystemApps", "getPackageVersion_", "()Ljava/lang/String;", "setPackageVersion_", "(Ljava/lang/String;)V", "getSelectedAppsInfo", "setSelectedAppsInfo", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PackageManagerInfo {
    private long clientAppInstallTime;

    @NotNull
    private List<BApplicationInfo> extraSystemApps;
    private Boolean isPackageDebuggable_;

    @NotNull
    private List<String> missingSystemApps;
    private String packageVersion_;
    private List<SelectAppInfo> selectedAppsInfo;

    public PackageManagerInfo(Boolean bool, String str, long j2, List list, List list2, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : bool, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? -1L : j2, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? EmptyList.f87280a : list2, (i2 & 32) != 0 ? EmptyList.f87280a : list3);
    }

    public final long getClientAppInstallTime() {
        return this.clientAppInstallTime;
    }

    @NotNull
    public final List<BApplicationInfo> getExtraSystemApps() {
        return this.extraSystemApps;
    }

    @NotNull
    public final List<String> getMissingSystemApps() {
        return this.missingSystemApps;
    }

    public final String getPackageVersion_() {
        return this.packageVersion_;
    }

    public final List<SelectAppInfo> getSelectedAppsInfo() {
        return this.selectedAppsInfo;
    }

    /* JADX INFO: renamed from: isPackageDebuggable_, reason: from getter */
    public final Boolean getIsPackageDebuggable_() {
        return this.isPackageDebuggable_;
    }

    public final void setClientAppInstallTime(long j2) {
        this.clientAppInstallTime = j2;
    }

    public final void setExtraSystemApps(@NotNull List<BApplicationInfo> list) {
        list.getClass();
        this.extraSystemApps = list;
    }

    public final void setMissingSystemApps(@NotNull List<String> list) {
        list.getClass();
        this.missingSystemApps = list;
    }

    public final void setPackageDebuggable_(Boolean bool) {
        this.isPackageDebuggable_ = bool;
    }

    public final void setPackageVersion_(String str) {
        this.packageVersion_ = str;
    }

    public final void setSelectedAppsInfo(List<SelectAppInfo> list) {
        this.selectedAppsInfo = list;
    }

    public PackageManagerInfo(Boolean bool, String str, long j2, List<SelectAppInfo> list, @NotNull List<String> list2, @NotNull List<BApplicationInfo> list3) {
        list2.getClass();
        list3.getClass();
        this.isPackageDebuggable_ = bool;
        this.packageVersion_ = str;
        this.clientAppInstallTime = j2;
        this.selectedAppsInfo = list;
        this.missingSystemApps = list2;
        this.extraSystemApps = list3;
    }

    public PackageManagerInfo() {
        this(null, null, 0L, null, null, null, 63, null);
    }
}
