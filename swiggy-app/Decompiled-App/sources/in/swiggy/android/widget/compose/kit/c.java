package in.swiggy.android.widget.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69855a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f69856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f69857d;

    public c(int i2, int i3, int i4, int i5) {
        this.f69855a = i2;
        this.b = i3;
        this.f69856c = i4;
        this.f69857d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f69855a == cVar.f69855a && this.b == cVar.b && this.f69856c == cVar.f69856c && this.f69857d == cVar.f69857d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f69857d) + androidx.camera.camera2.internal.l.b(this.f69856c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f69855a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f69856c, this.f69857d, ", height=", ")", defpackage.w.u("ComposeAnchorBounds(left=", ", top=", this.f69855a, this.b, ", width="));
    }
}
