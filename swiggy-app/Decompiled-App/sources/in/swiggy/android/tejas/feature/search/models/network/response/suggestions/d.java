package in.swiggy.android.tejas.feature.search.models.network.response.suggestions;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private final AnalyticsData analytics;
    private CTA cta;
    private final String link;
    private final String linkColor;
    private final String linkFontName;

    @NotNull
    private final String text;
    private final String textColor;
    private final String textFontName;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.text, dVar.text) && Intrinsics.e(this.textColor, dVar.textColor) && Intrinsics.e(this.textFontName, dVar.textFontName) && Intrinsics.e(this.link, dVar.link) && Intrinsics.e(this.linkColor, dVar.linkColor) && Intrinsics.e(this.linkFontName, dVar.linkFontName) && Intrinsics.e(this.analytics, dVar.analytics) && Intrinsics.e(this.cta, dVar.cta);
    }

    public final int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.textColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textFontName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.link;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.linkColor;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.linkFontName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode7 = (iHashCode6 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        CTA cta = this.cta;
        return iHashCode7 + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.textColor;
        String str3 = this.textFontName;
        String str4 = this.link;
        String str5 = this.linkColor;
        String str6 = this.linkFontName;
        AnalyticsData analyticsData = this.analytics;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("SearchTooltip(text=", str, ", textColor=", str2, ", textFontName=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", link=", str4, ", linkColor=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", linkFontName=", str6, ", analytics=");
        sbW.append(analyticsData);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }
}
