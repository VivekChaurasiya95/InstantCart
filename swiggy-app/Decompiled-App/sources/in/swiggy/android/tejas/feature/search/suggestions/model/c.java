package in.swiggy.android.tejas.feature.search.suggestions.model;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final AnalyticsData analytics;
    private final CTA cta;
    private final String prefixIcon;
    private final String suffixIcon;
    private final TextInfoV2 suggestionText;

    public c(TextInfoV2 textInfoV2, CTA cta, String str, String str2, AnalyticsData analyticsData) {
        this.suggestionText = textInfoV2;
        this.cta = cta;
        this.prefixIcon = str;
        this.suffixIcon = str2;
        this.analytics = analyticsData;
    }

    public final AnalyticsData a() {
        return this.analytics;
    }

    public final CTA b() {
        return this.cta;
    }

    public final String c() {
        return this.prefixIcon;
    }

    public final String d() {
        return this.suffixIcon;
    }

    public final TextInfoV2 e() {
        return this.suggestionText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.suggestionText, cVar.suggestionText) && Intrinsics.e(this.cta, cVar.cta) && Intrinsics.e(this.prefixIcon, cVar.prefixIcon) && Intrinsics.e(this.suffixIcon, cVar.suffixIcon) && Intrinsics.e(this.analytics, cVar.analytics);
    }

    public final int hashCode() {
        TextInfoV2 textInfoV2 = this.suggestionText;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        CTA cta = this.cta;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        String str = this.prefixIcon;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.suffixIcon;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode4 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        TextInfoV2 textInfoV2 = this.suggestionText;
        CTA cta = this.cta;
        String str = this.prefixIcon;
        String str2 = this.suffixIcon;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sb = new StringBuilder("InlineSuggestion(suggestionText=");
        sb.append(textInfoV2);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", prefixIcon=");
        androidx.compose.ui.unit.a.z(sb, str, ", suffixIcon=", str2, ", analytics=");
        return x0.m(sb, analyticsData, ")");
    }
}
