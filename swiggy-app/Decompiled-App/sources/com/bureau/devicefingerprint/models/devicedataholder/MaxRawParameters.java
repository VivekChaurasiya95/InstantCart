package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b!\u0018\u0000 (2\u00020\u0001:\u0001(B\u0087\u0001\b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!¨\u0006)"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/MaxRawParameters;", "Lcom/bureau/devicefingerprint/models/devicedataholder/RawParameters;", "batteryLevel", "", "batteryTemperatureInCentigrade", "", "batteryVoltage", "buildId", "", "buildTime", "carrierCountry", "carrierName", "dnsIp", "kernelArch", "kernelName", "brightness", "(ILjava/lang/Float;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getBatteryLevel", "()I", "setBatteryLevel", "(I)V", "getBatteryTemperatureInCentigrade", "()Ljava/lang/Float;", "setBatteryTemperatureInCentigrade", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getBatteryVoltage", "()Ljava/lang/Integer;", "setBatteryVoltage", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getBrightness", "getBuildId", "()Ljava/lang/String;", "getBuildTime", "getCarrierCountry", "getCarrierName", "getDnsIp", "getKernelArch", "getKernelName", "Companion", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MaxRawParameters extends RawParameters {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private int batteryLevel;
    private Float batteryTemperatureInCentigrade;
    private Integer batteryVoltage;
    private final int brightness;
    private final String buildId;
    private final String buildTime;
    private final String carrierCountry;
    private final String carrierName;
    private final String dnsIp;
    private final String kernelArch;
    private final String kernelName;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u008f\u0001\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0013\u001a\u00020\u0007¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/MaxRawParameters$Companion;", "", "()V", "toMaxRawParameters", "Lcom/bureau/devicefingerprint/models/devicedataholder/MaxRawParameters;", "Lcom/bureau/devicefingerprint/models/devicedataholder/RawParameters;", "batteryLevel", "", "batteryTemperatureInCentigrade", "", "batteryVoltage", "buildId", "", "buildTime", "carrierCountry", "carrierName", "dnsIp", "kernelArch", "kernelName", "brightness", "(Lcom/bureau/devicefingerprint/models/devicedataholder/RawParameters;ILjava/lang/Float;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lcom/bureau/devicefingerprint/models/devicedataholder/MaxRawParameters;", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ MaxRawParameters toMaxRawParameters$default(Companion companion, RawParameters rawParameters, int i2, Float f2, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = -1;
            }
            return companion.toMaxRawParameters(rawParameters, i2, (i4 & 2) != 0 ? null : f2, (i4 & 4) != 0 ? null : num, (i4 & 8) != 0 ? null : str, (i4 & 16) != 0 ? null : str2, (i4 & 32) != 0 ? null : str3, (i4 & 64) != 0 ? null : str4, (i4 & 128) != 0 ? null : str5, (i4 & 256) != 0 ? null : str6, (i4 & 512) == 0 ? str7 : null, (i4 & 1024) != 0 ? -1 : i3);
        }

        @NotNull
        public final MaxRawParameters toMaxRawParameters(@NotNull RawParameters rawParameters, int i2, Float f2, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3) {
            rawParameters.getClass();
            MaxRawParameters maxRawParameters = new MaxRawParameters(i2, f2, num, str, str2, str3, str4, str5, str6, str7, i3, null);
            maxRawParameters.setFreeInternalStorageSpace(rawParameters.getFreeInternalStorageSpace());
            return maxRawParameters;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ MaxRawParameters(int i2, Float f2, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? -1 : i2, (i4 & 2) != 0 ? null : f2, (i4 & 4) != 0 ? null : num, (i4 & 8) != 0 ? null : str, (i4 & 16) != 0 ? null : str2, (i4 & 32) != 0 ? null : str3, (i4 & 64) != 0 ? null : str4, (i4 & 128) != 0 ? null : str5, (i4 & 256) != 0 ? null : str6, (i4 & 512) != 0 ? null : str7, (i4 & 1024) != 0 ? -1 : i3);
    }

    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    public final Float getBatteryTemperatureInCentigrade() {
        return this.batteryTemperatureInCentigrade;
    }

    public final Integer getBatteryVoltage() {
        return this.batteryVoltage;
    }

    public final int getBrightness() {
        return this.brightness;
    }

    public final String getBuildId() {
        return this.buildId;
    }

    public final String getBuildTime() {
        return this.buildTime;
    }

    public final String getCarrierCountry() {
        return this.carrierCountry;
    }

    public final String getCarrierName() {
        return this.carrierName;
    }

    public final String getDnsIp() {
        return this.dnsIp;
    }

    public final String getKernelArch() {
        return this.kernelArch;
    }

    public final String getKernelName() {
        return this.kernelName;
    }

    public final void setBatteryLevel(int i2) {
        this.batteryLevel = i2;
    }

    public final void setBatteryTemperatureInCentigrade(Float f2) {
        this.batteryTemperatureInCentigrade = f2;
    }

    public final void setBatteryVoltage(Integer num) {
        this.batteryVoltage = num;
    }

    private MaxRawParameters(int i2, Float f2, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3) {
        super(0L, 1, null);
        this.batteryLevel = i2;
        this.batteryTemperatureInCentigrade = f2;
        this.batteryVoltage = num;
        this.buildId = str;
        this.buildTime = str2;
        this.carrierCountry = str3;
        this.carrierName = str4;
        this.dnsIp = str5;
        this.kernelArch = str6;
        this.kernelName = str7;
        this.brightness = i3;
    }

    public /* synthetic */ MaxRawParameters(int i2, Float f2, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, f2, num, str, str2, str3, str4, str5, str6, str7, i3);
    }
}
