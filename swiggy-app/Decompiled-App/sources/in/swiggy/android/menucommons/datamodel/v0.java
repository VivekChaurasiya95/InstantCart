package in.swiggy.android.menucommons.datamodel;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f56104a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f56105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f56106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f56107e;

    public v0(in.swiggy.android.menu.header.b0 b0Var, in.swiggy.android.menu.header.b0 b0Var2, boolean z, boolean z2, boolean z3) {
        b0Var.getClass();
        b0Var2.getClass();
        this.f56104a = b0Var;
        this.b = b0Var2;
        this.f56105c = z;
        this.f56106d = z2;
        this.f56107e = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return Intrinsics.e(this.f56104a, v0Var.f56104a) && Intrinsics.e(this.b, v0Var.b) && this.f56105c == v0Var.f56105c && this.f56106d == v0Var.f56106d && this.f56107e == v0Var.f56107e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f56107e) + defpackage.w.c(defpackage.w.c(androidx.activity.a.e(this.b, this.f56104a.hashCode() * 31, 31), 31, this.f56105c), 31, this.f56106d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowMoreOptionsClick(favouriteClicked=");
        sb.append(this.f56104a);
        sb.append(", shareClicked=");
        sb.append(this.b);
        sb.append(", favourite=");
        com.airbnb.lottie.compose.a.A(sb, this.f56105c, ", isFavouriteVisible=", this.f56106d, ", isShareVisible=");
        return defpackage.w.q(sb, this.f56107e, ")");
    }
}
