package in.swiggy.android.widget.clustercard.itemwidget.usecase;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f69421a;
    public final CTA b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f69422c;

    public d(List list, CTA cta, AnalyticsData analyticsData) {
        list.getClass();
        this.f69421a = list;
        this.b = cta;
        this.f69422c = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f69421a, dVar.f69421a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f69422c, dVar.f69422c);
    }

    public final int hashCode() {
        int iHashCode = this.f69421a.hashCode() * 31;
        CTA cta = this.b;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.f69422c;
        return iHashCode2 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Success(items=");
        sb.append(this.f69421a);
        sb.append(", cta=");
        sb.append(this.b);
        sb.append(", analyticsData=");
        return x0.m(sb, this.f69422c, ")");
    }
}
