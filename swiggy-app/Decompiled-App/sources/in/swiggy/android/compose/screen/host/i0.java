package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35026a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35029e;

    public i0(int i2, int i3, boolean z, boolean z2, boolean z3) {
        this.f35026a = z;
        this.b = z2;
        this.f35027c = z3;
        this.f35028d = i2;
        this.f35029e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.f35026a == i0Var.f35026a && this.b == i0Var.b && this.f35027c == i0Var.f35027c && this.f35028d == i0Var.f35028d && this.f35029e == i0Var.f35029e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f35029e) + androidx.camera.camera2.internal.l.b(this.f35028d, defpackage.w.c(defpackage.w.c(Boolean.hashCode(this.f35026a) * 31, 31, this.b), 31, this.f35027c), 31);
    }

    public final String toString() {
        StringBuilder sbQ = com.swiggy.assure.v1.x0.q("CollectionItemsChangedDecision(showHiddenEmpty=", ", showEmptyError=", ", hasContent=", this.f35026a, this.b);
        com.swiggy.gandalf.widgets.v2.h.C(sbQ, this.f35027c, ", sortFacetsPosition=", this.f35028d, ", lastFacetPosition=");
        return androidx.camera.camera2.internal.l.r(sbQ, this.f35029e, ")");
    }
}
