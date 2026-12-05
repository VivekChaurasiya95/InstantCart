package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/MaxDeviceDataHolder;", "Lcom/bureau/devicefingerprint/models/devicedataholder/DeviceDataHolder;", "devicePersonalizationInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/DevicePersonalizationInfo;", "deviceSecurityInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/DeviceSecurityInfo;", "encryptionStatus_", "", "sensorsInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/SensorsInfo;", "telecomBaseStationInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/TelecomBaseStationInfo;", "socialEngineeringInfo", "Lcom/bureau/devicefingerprint/models/devicedataholder/SocialEngineeringInfo;", "wifiInfoParameters", "Lcom/bureau/devicefingerprint/models/devicedataholder/WifiInfoParameters;", "(Lcom/bureau/devicefingerprint/models/devicedataholder/DevicePersonalizationInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/DeviceSecurityInfo;Ljava/lang/Integer;Lcom/bureau/devicefingerprint/models/devicedataholder/SensorsInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/TelecomBaseStationInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/SocialEngineeringInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/WifiInfoParameters;)V", "getDevicePersonalizationInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/DevicePersonalizationInfo;", "setDevicePersonalizationInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/DevicePersonalizationInfo;)V", "getDeviceSecurityInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/DeviceSecurityInfo;", "setDeviceSecurityInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/DeviceSecurityInfo;)V", "getEncryptionStatus_", "()Ljava/lang/Integer;", "setEncryptionStatus_", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSensorsInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/SensorsInfo;", "setSensorsInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/SensorsInfo;)V", "getSocialEngineeringInfo", "()Lcom/bureau/devicefingerprint/models/devicedataholder/SocialEngineeringInfo;", "setSocialEngineeringInfo", "(Lcom/bureau/devicefingerprint/models/devicedataholder/SocialEngineeringInfo;)V", "getTelecomBaseStationInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/TelecomBaseStationInfo;", "setTelecomBaseStationInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/TelecomBaseStationInfo;)V", "getWifiInfoParameters", "()Lcom/bureau/devicefingerprint/models/devicedataholder/WifiInfoParameters;", "setWifiInfoParameters", "(Lcom/bureau/devicefingerprint/models/devicedataholder/WifiInfoParameters;)V", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MaxDeviceDataHolder extends DeviceDataHolder {
    private DevicePersonalizationInfo devicePersonalizationInfo_;
    private DeviceSecurityInfo deviceSecurityInfo_;
    private Integer encryptionStatus_;
    private SensorsInfo sensorsInfo_;

    @NotNull
    private SocialEngineeringInfo socialEngineeringInfo;

    @NotNull
    private TelecomBaseStationInfo telecomBaseStationInfo_;

    @NotNull
    private WifiInfoParameters wifiInfoParameters;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxDeviceDataHolder(DevicePersonalizationInfo devicePersonalizationInfo, DeviceSecurityInfo deviceSecurityInfo, Integer num, SensorsInfo sensorsInfo, @NotNull TelecomBaseStationInfo telecomBaseStationInfo, @NotNull SocialEngineeringInfo socialEngineeringInfo, @NotNull WifiInfoParameters wifiInfoParameters) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 8388607, null);
        telecomBaseStationInfo.getClass();
        socialEngineeringInfo.getClass();
        wifiInfoParameters.getClass();
        this.devicePersonalizationInfo_ = devicePersonalizationInfo;
        this.deviceSecurityInfo_ = deviceSecurityInfo;
        this.encryptionStatus_ = num;
        this.sensorsInfo_ = sensorsInfo;
        this.telecomBaseStationInfo_ = telecomBaseStationInfo;
        this.socialEngineeringInfo = socialEngineeringInfo;
        this.wifiInfoParameters = wifiInfoParameters;
    }

    public final DevicePersonalizationInfo getDevicePersonalizationInfo_() {
        return this.devicePersonalizationInfo_;
    }

    public final DeviceSecurityInfo getDeviceSecurityInfo_() {
        return this.deviceSecurityInfo_;
    }

    public final Integer getEncryptionStatus_() {
        return this.encryptionStatus_;
    }

    public final SensorsInfo getSensorsInfo_() {
        return this.sensorsInfo_;
    }

    @NotNull
    public final SocialEngineeringInfo getSocialEngineeringInfo() {
        return this.socialEngineeringInfo;
    }

    @NotNull
    public final TelecomBaseStationInfo getTelecomBaseStationInfo_() {
        return this.telecomBaseStationInfo_;
    }

    @NotNull
    public final WifiInfoParameters getWifiInfoParameters() {
        return this.wifiInfoParameters;
    }

    public final void setDevicePersonalizationInfo_(DevicePersonalizationInfo devicePersonalizationInfo) {
        this.devicePersonalizationInfo_ = devicePersonalizationInfo;
    }

    public final void setDeviceSecurityInfo_(DeviceSecurityInfo deviceSecurityInfo) {
        this.deviceSecurityInfo_ = deviceSecurityInfo;
    }

    public final void setEncryptionStatus_(Integer num) {
        this.encryptionStatus_ = num;
    }

    public final void setSensorsInfo_(SensorsInfo sensorsInfo) {
        this.sensorsInfo_ = sensorsInfo;
    }

    public final void setSocialEngineeringInfo(@NotNull SocialEngineeringInfo socialEngineeringInfo) {
        socialEngineeringInfo.getClass();
        this.socialEngineeringInfo = socialEngineeringInfo;
    }

    public final void setTelecomBaseStationInfo_(@NotNull TelecomBaseStationInfo telecomBaseStationInfo) {
        telecomBaseStationInfo.getClass();
        this.telecomBaseStationInfo_ = telecomBaseStationInfo;
    }

    public final void setWifiInfoParameters(@NotNull WifiInfoParameters wifiInfoParameters) {
        wifiInfoParameters.getClass();
        this.wifiInfoParameters = wifiInfoParameters;
    }

    public MaxDeviceDataHolder() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public /* synthetic */ MaxDeviceDataHolder(DevicePersonalizationInfo devicePersonalizationInfo, DeviceSecurityInfo deviceSecurityInfo, Integer num, SensorsInfo sensorsInfo, TelecomBaseStationInfo telecomBaseStationInfo, SocialEngineeringInfo socialEngineeringInfo, WifiInfoParameters wifiInfoParameters, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : devicePersonalizationInfo, (i2 & 2) != 0 ? null : deviceSecurityInfo, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : sensorsInfo, (i2 & 16) != 0 ? new TelecomBaseStationInfo(null, null, null, null, null, 31, null) : telecomBaseStationInfo, (i2 & 32) != 0 ? new SocialEngineeringInfo(false, 1, null) : socialEngineeringInfo, (i2 & 64) != 0 ? new WifiInfoParameters(null, null, 0, 7, null) : wifiInfoParameters);
    }
}
