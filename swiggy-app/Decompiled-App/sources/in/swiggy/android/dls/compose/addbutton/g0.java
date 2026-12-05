package in.swiggy.android.dls.compose.addbutton;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f44118a;

    public g0(long j2) {
        this.f44118a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g0) && androidx.compose.ui.graphics.a0.d(this.f44118a, ((g0) obj).f44118a);
    }

    public final int hashCode() {
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return Long.hashCode(this.f44118a);
    }

    public final String toString() {
        return defpackage.w.D("ColorFill(color=", androidx.compose.ui.graphics.a0.j(this.f44118a), ")");
    }
}
