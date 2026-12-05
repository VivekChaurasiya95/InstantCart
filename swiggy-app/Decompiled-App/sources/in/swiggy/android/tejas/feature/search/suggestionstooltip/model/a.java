package in.swiggy.android.tejas.feature.search.suggestionstooltip.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final AnalyticsData analytics;
    private CTA cta;

    @NotNull
    private final String text;
    private final String textColor;
    private final String textFontName;

    public a(String str, String str2, String str3, AnalyticsData analyticsData, CTA cta) {
        str.getClass();
        this.text = str;
        this.textColor = str2;
        this.textFontName = str3;
        this.analytics = analyticsData;
        this.cta = cta;
    }

    public final CTA a() {
        return this.cta;
    }

    public final String b() {
        return this.text;
    }

    public final String c() {
        return this.textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.textColor, aVar.textColor) && Intrinsics.e(this.textFontName, aVar.textFontName) && Intrinsics.e(this.analytics, aVar.analytics) && Intrinsics.e(this.cta, aVar.cta);
    }

    public final int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.textColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textFontName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode4 = (iHashCode3 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        CTA cta = this.cta;
        return iHashCode4 + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.textColor;
        String str3 = this.textFontName;
        AnalyticsData analyticsData = this.analytics;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("SearchSuggestionsTooltip(text=", str, ", textColor=", str2, ", textFontName=");
        sbW.append(str3);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }
}
