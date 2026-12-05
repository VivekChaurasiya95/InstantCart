package in.swiggy.dls.componentkit.overlay.v2;

import com.appsflyer.internal.k;
import defpackage.w;
import in.swiggy.android.dls.textview.q;
import in.swiggy.dls.componentkit.overlay.OverlayGradient;
import in.swiggy.dls.componentkit.overlay.j;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f81497a;
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f81498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f81499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f81500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final OverlayGradient f81501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f81502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f81503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f81504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f81505j;

    public d(q qVar, q qVar2, q qVar3, a aVar, j jVar, OverlayGradient overlayGradient, boolean z, boolean z2, boolean z3, int i2) {
        boolean z4 = (i2 & 256) == 0;
        z3 = (i2 & 512) != 0 ? false : z3;
        this.f81497a = qVar;
        this.b = qVar2;
        this.f81498c = qVar3;
        this.f81499d = aVar;
        this.f81500e = jVar;
        this.f81501f = overlayGradient;
        this.f81502g = z;
        this.f81503h = z2;
        this.f81504i = z4;
        this.f81505j = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f81497a, dVar.f81497a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f81498c, dVar.f81498c) && Intrinsics.e(this.f81499d, dVar.f81499d) && this.f81500e.equals(dVar.f81500e) && this.f81501f == dVar.f81501f && this.f81502g == dVar.f81502g && this.f81503h == dVar.f81503h && this.f81504i == dVar.f81504i && this.f81505j == dVar.f81505j;
    }

    public final int hashCode() {
        q qVar = this.f81497a;
        int iHashCode = (qVar == null ? 0 : qVar.hashCode()) * 31;
        q qVar2 = this.b;
        int iHashCode2 = (iHashCode + (qVar2 == null ? 0 : qVar2.hashCode())) * 31;
        q qVar3 = this.f81498c;
        int iHashCode3 = (iHashCode2 + (qVar3 == null ? 0 : qVar3.hashCode())) * 31;
        a aVar = this.f81499d;
        int iHashCode4 = (this.f81500e.hashCode() + ((iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31)) * 31;
        OverlayGradient overlayGradient = this.f81501f;
        return Boolean.hashCode(this.f81505j) + w.c(w.c(w.c((iHashCode4 + (overlayGradient != null ? overlayGradient.hashCode() : 0)) * 31, 31, this.f81502g), 31, this.f81503h), 31, this.f81504i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayDataModelV2(overLine=");
        sb.append(this.f81497a);
        sb.append(", heading=");
        sb.append(this.b);
        sb.append(", description=");
        sb.append(this.f81498c);
        sb.append(", offer=");
        sb.append(this.f81499d);
        sb.append(", size=");
        sb.append(this.f81500e);
        sb.append(", gradient=");
        sb.append(this.f81501f);
        sb.append(", isPromoted=");
        com.airbnb.lottie.compose.a.A(sb, this.f81502g, ", hasOfferData=", this.f81503h, ", isChiclet=");
        return k.k(sb, this.f81504i, ", isInactive=", this.f81505j, ")");
    }
}
