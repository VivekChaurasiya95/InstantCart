package in.swiggy.dls.im.componentkit.croutons.cart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f83480a;
    public final e0 b;

    public a(d0 d0Var, e0 e0Var) {
        this.f83480a = d0Var;
        this.b = e0Var;
    }

    public final d0 a() {
        return this.f83480a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f83480a, aVar.f83480a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        d0 d0Var = this.f83480a;
        int iHashCode = (d0Var == null ? 0 : d0Var.hashCode()) * 31;
        e0 e0Var = this.b;
        return iHashCode + (e0Var != null ? e0Var.hashCode() : 0);
    }

    public final String toString() {
        return "CroutonNudgeData(offerData=" + this.f83480a + ", offerDataV2=" + this.b + ")";
    }
}
