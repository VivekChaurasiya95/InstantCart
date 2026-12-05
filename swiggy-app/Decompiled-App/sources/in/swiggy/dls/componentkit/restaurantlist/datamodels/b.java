package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends com.payu.otpparser.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81853e;

    public b(in.swiggy.android.dls.imageloading.e eVar, String str) {
        str.getClass();
        this.f81852d = str;
        this.f81853e = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f81852d, bVar.f81852d) && this.f81853e.equals(bVar.f81853e);
    }

    public final int hashCode() {
        return this.f81853e.hashCode() + (this.f81852d.hashCode() * 31);
    }

    public final String toString() {
        return "TextWithBadge(text=" + this.f81852d + ", imageData=" + this.f81853e + ")";
    }
}
