package in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup;

import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomePopup;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends HomePopup implements c {
    private AnalyticsData analytics;
    private final b bannerAsset;

    @NotNull
    private final String bannerId;

    @NotNull
    private BusinessLine businessLine;
    private final CrossButton dismissButton;
    private final FrequencyCappingInfo frequencyCappingInfo;
    private Function0<Unit> onDismiss;

    @NotNull
    private String page;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private Long serverTimeStamp;
    private final TextInfoV2 subtitle;
    private final TextInfoV2 title;

    @NotNull
    private final String widgetId;

    public a(String str, String str2, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, CTA cta, CTA cta2, b bVar, CrossButton crossButton, FrequencyCappingInfo frequencyCappingInfo, AnalyticsData analyticsData) {
        str.getClass();
        str2.getClass();
        this.widgetId = str;
        this.bannerId = str2;
        this.title = textInfoV2;
        this.subtitle = textInfoV3;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.bannerAsset = bVar;
        this.dismissButton = crossButton;
        this.frequencyCappingInfo = frequencyCappingInfo;
        this.analytics = analyticsData;
        this.businessLine = BusinessLine.Food;
        this.page = "";
    }

    public final b b() {
        return this.bannerAsset;
    }

    public final String c() {
        return this.bannerId;
    }

    public final FrequencyCappingInfo d() {
        return this.frequencyCappingInfo;
    }

    public final CTA e() {
        return this.primaryCta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.widgetId, aVar.widgetId) && Intrinsics.e(this.bannerId, aVar.bannerId) && Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.subtitle, aVar.subtitle) && Intrinsics.e(this.primaryCta, aVar.primaryCta) && Intrinsics.e(this.secondaryCta, aVar.secondaryCta) && Intrinsics.e(this.bannerAsset, aVar.bannerAsset) && Intrinsics.e(this.dismissButton, aVar.dismissButton) && Intrinsics.e(this.frequencyCappingInfo, aVar.frequencyCappingInfo) && Intrinsics.e(this.analytics, aVar.analytics);
    }

    public final CTA f() {
        return this.secondaryCta;
    }

    public final TextInfoV2 g() {
        return this.subtitle;
    }

    public final TextInfoV2 h() {
        return this.title;
    }

    public final int hashCode() {
        int iB = w.b(this.widgetId.hashCode() * 31, 31, this.bannerId);
        TextInfoV2 textInfoV2 = this.title;
        int iHashCode = (iB + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.subtitle;
        int iHashCode2 = (iHashCode + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode3 = (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode4 = (iHashCode3 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        b bVar = this.bannerAsset;
        int iHashCode5 = (iHashCode4 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        CrossButton crossButton = this.dismissButton;
        int iHashCode6 = (iHashCode5 + (crossButton == null ? 0 : crossButton.hashCode())) * 31;
        FrequencyCappingInfo frequencyCappingInfo = this.frequencyCappingInfo;
        int iHashCode7 = (iHashCode6 + (frequencyCappingInfo == null ? 0 : frequencyCappingInfo.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode7 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final void i(BusinessLine businessLine) {
        businessLine.getClass();
        this.businessLine = businessLine;
    }

    public final void j(Function0 function0) {
        this.onDismiss = function0;
    }

    public final void k(Long l2) {
        this.serverTimeStamp = l2;
    }

    public final String toString() {
        String str = this.widgetId;
        String str2 = this.bannerId;
        TextInfoV2 textInfoV2 = this.title;
        TextInfoV2 textInfoV3 = this.subtitle;
        CTA cta = this.primaryCta;
        CTA cta2 = this.secondaryCta;
        b bVar = this.bannerAsset;
        CrossButton crossButton = this.dismissButton;
        FrequencyCappingInfo frequencyCappingInfo = this.frequencyCappingInfo;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sbW = w.w("MultiCTAPopUpWidget(widgetId=", str, ", bannerId=", str2, ", title=");
        sbW.append(textInfoV2);
        sbW.append(", subtitle=");
        sbW.append(textInfoV3);
        sbW.append(", primaryCta=");
        sbW.append(cta);
        sbW.append(", secondaryCta=");
        sbW.append(cta2);
        sbW.append(", bannerAsset=");
        sbW.append(bVar);
        sbW.append(", dismissButton=");
        sbW.append(crossButton);
        sbW.append(", frequencyCappingInfo=");
        sbW.append(frequencyCappingInfo);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(")");
        return sbW.toString();
    }
}
