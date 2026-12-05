package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77742a;
    public final String b;

    public k1(String str, String str2) {
        this.f77742a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return Intrinsics.e(this.f77742a, k1Var.f77742a) && Intrinsics.e(this.b, k1Var.b);
    }

    public final int hashCode() {
        String str = this.f77742a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("RigThumbnailInactiveUiModel(title=", this.f77742a, ", subtitle=", this.b, ")");
    }
}
