package in.swiggy.android.clusterwidget.datamodel;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends in.swiggy.android.widget.rxcards.viewmodels.rig.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31148a;
    public final CTA b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f31149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f31150d;

    public d(String str, CTA cta, AnalyticsData analyticsData, List list) {
        str.getClass();
        list.getClass();
        this.f31148a = str;
        this.b = cta;
        this.f31149c = analyticsData;
        this.f31150d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f31148a, dVar.f31148a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f31149c, dVar.f31149c) && Intrinsics.e(this.f31150d, dVar.f31150d);
    }

    public final int hashCode() {
        int iHashCode = this.f31148a.hashCode() * 31;
        CTA cta = this.b;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.f31149c;
        return this.f31150d.hashCode() + ((iHashCode2 + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Rive(url=" + this.f31148a + ", ctaAction=" + this.b + ", analyticsData=" + this.f31149c + ", riveEventActions=" + this.f31150d + ")";
    }
}
