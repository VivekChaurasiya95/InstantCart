package in.swiggy.dls.componentkit.restaurantcard.datamodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f81770a;
    public final String b;

    public c(int i2, String str) {
        str.getClass();
        this.f81770a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f81770a == cVar.f81770a && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f81770a) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.k(this.f81770a, "Description1Info(drawable=", ", description=", this.b, ")");
    }
}
