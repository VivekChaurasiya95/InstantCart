package in.swiggy.android.dls.compose.addbutton;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f44104a;

    public d0(long j2) {
        this.f44104a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && androidx.compose.ui.graphics.a0.d(this.f44104a, ((d0) obj).f44104a);
    }

    public final int hashCode() {
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return Long.hashCode(this.f44104a);
    }

    public final String toString() {
        return defpackage.w.D("ColorBorder(color=", androidx.compose.ui.graphics.a0.j(this.f44104a), ")");
    }
}
