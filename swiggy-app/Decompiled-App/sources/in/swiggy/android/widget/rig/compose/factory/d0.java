package in.swiggy.android.widget.rig.compose.factory;

import com.swiggy.assure.v1.x0;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f77476a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f77477c;

    public d0(boolean z, boolean z2, boolean z3) {
        this.f77476a = z;
        this.b = z2;
        this.f77477c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f77476a == d0Var.f77476a && this.b == d0Var.b && this.f77477c == d0Var.f77477c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f77477c) + defpackage.w.c(Boolean.hashCode(this.f77476a) * 31, 31, this.b);
    }

    public final String toString() {
        return defpackage.w.q(x0.q("RigRestaurantCardFavoriteState(isFavorite=", ", isLoading=", ", wasFavorite=", this.f77476a, this.b), this.f77477c, ")");
    }
}
