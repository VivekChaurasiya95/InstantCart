package com.bureau.devicefingerprint.models.devicedataholder;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001BG\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\tR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/DevicePersonalizationInfo;", "", "availableLocales_", "", "", "defaultLanguage_", "regionOrCountry_", "ringtoneSource_", "timeZone_", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAvailableLocales_", "()Ljava/util/List;", "setAvailableLocales_", "(Ljava/util/List;)V", "getDefaultLanguage_", "()Ljava/lang/String;", "setDefaultLanguage_", "(Ljava/lang/String;)V", "getRegionOrCountry_", "setRegionOrCountry_", "getRingtoneSource_", "setRingtoneSource_", "getTimeZone_", "setTimeZone_", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DevicePersonalizationInfo {
    private List<String> availableLocales_;
    private String defaultLanguage_;
    private String regionOrCountry_;
    private String ringtoneSource_;
    private String timeZone_;

    public /* synthetic */ DevicePersonalizationInfo(List list, String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4);
    }

    public final List<String> getAvailableLocales_() {
        return this.availableLocales_;
    }

    public final String getDefaultLanguage_() {
        return this.defaultLanguage_;
    }

    public final String getRegionOrCountry_() {
        return this.regionOrCountry_;
    }

    public final String getRingtoneSource_() {
        return this.ringtoneSource_;
    }

    public final String getTimeZone_() {
        return this.timeZone_;
    }

    public final void setAvailableLocales_(List<String> list) {
        this.availableLocales_ = list;
    }

    public final void setDefaultLanguage_(String str) {
        this.defaultLanguage_ = str;
    }

    public final void setRegionOrCountry_(String str) {
        this.regionOrCountry_ = str;
    }

    public final void setRingtoneSource_(String str) {
        this.ringtoneSource_ = str;
    }

    public final void setTimeZone_(String str) {
        this.timeZone_ = str;
    }

    public DevicePersonalizationInfo(List<String> list, String str, String str2, String str3, String str4) {
        this.availableLocales_ = list;
        this.defaultLanguage_ = str;
        this.regionOrCountry_ = str2;
        this.ringtoneSource_ = str3;
        this.timeZone_ = str4;
    }

    public DevicePersonalizationInfo() {
        this(null, null, null, null, null, 31, null);
    }
}
