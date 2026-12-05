package in.swiggy.android.widget.deal.and.offer.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f70114a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f70115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f70116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f70117e;

    public m(v vVar, a aVar, n nVar, p pVar, float f2) {
        this.f70114a = vVar;
        this.b = aVar;
        this.f70115c = nVar;
        this.f70116d = pVar;
        this.f70117e = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f70114a, mVar.f70114a) && Intrinsics.e(this.b, mVar.b) && Intrinsics.e(this.f70115c, mVar.f70115c) && Intrinsics.e(this.f70116d, mVar.f70116d) && Float.compare(this.f70117e, mVar.f70117e) == 0;
    }

    public final int hashCode() {
        v vVar = this.f70114a;
        int iHashCode = (vVar == null ? 0 : vVar.hashCode()) * 31;
        a aVar = this.b;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        n nVar = this.f70115c;
        int iHashCode3 = (iHashCode2 + (nVar == null ? 0 : nVar.hashCode())) * 31;
        p pVar = this.f70116d;
        return Float.hashCode(this.f70117e) + ((iHashCode3 + (pVar != null ? pVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DealAndOfferV3ContentUi(tabbed=");
        sb.append(this.f70114a);
        sb.append(", addon=");
        sb.append(this.b);
        sb.append(", dineCash=");
        sb.append(this.f70115c);
        sb.append(", nudge=");
        sb.append(this.f70116d);
        sb.append(", cardCornerRadiusDp=");
        return androidx.activity.a.h(this.f70117e, ")", sb);
    }
}
