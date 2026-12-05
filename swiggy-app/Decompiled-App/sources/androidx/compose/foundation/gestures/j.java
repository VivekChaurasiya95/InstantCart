package androidx.compose.foundation.gestures;

/* JADX INFO: loaded from: classes.dex */
public final class j implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.animation.core.u f3362a;
    public final x0 b;

    public j(androidx.compose.animation.core.u uVar) {
        x0 x0Var = a1.f3340c;
        this.f3362a = uVar;
        this.b = x0Var;
    }

    @Override // androidx.compose.foundation.gestures.c0
    public final Object a(h1 h1Var, float f2, kotlin.coroutines.d dVar) {
        return kotlinx.coroutines.n.D(this.b, new DefaultFlingBehavior$performFling$2(f2, this, h1Var, null), dVar);
    }
}
