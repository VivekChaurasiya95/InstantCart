package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77692a;
    public final String b;

    public f0(String str, String str2) {
        this.f77692a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Intrinsics.e(this.f77692a, f0Var.f77692a) && Intrinsics.e(this.b, f0Var.b);
    }

    public final int hashCode() {
        String str = this.f77692a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("RigRestaurantCardDisabledUiModel(message=", this.f77692a, ", contentDescription=", this.b, ")");
    }
}
