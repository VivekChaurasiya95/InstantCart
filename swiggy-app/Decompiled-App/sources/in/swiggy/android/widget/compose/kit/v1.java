package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class v1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.snackbar.datamodels.g f69977a;
    public final float b;

    public v1(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar, float f2) {
        gVar.getClass();
        this.f69977a = gVar;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) obj;
        return Intrinsics.e(this.f69977a, v1Var.f69977a) && Float.compare(this.b, v1Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.f69977a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowWishlistSnackbar(data=" + this.f69977a + ", bottomMargin=" + this.b + ")";
    }
}
