package androidx.compose.material;

/* JADX INFO: loaded from: classes3.dex */
public final class k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5714a;
    public final float b;

    public k4(float f2, float f3) {
        this.f5714a = f2;
        this.b = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k4)) {
            return false;
        }
        k4 k4Var = (k4) obj;
        return androidx.compose.ui.unit.g.c(this.f5714a, k4Var.f5714a) && androidx.compose.ui.unit.g.c(this.b, k4Var.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f5714a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TabPosition(left=");
        float f2 = this.f5714a;
        sb.append((Object) androidx.compose.ui.unit.g.d(f2));
        sb.append(", right=");
        float f3 = this.b;
        sb.append((Object) androidx.compose.ui.unit.g.d(f2 + f3));
        sb.append(", width=");
        sb.append((Object) androidx.compose.ui.unit.g.d(f3));
        sb.append(')');
        return sb.toString();
    }
}
