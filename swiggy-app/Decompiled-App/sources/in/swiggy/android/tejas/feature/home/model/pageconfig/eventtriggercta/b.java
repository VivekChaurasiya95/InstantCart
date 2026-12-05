package in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomePopup;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends HomePopup {
    private final String adjoiningText;
    private final String adjoiningTextIcon;
    private final AnalyticsData analytics;
    private final in.swiggy.android.tejas.commons.gradient.b ctaBgGradient;

    @NotNull
    private final String ctaText;

    @NotNull
    private final String ctaTextColorToken;

    @NotNull
    private final EventTriggerCtaConfigModel$EventTriggerCtaType ctaType;

    @NotNull
    private final String deeplink;

    @NotNull
    private final String dragIconImageId;

    @NotNull
    private final String eventName;
    private final boolean isDisabled;
    private final boolean showSeparator;

    @NotNull
    private final String subText;

    @NotNull
    private final String subTextColorToken;
    private final in.swiggy.android.tejas.commons.gradient.b widgetBgGradient;

    public b(String str, String str2, String str3, in.swiggy.android.tejas.commons.gradient.b bVar, String str4, String str5, in.swiggy.android.tejas.commons.gradient.b bVar2, EventTriggerCtaConfigModel$EventTriggerCtaType eventTriggerCtaConfigModel$EventTriggerCtaType, String str6, String str7, String str8, String str9, boolean z, boolean z2, AnalyticsData analyticsData) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        eventTriggerCtaConfigModel$EventTriggerCtaType.getClass();
        str6.getClass();
        str7.getClass();
        this.ctaText = str;
        this.ctaTextColorToken = str2;
        this.dragIconImageId = str3;
        this.ctaBgGradient = bVar;
        this.subText = str4;
        this.subTextColorToken = str5;
        this.widgetBgGradient = bVar2;
        this.ctaType = eventTriggerCtaConfigModel$EventTriggerCtaType;
        this.deeplink = str6;
        this.eventName = str7;
        this.adjoiningTextIcon = str8;
        this.adjoiningText = str9;
        this.showSeparator = z;
        this.isDisabled = z2;
        this.analytics = analyticsData;
    }

    public final String b() {
        return this.adjoiningText;
    }

    public final String c() {
        return this.adjoiningTextIcon;
    }

    public final AnalyticsData d() {
        return this.analytics;
    }

    public final in.swiggy.android.tejas.commons.gradient.b e() {
        return this.ctaBgGradient;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.ctaText, bVar.ctaText) && Intrinsics.e(this.ctaTextColorToken, bVar.ctaTextColorToken) && Intrinsics.e(this.dragIconImageId, bVar.dragIconImageId) && Intrinsics.e(this.ctaBgGradient, bVar.ctaBgGradient) && Intrinsics.e(this.subText, bVar.subText) && Intrinsics.e(this.subTextColorToken, bVar.subTextColorToken) && Intrinsics.e(this.widgetBgGradient, bVar.widgetBgGradient) && this.ctaType == bVar.ctaType && Intrinsics.e(this.deeplink, bVar.deeplink) && Intrinsics.e(this.eventName, bVar.eventName) && Intrinsics.e(this.adjoiningTextIcon, bVar.adjoiningTextIcon) && Intrinsics.e(this.adjoiningText, bVar.adjoiningText) && this.showSeparator == bVar.showSeparator && this.isDisabled == bVar.isDisabled && Intrinsics.e(this.analytics, bVar.analytics);
    }

    public final String f() {
        return this.ctaText;
    }

    public final String g() {
        return this.ctaTextColorToken;
    }

    public final EventTriggerCtaConfigModel$EventTriggerCtaType h() {
        return this.ctaType;
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.ctaText.hashCode() * 31, 31, this.ctaTextColorToken), 31, this.dragIconImageId);
        in.swiggy.android.tejas.commons.gradient.b bVar = this.ctaBgGradient;
        int iB2 = w.b(w.b((iB + (bVar == null ? 0 : bVar.hashCode())) * 31, 31, this.subText), 31, this.subTextColorToken);
        in.swiggy.android.tejas.commons.gradient.b bVar2 = this.widgetBgGradient;
        int iB3 = w.b(w.b((this.ctaType.hashCode() + ((iB2 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31)) * 31, 31, this.deeplink), 31, this.eventName);
        String str = this.adjoiningTextIcon;
        int iHashCode = (iB3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.adjoiningText;
        int iC = w.c(w.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.showSeparator), 31, this.isDisabled);
        AnalyticsData analyticsData = this.analytics;
        return iC + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String i() {
        return this.deeplink;
    }

    public final String j() {
        return this.dragIconImageId;
    }

    public final String k() {
        return this.eventName;
    }

    public final boolean l() {
        return this.showSeparator;
    }

    public final String m() {
        return this.subText;
    }

    public final String n() {
        return this.subTextColorToken;
    }

    public final in.swiggy.android.tejas.commons.gradient.b o() {
        return this.widgetBgGradient;
    }

    public final boolean p() {
        return this.isDisabled;
    }

    public final String toString() {
        String str = this.ctaText;
        String str2 = this.ctaTextColorToken;
        String str3 = this.dragIconImageId;
        in.swiggy.android.tejas.commons.gradient.b bVar = this.ctaBgGradient;
        String str4 = this.subText;
        String str5 = this.subTextColorToken;
        in.swiggy.android.tejas.commons.gradient.b bVar2 = this.widgetBgGradient;
        EventTriggerCtaConfigModel$EventTriggerCtaType eventTriggerCtaConfigModel$EventTriggerCtaType = this.ctaType;
        String str6 = this.deeplink;
        String str7 = this.eventName;
        String str8 = this.adjoiningTextIcon;
        String str9 = this.adjoiningText;
        boolean z = this.showSeparator;
        boolean z2 = this.isDisabled;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sbW = w.w("EventTriggerCtaConfigModel(ctaText=", str, ", ctaTextColorToken=", str2, ", dragIconImageId=");
        sbW.append(str3);
        sbW.append(", ctaBgGradient=");
        sbW.append(bVar);
        sbW.append(", subText=");
        androidx.compose.ui.unit.a.z(sbW, str4, ", subTextColorToken=", str5, ", widgetBgGradient=");
        sbW.append(bVar2);
        sbW.append(", ctaType=");
        sbW.append(eventTriggerCtaConfigModel$EventTriggerCtaType);
        sbW.append(", deeplink=");
        androidx.compose.ui.unit.a.z(sbW, str6, ", eventName=", str7, ", adjoiningTextIcon=");
        androidx.compose.ui.unit.a.z(sbW, str8, ", adjoiningText=", str9, ", showSeparator=");
        com.airbnb.lottie.compose.a.A(sbW, z, ", isDisabled=", z2, ", analytics=");
        return x0.m(sbW, analyticsData, ")");
    }
}
