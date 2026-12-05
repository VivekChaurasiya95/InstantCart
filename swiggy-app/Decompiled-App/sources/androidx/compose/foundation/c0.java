package androidx.compose.foundation;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2969a;
    public final androidx.compose.ui.graphics.w b;

    public c0(float f2, androidx.compose.ui.graphics.w wVar) {
        this.f2969a = f2;
        this.b = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return androidx.compose.ui.unit.g.c(this.f2969a, c0Var.f2969a) && this.b.equals(c0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.f2969a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) androidx.compose.ui.unit.g.d(this.f2969a)) + ", brush=" + this.b + ')';
    }
}
