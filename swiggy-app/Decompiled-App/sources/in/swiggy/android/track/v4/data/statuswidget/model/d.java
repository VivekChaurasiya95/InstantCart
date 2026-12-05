package in.swiggy.android.track.v4.data.statuswidget.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CTA f66603a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f66604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f66605d;

    public d(CTA cta, String str, AnalyticsData analyticsData, f fVar) {
        str.getClass();
        this.f66603a = cta;
        this.b = str;
        this.f66604c = analyticsData;
        this.f66605d = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f66603a, dVar.f66603a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f66604c, dVar.f66604c) && Intrinsics.e(this.f66605d, dVar.f66605d);
    }

    public final int hashCode() {
        CTA cta = this.f66603a;
        int iB = w.b((cta == null ? 0 : cta.hashCode()) * 31, 31, this.b);
        AnalyticsData analyticsData = this.f66604c;
        int iHashCode = (iB + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        f fVar = this.f66605d;
        return iHashCode + (fVar != null ? fVar.f66614a.hashCode() : 0);
    }

    public final String toString() {
        return "PillItem(cta=" + this.f66603a + ", itemImageId=" + this.b + ", itemAnalytics=" + this.f66604c + ", tooltip=" + this.f66605d + ")";
    }
}
