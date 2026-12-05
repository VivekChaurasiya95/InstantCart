package in.swiggy.android.tejas.feature.search.suggestionnudge.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final AnalyticsData analytics;
    private final String category;
    private final String categoryIconId;
    private final String categoryText;
    private CTA cta;
    private final String gradientColor;
    private final String imageId;
    private final String subtitle;
    private final String textColor;
    private final String title;

    public a(String str, String str2, String str3, String str4, String str5, AnalyticsData analyticsData, CTA cta, String str6, String str7, String str8) {
        this.title = str;
        this.subtitle = str2;
        this.imageId = str3;
        this.textColor = str4;
        this.gradientColor = str5;
        this.analytics = analyticsData;
        this.cta = cta;
        this.category = str6;
        this.categoryIconId = str7;
        this.categoryText = str8;
    }

    public final String a() {
        return this.category;
    }

    public final String b() {
        return this.categoryIconId;
    }

    public final CTA c() {
        return this.cta;
    }

    public final String d() {
        return this.gradientColor;
    }

    public final String e() {
        return this.imageId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.subtitle, aVar.subtitle) && Intrinsics.e(this.imageId, aVar.imageId) && Intrinsics.e(this.textColor, aVar.textColor) && Intrinsics.e(this.gradientColor, aVar.gradientColor) && Intrinsics.e(this.analytics, aVar.analytics) && Intrinsics.e(this.cta, aVar.cta) && Intrinsics.e(this.category, aVar.category) && Intrinsics.e(this.categoryIconId, aVar.categoryIconId) && Intrinsics.e(this.categoryText, aVar.categoryText);
    }

    public final String f() {
        return this.textColor;
    }

    public final String g() {
        return this.title;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.gradientColor;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode6 = (iHashCode5 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode7 = (iHashCode6 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str6 = this.category;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.categoryIconId;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.categoryText;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.imageId;
        String str4 = this.textColor;
        String str5 = this.gradientColor;
        AnalyticsData analyticsData = this.analytics;
        CTA cta = this.cta;
        String str6 = this.category;
        String str7 = this.categoryIconId;
        String str8 = this.categoryText;
        StringBuilder sbW = w.w("SearchSuggestionNudge(title=", str, ", subtitle=", str2, ", imageId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", textColor=", str4, ", gradientColor=");
        sbW.append(str5);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", category=");
        sbW.append(str6);
        sbW.append(", categoryIconId=");
        return l.w(sbW, str7, ", categoryText=", str8, ")");
    }

    public a() {
        this(null, null, null, null, null, null, null, null, null, null);
    }
}
