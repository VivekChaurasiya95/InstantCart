package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76822a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f76823c;

    public c0(String str, boolean z, boolean z2) {
        str.getClass();
        this.f76822a = str;
        this.b = z;
        this.f76823c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.e(this.f76822a, c0Var.f76822a) && this.b == c0Var.b && this.f76823c == c0Var.f76823c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f76823c) + defpackage.w.c(this.f76822a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return defpackage.w.q(com.airbnb.lottie.compose.a.r("ValidateOfferVisibility(restaurantId=", this.f76822a, ", isOffersVisible=", this.b, ", isAdTagVisible="), this.f76823c, ")");
    }
}
