package in.swiggy.android.widget.grid.open.item.v4.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f72786a;
    public final float b;

    public r0(float f2, float f3) {
        this.f72786a = f2;
        this.b = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return Float.compare(this.f72786a, r0Var.f72786a) == 0 && Float.compare(this.b, r0Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f72786a) * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.n("SwitchFtueProgress(attribute=", this.f72786a, ", price=", this.b, ")");
    }
}
