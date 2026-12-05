package com.bureau.devicefingerprint.models.devicedataholder;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0016\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000b\"\u0004\b\u0018\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/SettingsInfo;", "", "accessibilityEnabled_", "", "adbEnabled_", "adbConnected", "", "developmentSettingsEnabled_", "httpProxy_", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibilityEnabled_", "()Ljava/lang/String;", "setAccessibilityEnabled_", "(Ljava/lang/String;)V", "getAdbConnected", "()Ljava/lang/Boolean;", "setAdbConnected", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getAdbEnabled_", "setAdbEnabled_", "getDevelopmentSettingsEnabled_", "setDevelopmentSettingsEnabled_", "getHttpProxy_", "setHttpProxy_", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class SettingsInfo {
    private String accessibilityEnabled_;
    private Boolean adbConnected;
    private String adbEnabled_;
    private String developmentSettingsEnabled_;
    private String httpProxy_;

    public /* synthetic */ SettingsInfo(String str, String str2, Boolean bool, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : bool, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4);
    }

    public final String getAccessibilityEnabled_() {
        return this.accessibilityEnabled_;
    }

    public final Boolean getAdbConnected() {
        return this.adbConnected;
    }

    public final String getAdbEnabled_() {
        return this.adbEnabled_;
    }

    public final String getDevelopmentSettingsEnabled_() {
        return this.developmentSettingsEnabled_;
    }

    public final String getHttpProxy_() {
        return this.httpProxy_;
    }

    public final void setAccessibilityEnabled_(String str) {
        this.accessibilityEnabled_ = str;
    }

    public final void setAdbConnected(Boolean bool) {
        this.adbConnected = bool;
    }

    public final void setAdbEnabled_(String str) {
        this.adbEnabled_ = str;
    }

    public final void setDevelopmentSettingsEnabled_(String str) {
        this.developmentSettingsEnabled_ = str;
    }

    public final void setHttpProxy_(String str) {
        this.httpProxy_ = str;
    }

    public SettingsInfo(String str, String str2, Boolean bool, String str3, String str4) {
        this.accessibilityEnabled_ = str;
        this.adbEnabled_ = str2;
        this.adbConnected = bool;
        this.developmentSettingsEnabled_ = str3;
        this.httpProxy_ = str4;
    }

    public SettingsInfo() {
        this(null, null, null, null, null, 31, null);
    }
}
