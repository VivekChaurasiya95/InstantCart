package in.swiggy.android.track.v4.data.statuswidget.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66600a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CTA f66601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f66602d;

    public c(AnalyticsData analyticsData, CTA cta, String str, String str2) {
        this.f66600a = str;
        this.b = str2;
        this.f66601c = cta;
        this.f66602d = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f66600a, cVar.f66600a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f66601c, cVar.f66601c) && Intrinsics.e(this.f66602d, cVar.f66602d);
    }

    public final int hashCode() {
        String str = this.f66600a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CTA cta = this.f66601c;
        int iHashCode3 = (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.f66602d;
        return iHashCode3 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PillHeaderSection(headerImageId=", this.f66600a, ", backgroundColor=", this.b, ", cta=");
        sbW.append(this.f66601c);
        sbW.append(", analytics=");
        sbW.append(this.f66602d);
        sbW.append(")");
        return sbW.toString();
    }
}
