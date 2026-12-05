package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes3.dex */
public final class j2 implements a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2583a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c2 f2584c;

    public j2(int i2, int i3, w wVar) {
        this.f2583a = i2;
        this.b = i3;
        this.f2584c = new c2(new e0(i2, i3, wVar));
    }

    @Override // androidx.compose.animation.core.a2
    public final int c() {
        return this.b;
    }

    @Override // androidx.compose.animation.core.a2
    public final int e() {
        return this.f2583a;
    }

    @Override // androidx.compose.animation.core.y1
    public final o f(long j2, o oVar, o oVar2, o oVar3) {
        return this.f2584c.f(j2, oVar, oVar2, oVar3);
    }

    @Override // androidx.compose.animation.core.y1
    public final o g(long j2, o oVar, o oVar2, o oVar3) {
        return this.f2584c.g(j2, oVar, oVar2, oVar3);
    }
}
