package in.swiggy.android.tejas.feature.fyibanner.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.fyibanner.model.FYIBannerTypes;
import in.swiggy.android.tejas.commons.feature.fyibanner.model.TextLine;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.listing.fyibanner.model.FreeDeliveryInfoData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final AnalyticsData analyticsData;

    @NotNull
    private final FYIBannerTypes bannerType;

    @NotNull
    private final String color;
    private final boolean crossButton;
    private final CTA cta;
    private final FrequencyCappingInfo frequencyCapping;

    @NotNull
    private final String id;

    @NotNull
    private final String imageId;

    @NotNull
    private final String inLineImageId;
    private final FreeDeliveryInfoData info;

    @NotNull
    private final String leftImageId;

    @NotNull
    private final String rightImageId;

    @NotNull
    private final TextLine subtitle;

    @NotNull
    private final TextLine title;

    public a(String str, String str2, FYIBannerTypes fYIBannerTypes, TextLine textLine, TextLine textLine2, boolean z, FreeDeliveryInfoData freeDeliveryInfoData, CTA cta, String str3, String str4, String str5, String str6, FrequencyCappingInfo frequencyCappingInfo, AnalyticsData analyticsData) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        this.id = str;
        this.color = str2;
        this.bannerType = fYIBannerTypes;
        this.title = textLine;
        this.subtitle = textLine2;
        this.crossButton = z;
        this.info = freeDeliveryInfoData;
        this.cta = cta;
        this.imageId = str3;
        this.leftImageId = str4;
        this.rightImageId = str5;
        this.inLineImageId = str6;
        this.frequencyCapping = frequencyCappingInfo;
        this.analyticsData = analyticsData;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final FYIBannerTypes b() {
        return this.bannerType;
    }

    public final String c() {
        return this.color;
    }

    public final boolean d() {
        return this.crossButton;
    }

    public final CTA e() {
        return this.cta;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.id, aVar.id) && Intrinsics.e(this.color, aVar.color) && this.bannerType == aVar.bannerType && Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.subtitle, aVar.subtitle) && this.crossButton == aVar.crossButton && Intrinsics.e(this.info, aVar.info) && Intrinsics.e(this.cta, aVar.cta) && Intrinsics.e(this.imageId, aVar.imageId) && Intrinsics.e(this.leftImageId, aVar.leftImageId) && Intrinsics.e(this.rightImageId, aVar.rightImageId) && Intrinsics.e(this.inLineImageId, aVar.inLineImageId) && Intrinsics.e(this.frequencyCapping, aVar.frequencyCapping) && Intrinsics.e(this.analyticsData, aVar.analyticsData);
    }

    public final FrequencyCappingInfo f() {
        return this.frequencyCapping;
    }

    public final String g() {
        return this.id;
    }

    public final String h() {
        return this.imageId;
    }

    public final int hashCode() {
        int iC = w.c((this.subtitle.hashCode() + ((this.title.hashCode() + ((this.bannerType.hashCode() + w.b(this.id.hashCode() * 31, 31, this.color)) * 31)) * 31)) * 31, 31, this.crossButton);
        FreeDeliveryInfoData freeDeliveryInfoData = this.info;
        int iHashCode = (iC + (freeDeliveryInfoData == null ? 0 : freeDeliveryInfoData.hashCode())) * 31;
        CTA cta = this.cta;
        int iB = w.b(w.b(w.b(w.b((iHashCode + (cta == null ? 0 : cta.hashCode())) * 31, 31, this.imageId), 31, this.leftImageId), 31, this.rightImageId), 31, this.inLineImageId);
        FrequencyCappingInfo frequencyCappingInfo = this.frequencyCapping;
        int iHashCode2 = (iB + (frequencyCappingInfo == null ? 0 : frequencyCappingInfo.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode2 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String i() {
        return this.inLineImageId;
    }

    public final FreeDeliveryInfoData j() {
        return this.info;
    }

    public final String k() {
        return this.leftImageId;
    }

    public final String l() {
        return this.rightImageId;
    }

    public final TextLine m() {
        return this.subtitle;
    }

    public final TextLine n() {
        return this.title;
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.color;
        FYIBannerTypes fYIBannerTypes = this.bannerType;
        TextLine textLine = this.title;
        TextLine textLine2 = this.subtitle;
        boolean z = this.crossButton;
        FreeDeliveryInfoData freeDeliveryInfoData = this.info;
        CTA cta = this.cta;
        String str3 = this.imageId;
        String str4 = this.leftImageId;
        String str5 = this.rightImageId;
        String str6 = this.inLineImageId;
        FrequencyCappingInfo frequencyCappingInfo = this.frequencyCapping;
        AnalyticsData analyticsData = this.analyticsData;
        StringBuilder sbW = w.w("FYIBannerData(id=", str, ", color=", str2, ", bannerType=");
        sbW.append(fYIBannerTypes);
        sbW.append(", title=");
        sbW.append(textLine);
        sbW.append(", subtitle=");
        sbW.append(textLine2);
        sbW.append(", crossButton=");
        sbW.append(z);
        sbW.append(", info=");
        sbW.append(freeDeliveryInfoData);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", imageId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", leftImageId=", str4, ", rightImageId=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", inLineImageId=", str6, ", frequencyCapping=");
        sbW.append(frequencyCappingInfo);
        sbW.append(", analyticsData=");
        sbW.append(analyticsData);
        sbW.append(")");
        return sbW.toString();
    }
}
