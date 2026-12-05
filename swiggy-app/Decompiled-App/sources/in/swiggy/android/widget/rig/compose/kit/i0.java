package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RigRestaurantCardExplicitSignalAction f77715a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f77717d;

    public i0(RigRestaurantCardExplicitSignalAction rigRestaurantCardExplicitSignalAction, String str, String str2, boolean z) {
        str.getClass();
        this.f77715a = rigRestaurantCardExplicitSignalAction;
        this.b = str;
        this.f77716c = str2;
        this.f77717d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.f77715a == i0Var.f77715a && Intrinsics.e(this.b, i0Var.b) && Intrinsics.e(this.f77716c, i0Var.f77716c) && this.f77717d == i0Var.f77717d;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f77715a.hashCode() * 31, 31, this.b);
        String str = this.f77716c;
        return Boolean.hashCode(this.f77717d) + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigRestaurantCardExplicitSignalActionUiModel(action=");
        sb.append(this.f77715a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", contentDescription=");
        return com.swiggy.assure.v1.x0.n(sb, this.f77716c, ", isEnabled=", this.f77717d, ")");
    }
}
