package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g1 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76942a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f76943c;

    public g1(String str, boolean z, boolean z2) {
        str.getClass();
        this.f76942a = str;
        this.b = z;
        this.f76943c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return Intrinsics.e(this.f76942a, g1Var.f76942a) && this.b == g1Var.b && this.f76943c == g1Var.f76943c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f76943c) + defpackage.w.c(this.f76942a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return defpackage.w.q(com.airbnb.lottie.compose.a.r("ValidateOfferVisibility(restaurantId=", this.f76942a, ", isOffersVisible=", this.b, ", isAdTagVisible="), this.f76943c, ")");
    }
}
