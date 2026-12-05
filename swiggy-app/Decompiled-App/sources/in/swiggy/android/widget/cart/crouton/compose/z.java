package in.swiggy.android.widget.cart.crouton.compose;

import androidx.compose.animation.core.n0;

/* JADX INFO: loaded from: classes8.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.cart.crouton.compose.kit.j f69232a;
    public final n0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f69233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f69234d;

    public z(in.swiggy.android.widget.cart.crouton.compose.kit.j jVar, n0 n0Var, int i2, boolean z) {
        this.f69232a = jVar;
        this.b = n0Var;
        this.f69233c = i2;
        this.f69234d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (this.f69232a.equals(zVar.f69232a) && this.b == zVar.b && this.f69233c == zVar.f69233c && this.f69234d == zVar.f69234d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f69234d) + androidx.camera.camera2.internal.l.b(this.f69233c, (this.b.hashCode() + (this.f69232a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "StackEntry(item=" + this.f69232a + ", visibility=" + this.b + ", rank=" + this.f69233c + ", isPhantom=" + this.f69234d + ")";
    }
}
