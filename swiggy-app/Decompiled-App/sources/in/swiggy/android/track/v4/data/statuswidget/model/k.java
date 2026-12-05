package in.swiggy.android.track.v4.data.statuswidget.model;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CTA f66636a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f66637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f66638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f66639e;

    public k(CTA cta, boolean z, int i2, int i3, AnalyticsData analyticsData) {
        this.f66636a = cta;
        this.b = z;
        this.f66637c = i2;
        this.f66638d = i3;
        this.f66639e = analyticsData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f66636a, kVar.f66636a) && this.b == kVar.b && this.f66637c == kVar.f66637c && this.f66638d == kVar.f66638d && Intrinsics.e(this.f66639e, kVar.f66639e);
    }

    public final int hashCode() {
        CTA cta = this.f66636a;
        int iB = androidx.camera.camera2.internal.l.b(this.f66638d, androidx.camera.camera2.internal.l.b(this.f66637c, w.c((cta == null ? 0 : cta.hashCode()) * 31, 31, this.b), 31), 31);
        AnalyticsData analyticsData = this.f66639e;
        return iB + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StatusLoaderCard(cta=");
        sb.append(this.f66636a);
        sb.append(", showLoader=");
        sb.append(this.b);
        sb.append(", loaderMaxCount=");
        androidx.camera.camera2.internal.l.B(this.f66637c, this.f66638d, ", loaderCurrentCount=", ", analytics=", sb);
        return x0.m(sb, this.f66639e, ")");
    }
}
