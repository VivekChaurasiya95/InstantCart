package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u001f\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0004\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/MaxBatteryInfo;", "Lcom/bureau/devicefingerprint/models/devicedataholder/BatteryInfo;", "batteryHealth_", "", "isCharging_", "", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getBatteryHealth_", "()Ljava/lang/String;", "setBatteryHealth_", "(Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "setCharging_", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "Companion", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MaxBatteryInfo extends BatteryInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private String batteryHealth_;
    private Boolean isCharging_;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J'\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/MaxBatteryInfo$Companion;", "", "()V", "toMaxBatteryInfo", "Lcom/bureau/devicefingerprint/models/devicedataholder/MaxBatteryInfo;", "Lcom/bureau/devicefingerprint/models/devicedataholder/BatteryInfo;", "batteryHealth_", "", "isCharging_", "", "(Lcom/bureau/devicefingerprint/models/devicedataholder/BatteryInfo;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/bureau/devicefingerprint/models/devicedataholder/MaxBatteryInfo;", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ MaxBatteryInfo toMaxBatteryInfo$default(Companion companion, BatteryInfo batteryInfo, String str, Boolean bool, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = null;
            }
            if ((i2 & 2) != 0) {
                bool = null;
            }
            return companion.toMaxBatteryInfo(batteryInfo, str, bool);
        }

        @NotNull
        public final MaxBatteryInfo toMaxBatteryInfo(@NotNull BatteryInfo batteryInfo, String str, Boolean bool) {
            batteryInfo.getClass();
            MaxBatteryInfo maxBatteryInfo = new MaxBatteryInfo(str, bool, null);
            maxBatteryInfo.setBatteryCapacity_(batteryInfo.getBatteryCapacity_());
            return maxBatteryInfo;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ MaxBatteryInfo(String str, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : bool);
    }

    public final String getBatteryHealth_() {
        return this.batteryHealth_;
    }

    /* JADX INFO: renamed from: isCharging_, reason: from getter */
    public final Boolean getIsCharging_() {
        return this.isCharging_;
    }

    public final void setBatteryHealth_(String str) {
        this.batteryHealth_ = str;
    }

    public final void setCharging_(Boolean bool) {
        this.isCharging_ = bool;
    }

    private MaxBatteryInfo(String str, Boolean bool) {
        super(null, 1, null);
        this.batteryHealth_ = str;
        this.isCharging_ = bool;
    }

    public /* synthetic */ MaxBatteryInfo(String str, Boolean bool, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bool);
    }
}
