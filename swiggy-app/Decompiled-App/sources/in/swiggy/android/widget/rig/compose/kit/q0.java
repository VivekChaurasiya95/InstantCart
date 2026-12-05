package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77783a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o0 f77784c;

    public q0(String str, e eVar, o0 o0Var) {
        this.f77783a = str;
        this.b = eVar;
        this.f77784c = o0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.f77783a.equals(q0Var.f77783a) && this.b.equals(q0Var.b) && Intrinsics.e(this.f77784c, q0Var.f77784c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f77783a.hashCode() * 31)) * 31;
        o0 o0Var = this.f77784c;
        return iHashCode + (o0Var == null ? 0 : o0Var.hashCode());
    }

    public final String toString() {
        return "RigRestaurantCardMediaUiModel(id=" + this.f77783a + ", image=" + this.b + ", itemLabel=" + this.f77784c + ")";
    }
}
