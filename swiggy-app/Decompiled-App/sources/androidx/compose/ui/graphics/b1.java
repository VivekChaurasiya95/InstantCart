package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7023a;

    public b1(long j2) {
        this.f7023a = j2;
    }

    @Override // androidx.compose.ui.graphics.w
    public final void a(float f2, long j2, j jVar) {
        jVar.c(1.0f);
        long jC = this.f7023a;
        if (f2 != 1.0f) {
            jC = a0.c(a0.e(jC) * f2, jC, 14);
        }
        jVar.e(jC);
        if (jVar.f7119c != null) {
            jVar.i(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b1) {
            return a0.d(this.f7023a, ((b1) obj).f7023a);
        }
        return false;
    }

    public final int hashCode() {
        int i2 = a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return Long.hashCode(this.f7023a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) a0.j(this.f7023a)) + ')';
    }
}
