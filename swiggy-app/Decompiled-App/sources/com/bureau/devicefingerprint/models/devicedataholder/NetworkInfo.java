package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\u0018\u00002\u00020\u0001Bc\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\n\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0006\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\t\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/NetworkInfo;", "", "ethernetMACAddress_", "", "iPV4_", "iPV6_", "isVpnConnected_", "", "wifiMacAddress_", "isWifiConnected_", "isCellularConnected_", "networkType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "getEthernetMACAddress_", "()Ljava/lang/String;", "setEthernetMACAddress_", "(Ljava/lang/String;)V", "getIPV4_", "setIPV4_", "getIPV6_", "setIPV6_", "()Ljava/lang/Boolean;", "setCellularConnected_", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setVpnConnected_", "setWifiConnected_", "getNetworkType", "setNetworkType", "getWifiMacAddress_", "setWifiMacAddress_", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NetworkInfo {
    private String ethernetMACAddress_;
    private String iPV4_;
    private String iPV6_;
    private Boolean isCellularConnected_;
    private Boolean isVpnConnected_;
    private Boolean isWifiConnected_;

    @NotNull
    private String networkType;
    private String wifiMacAddress_;

    public /* synthetic */ NetworkInfo(String str, String str2, String str3, Boolean bool, String str4, Boolean bool2, Boolean bool3, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : bool, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : bool2, (i2 & 64) != 0 ? null : bool3, (i2 & 128) != 0 ? "" : str5);
    }

    public final String getEthernetMACAddress_() {
        return this.ethernetMACAddress_;
    }

    public final String getIPV4_() {
        return this.iPV4_;
    }

    public final String getIPV6_() {
        return this.iPV6_;
    }

    @NotNull
    public final String getNetworkType() {
        return this.networkType;
    }

    public final String getWifiMacAddress_() {
        return this.wifiMacAddress_;
    }

    /* JADX INFO: renamed from: isCellularConnected_, reason: from getter */
    public final Boolean getIsCellularConnected_() {
        return this.isCellularConnected_;
    }

    /* JADX INFO: renamed from: isVpnConnected_, reason: from getter */
    public final Boolean getIsVpnConnected_() {
        return this.isVpnConnected_;
    }

    /* JADX INFO: renamed from: isWifiConnected_, reason: from getter */
    public final Boolean getIsWifiConnected_() {
        return this.isWifiConnected_;
    }

    public final void setCellularConnected_(Boolean bool) {
        this.isCellularConnected_ = bool;
    }

    public final void setEthernetMACAddress_(String str) {
        this.ethernetMACAddress_ = str;
    }

    public final void setIPV4_(String str) {
        this.iPV4_ = str;
    }

    public final void setIPV6_(String str) {
        this.iPV6_ = str;
    }

    public final void setNetworkType(@NotNull String str) {
        str.getClass();
        this.networkType = str;
    }

    public final void setVpnConnected_(Boolean bool) {
        this.isVpnConnected_ = bool;
    }

    public final void setWifiConnected_(Boolean bool) {
        this.isWifiConnected_ = bool;
    }

    public final void setWifiMacAddress_(String str) {
        this.wifiMacAddress_ = str;
    }

    public NetworkInfo(String str, String str2, String str3, Boolean bool, String str4, Boolean bool2, Boolean bool3, @NotNull String str5) {
        str5.getClass();
        this.ethernetMACAddress_ = str;
        this.iPV4_ = str2;
        this.iPV6_ = str3;
        this.isVpnConnected_ = bool;
        this.wifiMacAddress_ = str4;
        this.isWifiConnected_ = bool2;
        this.isCellularConnected_ = bool3;
        this.networkType = str5;
    }

    public NetworkInfo() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }
}
