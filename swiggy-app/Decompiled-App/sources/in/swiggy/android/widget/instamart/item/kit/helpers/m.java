package in.swiggy.android.widget.instamart.item.kit.helpers;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.snackbar.datamodels.g f74429a;
    public final float b;

    public m(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar, float f2) {
        gVar.getClass();
        this.f74429a = gVar;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f74429a, mVar.f74429a) && Float.compare(this.b, mVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.f74429a.hashCode() * 31);
    }

    public final String toString() {
        return "SnackbarComponentData(data=" + this.f74429a + ", bottomMargin=" + this.b + ")";
    }
}
