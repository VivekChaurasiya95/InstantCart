package in.swiggy.android.widget.grid.compose;

import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.h0 f71655a;
    public final c2 b;

    public l(in.swiggy.android.widget.compose.kit.h0 h0Var, c2 c2Var) {
        c2Var.getClass();
        this.f71655a = h0Var;
        this.b = c2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f71655a == lVar.f71655a && Intrinsics.e(this.b, lVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f71655a.hashCode() * 31);
    }

    public final String toString() {
        return "GridChild(slot=" + this.f71655a + ", item=" + this.b + ")";
    }
}
