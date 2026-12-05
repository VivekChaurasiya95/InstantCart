package in.swiggy.android.widget.compose.kit;

import androidx.compose.runtime.y2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f69847a;
    public final y2 b;

    public a1(y2 y2Var, int i2) {
        boolean z = (i2 & 1) == 0;
        y2Var = (i2 & 4) != 0 ? null : y2Var;
        this.f69847a = z;
        this.b = y2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return this.f69847a == a1Var.f69847a && Float.compare(1.0f, 1.0f) == 0 && Intrinsics.e(this.b, a1Var.b);
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(1.0f, Boolean.hashCode(this.f69847a) * 31, 31);
        y2 y2Var = this.b;
        return iC + (y2Var == null ? 0 : y2Var.hashCode());
    }

    public final String toString() {
        return "StickyItemUiState(isSticky=" + this.f69847a + ", scale=1.0, scaleState=" + this.b + ")";
    }
}
