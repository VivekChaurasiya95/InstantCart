package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77643a;
    public final Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77644c;

    public b1(Long l2, String str, String str2) {
        str.getClass();
        this.f77643a = str;
        this.b = l2;
        this.f77644c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return Intrinsics.e(this.f77643a, b1Var.f77643a) && Intrinsics.e(this.b, b1Var.b) && Intrinsics.e(this.f77644c, b1Var.f77644c);
    }

    public final int hashCode() {
        int iHashCode = this.f77643a.hashCode() * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.f77644c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigRestaurantCardTooltipUiModel(text=");
        sb.append(this.f77643a);
        sb.append(", durationMillis=");
        sb.append(this.b);
        sb.append(", contentDescription=");
        return androidx.camera.camera2.internal.l.v(sb, this.f77644c, ")");
    }
}
