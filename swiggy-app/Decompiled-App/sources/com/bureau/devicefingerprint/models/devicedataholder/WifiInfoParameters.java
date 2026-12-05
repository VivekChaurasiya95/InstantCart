package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/WifiInfoParameters;", "", "SSID", "", "BSSID", "RSSI", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getBSSID", "()Ljava/lang/String;", "getRSSI", "()I", "getSSID", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WifiInfoParameters {

    @NotNull
    private final String BSSID;
    private final int RSSI;

    @NotNull
    private final String SSID;

    public /* synthetic */ WifiInfoParameters(String str, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? -1 : i2);
    }

    @NotNull
    public final String getBSSID() {
        return this.BSSID;
    }

    public final int getRSSI() {
        return this.RSSI;
    }

    @NotNull
    public final String getSSID() {
        return this.SSID;
    }

    public WifiInfoParameters(@NotNull String str, @NotNull String str2, int i2) {
        str.getClass();
        str2.getClass();
        this.SSID = str;
        this.BSSID = str2;
        this.RSSI = i2;
    }

    public WifiInfoParameters() {
        this(null, null, 0, 7, null);
    }
}
