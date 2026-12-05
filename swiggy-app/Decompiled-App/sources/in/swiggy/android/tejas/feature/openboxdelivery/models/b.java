package in.swiggy.android.tejas.feature.openboxdelivery.models;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final AnalyticsData analyticsContext;

    @NotNull
    private final String backgroundImageId;
    private final CTA ctaLink;

    @NotNull
    private final String itemId;

    @NotNull
    private final String itemImageId;
    private final StylizedText otp;

    @NotNull
    private final a otpStatus;
    private final boolean showItemDivider;
    private final StylizedText subtitle;
    private final StylizedText title;

    public b(String str, StylizedText stylizedText, StylizedText stylizedText2, StylizedText stylizedText3, String str2, String str3, AnalyticsData analyticsData, CTA cta, a aVar, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        aVar.getClass();
        this.itemId = str;
        this.title = stylizedText;
        this.subtitle = stylizedText2;
        this.otp = stylizedText3;
        this.itemImageId = str2;
        this.backgroundImageId = str3;
        this.analyticsContext = analyticsData;
        this.ctaLink = cta;
        this.otpStatus = aVar;
        this.showItemDivider = z;
    }

    public final AnalyticsData a() {
        return this.analyticsContext;
    }

    public final String b() {
        return this.backgroundImageId;
    }

    public final CTA c() {
        return this.ctaLink;
    }

    public final String d() {
        return this.itemImageId;
    }

    public final StylizedText e() {
        return this.otp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.itemId, bVar.itemId) && Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.subtitle, bVar.subtitle) && Intrinsics.e(this.otp, bVar.otp) && Intrinsics.e(this.itemImageId, bVar.itemImageId) && Intrinsics.e(this.backgroundImageId, bVar.backgroundImageId) && Intrinsics.e(this.analyticsContext, bVar.analyticsContext) && Intrinsics.e(this.ctaLink, bVar.ctaLink) && Intrinsics.e(this.otpStatus, bVar.otpStatus) && this.showItemDivider == bVar.showItemDivider;
    }

    public final a f() {
        return this.otpStatus;
    }

    public final boolean g() {
        return this.showItemDivider;
    }

    public final StylizedText h() {
        return this.subtitle;
    }

    public final int hashCode() {
        int iHashCode = this.itemId.hashCode() * 31;
        StylizedText stylizedText = this.title;
        int iHashCode2 = (iHashCode + (stylizedText == null ? 0 : stylizedText.hashCode())) * 31;
        StylizedText stylizedText2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (stylizedText2 == null ? 0 : stylizedText2.hashCode())) * 31;
        StylizedText stylizedText3 = this.otp;
        int iB = w.b(w.b((iHashCode3 + (stylizedText3 == null ? 0 : stylizedText3.hashCode())) * 31, 31, this.itemImageId), 31, this.backgroundImageId);
        AnalyticsData analyticsData = this.analyticsContext;
        int iHashCode4 = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        CTA cta = this.ctaLink;
        int iHashCode5 = cta != null ? cta.hashCode() : 0;
        return Boolean.hashCode(this.showItemDivider) + ((this.otpStatus.hashCode() + ((iHashCode4 + iHashCode5) * 31)) * 31);
    }

    public final StylizedText i() {
        return this.title;
    }

    public final String toString() {
        String str = this.itemId;
        StylizedText stylizedText = this.title;
        StylizedText stylizedText2 = this.subtitle;
        StylizedText stylizedText3 = this.otp;
        String str2 = this.itemImageId;
        String str3 = this.backgroundImageId;
        AnalyticsData analyticsData = this.analyticsContext;
        CTA cta = this.ctaLink;
        a aVar = this.otpStatus;
        boolean z = this.showItemDivider;
        StringBuilder sb = new StringBuilder("TrackOBDItemData(itemId=");
        sb.append(str);
        sb.append(", title=");
        sb.append(stylizedText);
        sb.append(", subtitle=");
        sb.append(stylizedText2);
        sb.append(", otp=");
        sb.append(stylizedText3);
        sb.append(", itemImageId=");
        androidx.compose.ui.unit.a.z(sb, str2, ", backgroundImageId=", str3, ", analyticsContext=");
        sb.append(analyticsData);
        sb.append(", ctaLink=");
        sb.append(cta);
        sb.append(", otpStatus=");
        sb.append(aVar);
        sb.append(", showItemDivider=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }
}
