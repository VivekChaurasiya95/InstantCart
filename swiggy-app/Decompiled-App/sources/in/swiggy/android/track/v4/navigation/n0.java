package in.swiggy.android.track.v4.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class n0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.f f66890a;
    public final utils.b b;

    public n0(in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar, utils.b bVar) {
        fVar.getClass();
        this.f66890a = fVar;
        this.b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.e(this.f66890a, n0Var.f66890a) && Intrinsics.e(this.b, n0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.f66890a.hashCode() * 31;
        utils.b bVar = this.b;
        return iHashCode + (bVar == null ? 0 : bVar.hashCode());
    }

    public final String toString() {
        return "ShowPopupWidget(widget=" + this.f66890a + ", milestoneViewBoundsData=" + this.b + ")";
    }
}
