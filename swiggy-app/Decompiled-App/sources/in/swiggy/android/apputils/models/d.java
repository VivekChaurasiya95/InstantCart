package in.swiggy.android.apputils.models;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30364a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30365c;

    public d(String str, int i2, boolean z, boolean z2) {
        z = (i2 & 2) != 0 ? false : z;
        z2 = (i2 & 4) != 0 ? false : z2;
        str.getClass();
        this.f30364a = str;
        this.b = z;
        this.f30365c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f30364a, dVar.f30364a) && this.b == dVar.b && this.f30365c == dVar.f30365c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f30365c) + w.c(this.f30364a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return w.q(com.airbnb.lottie.compose.a.r("RestaurantItem(restaurantId=", this.f30364a, ", favourite=", this.b, ", dislike="), this.f30365c, ")");
    }
}
