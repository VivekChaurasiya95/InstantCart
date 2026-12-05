package in.swiggy.android.widget.grid.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71606a;
    public final String b;

    public h(String str, String str2) {
        this.f71606a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f71606a.equals(hVar.f71606a) && this.b.equals(hVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f71606a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("GridBackgroundColors(widget=", this.f71606a, ", container=", this.b, ")");
    }
}
