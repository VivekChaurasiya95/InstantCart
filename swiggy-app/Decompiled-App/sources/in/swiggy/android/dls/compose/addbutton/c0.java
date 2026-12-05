package in.swiggy.android.dls.compose.addbutton;

import androidx.compose.ui.graphics.m0;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f44102a;

    public c0(m0 m0Var) {
        this.f44102a = m0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && this.f44102a.equals(((c0) obj).f44102a);
    }

    public final int hashCode() {
        return this.f44102a.hashCode();
    }

    public final String toString() {
        return "BrushBorder(brush=" + this.f44102a + ")";
    }
}
