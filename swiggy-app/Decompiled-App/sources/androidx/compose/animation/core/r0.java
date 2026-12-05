package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2642a;
    public final v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RepeatMode f2643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2644d;

    public r0(int i2, long j2, v vVar, RepeatMode repeatMode) {
        this.f2642a = i2;
        this.b = vVar;
        this.f2643c = repeatMode;
        this.f2644d = j2;
    }

    @Override // androidx.compose.animation.core.i
    public final b2 a(x1 x1Var) {
        return new g2(this.f2642a, this.b.a(x1Var), this.f2643c, this.f2644d);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r0) {
            r0 r0Var = (r0) obj;
            if (r0Var.f2642a == this.f2642a && r0Var.b.equals(this.b) && r0Var.f2643c == this.f2643c && r0Var.f2644d == this.f2644d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2644d) + ((this.f2643c.hashCode() + ((this.b.hashCode() + (this.f2642a * 31)) * 31)) * 31);
    }
}
