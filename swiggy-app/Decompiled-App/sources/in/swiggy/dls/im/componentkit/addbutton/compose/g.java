package in.swiggy.dls.im.componentkit.addbutton.compose;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f83443a;

    public g(int i2) {
        this.f83443a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f83443a == ((g) obj).f83443a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f83443a);
    }

    public final String toString() {
        return l.j(this.f83443a, "ImAddItemButtonState(quantity=", ")");
    }
}
