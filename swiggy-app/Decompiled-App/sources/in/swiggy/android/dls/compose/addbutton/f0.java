package in.swiggy.android.dls.compose.addbutton;

import androidx.compose.ui.graphics.m0;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f44113a;

    public f0(m0 m0Var) {
        this.f44113a = m0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f0) && this.f44113a.equals(((f0) obj).f44113a);
    }

    public final int hashCode() {
        return this.f44113a.hashCode();
    }

    public final String toString() {
        return "BrushFill(brush=" + this.f44113a + ")";
    }
}
