package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes3.dex */
public final class i2 implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c2 f2569a;

    public i2(float f2, float f3, o oVar) {
        p hVar;
        int[] iArr = z1.f2699a;
        if (oVar != null) {
            hVar = new com.google.android.gms.auth.api.signin.internal.h(f2, f3, oVar);
        } else {
            f.b bVar = new f.b();
            bVar.f27420a = new d0(f2, f3, 0.01f);
            hVar = bVar;
        }
        this.f2569a = new c2(hVar);
    }

    @Override // androidx.compose.animation.core.b2, androidx.compose.animation.core.y1
    public final boolean a() {
        this.f2569a.getClass();
        return false;
    }

    @Override // androidx.compose.animation.core.y1
    public final long b(o oVar, o oVar2, o oVar3) {
        return this.f2569a.b(oVar, oVar2, oVar3);
    }

    @Override // androidx.compose.animation.core.y1
    public final o d(o oVar, o oVar2, o oVar3) {
        return this.f2569a.d(oVar, oVar2, oVar3);
    }

    @Override // androidx.compose.animation.core.y1
    public final o f(long j2, o oVar, o oVar2, o oVar3) {
        return this.f2569a.f(j2, oVar, oVar2, oVar3);
    }

    @Override // androidx.compose.animation.core.y1
    public final o g(long j2, o oVar, o oVar2, o oVar3) {
        return this.f2569a.g(j2, oVar, oVar2, oVar3);
    }
}
