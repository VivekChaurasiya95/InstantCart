package in.swiggy.android.tejas.feature.listing.toolbaritem.model;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final AnalyticsData analyticsData;

    @NotNull
    private final String creativeId;
    private final CTA cta;
    private final String placeholder;

    public a(AnalyticsData analyticsData, CTA cta, String str, String str2) {
        str.getClass();
        this.creativeId = str;
        this.cta = cta;
        this.placeholder = str2;
        this.analyticsData = analyticsData;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final String b() {
        return this.creativeId;
    }

    public final CTA c() {
        return this.cta;
    }

    public final String d() {
        return this.placeholder;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.creativeId, aVar.creativeId) && Intrinsics.e(this.cta, aVar.cta) && Intrinsics.e(this.placeholder, aVar.placeholder) && Intrinsics.e(this.analyticsData, aVar.analyticsData);
    }

    public final int hashCode() {
        int iHashCode = this.creativeId.hashCode() * 31;
        CTA cta = this.cta;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        String str = this.placeholder;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode3 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        return "ToolbarItem(creativeId=" + this.creativeId + ", cta=" + this.cta + ", placeholder=" + this.placeholder + ", analyticsData=" + this.analyticsData + ")";
    }
}
