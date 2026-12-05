package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class y1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c2 f70003a;
    public final w b;

    public y1(c2 c2Var, w wVar) {
        c2Var.getClass();
        wVar.getClass();
        this.f70003a = c2Var;
        this.b = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        return Intrinsics.e(this.f70003a, y1Var.f70003a) && Intrinsics.e(this.b, y1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f70003a.hashCode() * 31);
    }

    public final String toString() {
        return "TooltipAnchorCaptured(item=" + this.f70003a + ", bounds=" + this.b + ")";
    }
}
