package com.bureau.devicefingerprint.models.devicedataholder;

import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b+\u0018\u0000 -2\u00020\u0001:\u0001-B£\u0001\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0010R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0014R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010\u0014R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010\u0014¨\u0006."}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/MaxSettingsInfo;", "Lcom/bureau/devicefingerprint/models/devicedataholder/SettingsInfo;", "alarmAlertPath_", "", "dataRoamingEnabled_", "dateFormat_", "defaultInputMethod_", "endButtonBehaviour_", "fontScale_", "rttCallingMode_", "screenOffTimeout_", "textAutoPunctuate_", "textAutoReplaceEnable_", "touchExplorationEnabled_", "transitionAnimationScale_", "windowAnimationScale_", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlarmAlertPath_", "()Ljava/lang/String;", "setAlarmAlertPath_", "(Ljava/lang/String;)V", "getDataRoamingEnabled_", "setDataRoamingEnabled_", "getDateFormat_", "setDateFormat_", "getDefaultInputMethod_", "setDefaultInputMethod_", "getEndButtonBehaviour_", "setEndButtonBehaviour_", "getFontScale_", "setFontScale_", "getRttCallingMode_", "setRttCallingMode_", "getScreenOffTimeout_", "setScreenOffTimeout_", "getTextAutoPunctuate_", "setTextAutoPunctuate_", "getTextAutoReplaceEnable_", "setTextAutoReplaceEnable_", "getTouchExplorationEnabled_", "setTouchExplorationEnabled_", "getTransitionAnimationScale_", "setTransitionAnimationScale_", "getWindowAnimationScale_", "setWindowAnimationScale_", "Companion", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MaxSettingsInfo extends SettingsInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private String alarmAlertPath_;
    private String dataRoamingEnabled_;
    private String dateFormat_;
    private String defaultInputMethod_;
    private String endButtonBehaviour_;
    private String fontScale_;
    private String rttCallingMode_;
    private String screenOffTimeout_;
    private String textAutoPunctuate_;
    private String textAutoReplaceEnable_;
    private String touchExplorationEnabled_;
    private String transitionAnimationScale_;
    private String windowAnimationScale_;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J¦\u0001\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007¨\u0006\u0014"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/MaxSettingsInfo$Companion;", "", "()V", "toMaxSettingsInfo", "Lcom/bureau/devicefingerprint/models/devicedataholder/MaxSettingsInfo;", "Lcom/bureau/devicefingerprint/models/devicedataholder/SettingsInfo;", "alarmAlertPath_", "", "dataRoamingEnabled_", "dateFormat_", "defaultInputMethod_", "endButtonBehaviour_", "fontScale_", "rttCallingMode_", "screenOffTimeout_", "textAutoPunctuate_", "textAutoReplaceEnable_", "touchExplorationEnabled_", "transitionAnimationScale_", "windowAnimationScale_", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final MaxSettingsInfo toMaxSettingsInfo(@NotNull SettingsInfo settingsInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
            settingsInfo.getClass();
            MaxSettingsInfo maxSettingsInfo = new MaxSettingsInfo(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, null);
            maxSettingsInfo.setAccessibilityEnabled_(settingsInfo.getAccessibilityEnabled_());
            maxSettingsInfo.setAdbEnabled_(settingsInfo.getAdbEnabled_());
            maxSettingsInfo.setAdbConnected(settingsInfo.getAdbConnected());
            maxSettingsInfo.setDevelopmentSettingsEnabled_(settingsInfo.getDevelopmentSettingsEnabled_());
            maxSettingsInfo.setHttpProxy_(settingsInfo.getHttpProxy_());
            return maxSettingsInfo;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ MaxSettingsInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? null : str8, (i2 & 256) != 0 ? null : str9, (i2 & 512) != 0 ? null : str10, (i2 & 1024) != 0 ? null : str11, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str12, (i2 & 4096) != 0 ? null : str13);
    }

    public final String getAlarmAlertPath_() {
        return this.alarmAlertPath_;
    }

    public final String getDataRoamingEnabled_() {
        return this.dataRoamingEnabled_;
    }

    public final String getDateFormat_() {
        return this.dateFormat_;
    }

    public final String getDefaultInputMethod_() {
        return this.defaultInputMethod_;
    }

    public final String getEndButtonBehaviour_() {
        return this.endButtonBehaviour_;
    }

    public final String getFontScale_() {
        return this.fontScale_;
    }

    public final String getRttCallingMode_() {
        return this.rttCallingMode_;
    }

    public final String getScreenOffTimeout_() {
        return this.screenOffTimeout_;
    }

    public final String getTextAutoPunctuate_() {
        return this.textAutoPunctuate_;
    }

    public final String getTextAutoReplaceEnable_() {
        return this.textAutoReplaceEnable_;
    }

    public final String getTouchExplorationEnabled_() {
        return this.touchExplorationEnabled_;
    }

    public final String getTransitionAnimationScale_() {
        return this.transitionAnimationScale_;
    }

    public final String getWindowAnimationScale_() {
        return this.windowAnimationScale_;
    }

    public final void setAlarmAlertPath_(String str) {
        this.alarmAlertPath_ = str;
    }

    public final void setDataRoamingEnabled_(String str) {
        this.dataRoamingEnabled_ = str;
    }

    public final void setDateFormat_(String str) {
        this.dateFormat_ = str;
    }

    public final void setDefaultInputMethod_(String str) {
        this.defaultInputMethod_ = str;
    }

    public final void setEndButtonBehaviour_(String str) {
        this.endButtonBehaviour_ = str;
    }

    public final void setFontScale_(String str) {
        this.fontScale_ = str;
    }

    public final void setRttCallingMode_(String str) {
        this.rttCallingMode_ = str;
    }

    public final void setScreenOffTimeout_(String str) {
        this.screenOffTimeout_ = str;
    }

    public final void setTextAutoPunctuate_(String str) {
        this.textAutoPunctuate_ = str;
    }

    public final void setTextAutoReplaceEnable_(String str) {
        this.textAutoReplaceEnable_ = str;
    }

    public final void setTouchExplorationEnabled_(String str) {
        this.touchExplorationEnabled_ = str;
    }

    public final void setTransitionAnimationScale_(String str) {
        this.transitionAnimationScale_ = str;
    }

    public final void setWindowAnimationScale_(String str) {
        this.windowAnimationScale_ = str;
    }

    private MaxSettingsInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        super(null, null, null, null, null, 31, null);
        this.alarmAlertPath_ = str;
        this.dataRoamingEnabled_ = str2;
        this.dateFormat_ = str3;
        this.defaultInputMethod_ = str4;
        this.endButtonBehaviour_ = str5;
        this.fontScale_ = str6;
        this.rttCallingMode_ = str7;
        this.screenOffTimeout_ = str8;
        this.textAutoPunctuate_ = str9;
        this.textAutoReplaceEnable_ = str10;
        this.touchExplorationEnabled_ = str11;
        this.transitionAnimationScale_ = str12;
        this.windowAnimationScale_ = str13;
    }

    public /* synthetic */ MaxSettingsInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13);
    }
}
