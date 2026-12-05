package in.swiggy.android.tejas.feature.menu.offer.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final AnalyticsData analyticsData;

    @NotNull
    private final String couponCode;

    @NotNull
    private final String description;

    @NotNull
    private final String descriptionTextColor;
    private final long expiryTime;

    @NotNull
    private final String header;
    private final String headerColor;
    private final LabelFont headerFont;

    @NotNull
    private final String logoBottom;

    @NotNull
    private final String logoTop;

    @NotNull
    private final ArrayList<String> offerIds;
    private final String offerLogo;

    @NotNull
    private final String offerTag;

    @NotNull
    private final String offerTagColor;

    @NotNull
    private final String offerType;
    private final String primaryDescription;

    @NotNull
    private final String restId;

    @NotNull
    private final String secondaryDiscountCallout;
    private final boolean showExpiryTimer;

    public b(String str, String str2, String str3, String str4, String str5, ArrayList arrayList, long j2, boolean z, String str6, String str7, String str8, String str9, String str10, String str11, String str12, AnalyticsData analyticsData, String str13, LabelFont labelFont, String str14) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        androidx.compose.ui.unit.a.w(str6, str7, str8, str9, str10);
        str11.getClass();
        this.header = str;
        this.offerTag = str2;
        this.offerTagColor = str3;
        this.logoTop = str4;
        this.logoBottom = str5;
        this.offerIds = arrayList;
        this.expiryTime = j2;
        this.showExpiryTimer = z;
        this.couponCode = str6;
        this.description = str7;
        this.descriptionTextColor = str8;
        this.secondaryDiscountCallout = str9;
        this.restId = str10;
        this.offerType = str11;
        this.offerLogo = str12;
        this.analyticsData = analyticsData;
        this.primaryDescription = str13;
        this.headerFont = labelFont;
        this.headerColor = str14;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final String b() {
        return this.description;
    }

    public final String c() {
        return this.descriptionTextColor;
    }

    public final long d() {
        return this.expiryTime;
    }

    public final String e() {
        return this.header;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.header, bVar.header) && Intrinsics.e(this.offerTag, bVar.offerTag) && Intrinsics.e(this.offerTagColor, bVar.offerTagColor) && Intrinsics.e(this.logoTop, bVar.logoTop) && Intrinsics.e(this.logoBottom, bVar.logoBottom) && Intrinsics.e(this.offerIds, bVar.offerIds) && this.expiryTime == bVar.expiryTime && this.showExpiryTimer == bVar.showExpiryTimer && Intrinsics.e(this.couponCode, bVar.couponCode) && Intrinsics.e(this.description, bVar.description) && Intrinsics.e(this.descriptionTextColor, bVar.descriptionTextColor) && Intrinsics.e(this.secondaryDiscountCallout, bVar.secondaryDiscountCallout) && Intrinsics.e(this.restId, bVar.restId) && Intrinsics.e(this.offerType, bVar.offerType) && Intrinsics.e(this.offerLogo, bVar.offerLogo) && Intrinsics.e(this.analyticsData, bVar.analyticsData) && Intrinsics.e(this.primaryDescription, bVar.primaryDescription) && this.headerFont == bVar.headerFont && Intrinsics.e(this.headerColor, bVar.headerColor);
    }

    public final String f() {
        return this.headerColor;
    }

    public final LabelFont g() {
        return this.headerFont;
    }

    public final String h() {
        return this.logoBottom;
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(w.b(w.b(w.b(w.c(l.c((this.offerIds.hashCode() + w.b(w.b(w.b(w.b(this.header.hashCode() * 31, 31, this.offerTag), 31, this.offerTagColor), 31, this.logoTop), 31, this.logoBottom)) * 31, 31, this.expiryTime), 31, this.showExpiryTimer), 31, this.couponCode), 31, this.description), 31, this.descriptionTextColor), 31, this.secondaryDiscountCallout), 31, this.restId), 31, this.offerType);
        String str = this.offerLogo;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str2 = this.primaryDescription;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LabelFont labelFont = this.headerFont;
        int iHashCode4 = (iHashCode3 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        String str3 = this.headerColor;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String i() {
        return this.logoTop;
    }

    public final ArrayList j() {
        return this.offerIds;
    }

    public final String k() {
        return this.offerLogo;
    }

    public final String l() {
        return this.offerTag;
    }

    public final String m() {
        return this.offerTagColor;
    }

    public final String n() {
        return this.offerType;
    }

    public final String o() {
        return this.primaryDescription;
    }

    public final String p() {
        return this.restId;
    }

    public final String q() {
        return this.secondaryDiscountCallout;
    }

    public final boolean r() {
        return this.showExpiryTimer;
    }

    public final String toString() {
        String str = this.header;
        String str2 = this.offerTag;
        String str3 = this.offerTagColor;
        String str4 = this.logoTop;
        String str5 = this.logoBottom;
        ArrayList<String> arrayList = this.offerIds;
        long j2 = this.expiryTime;
        boolean z = this.showExpiryTimer;
        String str6 = this.couponCode;
        String str7 = this.description;
        String str8 = this.descriptionTextColor;
        String str9 = this.secondaryDiscountCallout;
        String str10 = this.restId;
        String str11 = this.offerType;
        String str12 = this.offerLogo;
        AnalyticsData analyticsData = this.analyticsData;
        String str13 = this.primaryDescription;
        LabelFont labelFont = this.headerFont;
        String str14 = this.headerColor;
        StringBuilder sbW = w.w("LoudOffer(header=", str, ", offerTag=", str2, ", offerTagColor=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", logoTop=", str4, ", logoBottom=");
        sbW.append(str5);
        sbW.append(", offerIds=");
        sbW.append(arrayList);
        sbW.append(", expiryTime=");
        sbW.append(j2);
        sbW.append(", showExpiryTimer=");
        sbW.append(z);
        androidx.compose.ui.unit.a.z(sbW, ", couponCode=", str6, ", description=", str7);
        androidx.compose.ui.unit.a.z(sbW, ", descriptionTextColor=", str8, ", secondaryDiscountCallout=", str9);
        androidx.compose.ui.unit.a.z(sbW, ", restId=", str10, ", offerType=", str11);
        sbW.append(", offerLogo=");
        sbW.append(str12);
        sbW.append(", analyticsData=");
        sbW.append(analyticsData);
        sbW.append(", primaryDescription=");
        sbW.append(str13);
        sbW.append(", headerFont=");
        sbW.append(labelFont);
        return w.p(sbW, ", headerColor=", str14, ")");
    }
}
