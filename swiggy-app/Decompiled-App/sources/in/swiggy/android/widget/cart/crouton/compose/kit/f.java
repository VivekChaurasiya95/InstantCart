package in.swiggy.android.widget.cart.crouton.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69178a;
    public final in.swiggy.android.dls.imageloading.a b;

    public f(String str, in.swiggy.android.dls.imageloading.a aVar) {
        str.getClass();
        this.f69178a = str;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f69178a, fVar.f69178a) && Intrinsics.e(this.b, fVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f69178a.hashCode() * 31;
        in.swiggy.android.dls.imageloading.a aVar = this.b;
        return iHashCode + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        return "Remote(assetId=" + this.f69178a + ", imageBuilder=" + this.b + ")";
    }
}
