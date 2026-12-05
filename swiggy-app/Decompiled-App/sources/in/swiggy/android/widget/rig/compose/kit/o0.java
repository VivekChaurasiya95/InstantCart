package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77767a;
    public final String b;

    public o0(String str, String str2) {
        this.f77767a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.f77767a.equals(o0Var.f77767a) && Intrinsics.e(this.b, o0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.f77767a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("RigRestaurantCardItemLabelUiModel(text=", this.f77767a, ", contentDescription=", this.b, ")");
    }
}
