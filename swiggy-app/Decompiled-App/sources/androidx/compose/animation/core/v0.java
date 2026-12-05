package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2686a;

    public v0(int i2) {
        this.f2686a = i2;
    }

    @Override // androidx.compose.animation.core.i
    public final a2 a(x1 x1Var) {
        return new h2(this.f2686a);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof v0) && ((v0) obj).f2686a == this.f2686a;
    }

    public final int hashCode() {
        return this.f2686a;
    }
}
