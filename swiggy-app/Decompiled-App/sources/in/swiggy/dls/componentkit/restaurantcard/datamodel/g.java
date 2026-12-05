package in.swiggy.dls.componentkit.restaurantcard.datamodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81774a;
    public final String b;

    public g(in.swiggy.android.dls.imageloading.e eVar, String str) {
        str.getClass();
        this.f81774a = eVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f81774a.equals(gVar.f81774a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f81774a.hashCode() * 31);
    }

    public final String toString() {
        return "OfferInfo(icon=" + this.f81774a + ", text=" + this.b + ")";
    }
}
