package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.h0 f34654a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f34656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.a1 f34657e;

    public b(in.swiggy.android.widget.compose.kit.h0 h0Var, int i2, String str, float f2, in.swiggy.android.widget.compose.kit.a1 a1Var) {
        this.f34654a = h0Var;
        this.b = i2;
        this.f34655c = str;
        this.f34656d = f2;
        this.f34657e = a1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f34654a == bVar.f34654a && this.b == bVar.b && this.f34655c.equals(bVar.f34655c) && Float.compare(this.f34656d, bVar.f34656d) == 0 && this.f34657e.equals(bVar.f34657e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f34657e.hashCode() + androidx.appcompat.widget.a1.c(this.f34656d, androidx.camera.camera2.internal.l.b(0, defpackage.w.b(androidx.camera.camera2.internal.l.b(this.b, this.f34654a.hashCode() * 31, 31), 31, this.f34655c), 31), 31);
    }

    public final String toString() {
        return "ActiveStickySlot(slot=" + this.f34654a + ", index=" + this.b + ", stableKey=" + this.f34655c + ", stackOrder=0, standaloneTopSpacingDp=" + this.f34656d + ", stickyState=" + this.f34657e + ")";
    }
}
