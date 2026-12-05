package in.swiggy.android.track.v4.data.statuswidget.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66616a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f66618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f66619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CTA f66620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnalyticsData f66621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f66622h;

    public h(String str, String str2, String str3, boolean z, f fVar, CTA cta, AnalyticsData analyticsData, float f2) {
        str3.getClass();
        this.f66616a = str;
        this.b = str2;
        this.f66617c = str3;
        this.f66618d = z;
        this.f66619e = fVar;
        this.f66620f = cta;
        this.f66621g = analyticsData;
        this.f66622h = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f66616a, hVar.f66616a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f66617c, hVar.f66617c) && this.f66618d == hVar.f66618d && Intrinsics.e(this.f66619e, hVar.f66619e) && Intrinsics.e(this.f66620f, hVar.f66620f) && Intrinsics.e(this.f66621g, hVar.f66621g) && Float.compare(this.f66622h, hVar.f66622h) == 0;
    }

    public final int hashCode() {
        String str = this.f66616a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iC = w.c(w.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f66617c), 31, this.f66618d);
        f fVar = this.f66619e;
        int iHashCode2 = (iC + (fVar == null ? 0 : fVar.f66614a.hashCode())) * 31;
        CTA cta = this.f66620f;
        int iHashCode3 = (iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.f66621g;
        return Float.hashCode(this.f66622h) + ((iHashCode3 + (analyticsData != null ? analyticsData.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("StatusChestOfDrawerItem(startImageId=", this.f66616a, ", endImageId=", this.b, ", text=");
        androidx.compose.ui.unit.a.A(sbW, this.f66617c, ", isDisabled=", this.f66618d, ", tooltip=");
        sbW.append(this.f66619e);
        sbW.append(", cta=");
        sbW.append(this.f66620f);
        sbW.append(", analytics=");
        sbW.append(this.f66621g);
        sbW.append(", weight=");
        sbW.append(this.f66622h);
        sbW.append(")");
        return sbW.toString();
    }
}
