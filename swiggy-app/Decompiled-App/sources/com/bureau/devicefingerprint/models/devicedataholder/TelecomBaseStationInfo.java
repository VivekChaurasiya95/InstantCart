package com.bureau.devicefingerprint.models.devicedataholder;

import androidx.compose.ui.unit.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/TelecomBaseStationInfo;", "", "type", "", "mcc_", "mnc_", "lac_", "cid_", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCid_", "()Ljava/lang/String;", "getLac_", "getMcc_", "getMnc_", "getType", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TelecomBaseStationInfo {

    @NotNull
    private final String cid_;

    @NotNull
    private final String lac_;

    @NotNull
    private final String mcc_;

    @NotNull
    private final String mnc_;

    @NotNull
    private final String type;

    public /* synthetic */ TelecomBaseStationInfo(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5);
    }

    @NotNull
    public final String getCid_() {
        return this.cid_;
    }

    @NotNull
    public final String getLac_() {
        return this.lac_;
    }

    @NotNull
    public final String getMcc_() {
        return this.mcc_;
    }

    @NotNull
    public final String getMnc_() {
        return this.mnc_;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public TelecomBaseStationInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        a.w(str, str2, str3, str4, str5);
        this.type = str;
        this.mcc_ = str2;
        this.mnc_ = str3;
        this.lac_ = str4;
        this.cid_ = str5;
    }

    public TelecomBaseStationInfo() {
        this(null, null, null, null, null, 31, null);
    }
}
