package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77657a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77658c;

    public c0(String str, String str2, String str3) {
        this.f77657a = str;
        this.b = str2;
        this.f77658c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.e(this.f77657a, c0Var.f77657a) && Intrinsics.e(this.b, c0Var.b) && Intrinsics.e(this.f77658c, c0Var.f77658c);
    }

    public final int hashCode() {
        String str = this.f77657a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 961;
        String str3 = this.f77658c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("RigRestaurantCardClosedUiModel(title=", this.f77657a, ", subtitle=", this.b, ", message=null, contentDescription="), this.f77658c, ")");
    }
}
