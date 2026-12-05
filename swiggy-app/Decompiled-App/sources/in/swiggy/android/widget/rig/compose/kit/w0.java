package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f77841a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0 f77842c;

    public w0(boolean z, String str, c0 c0Var) {
        this.f77841a = z;
        this.b = str;
        this.f77842c = c0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return this.f77841a == w0Var.f77841a && Intrinsics.e(this.b, w0Var.b) && Intrinsics.e(this.f77842c, w0Var.f77842c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f77841a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        c0 c0Var = this.f77842c;
        return iHashCode2 + (c0Var != null ? c0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("RigRestaurantCardOverlayUiModel(isPromoted=", ", promotedLabel=", this.b, this.f77841a, ", closed=");
        sbH.append(this.f77842c);
        sbH.append(")");
        return sbH.toString();
    }
}
