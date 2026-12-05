package androidx.compose.animation;

import androidx.compose.runtime.w2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.view.f f2371a;
    public final androidx.compose.runtime.h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2372c;

    public a(androidx.appcompat.view.f fVar, u0 u0Var, androidx.compose.ui.geometry.c cVar) {
        this.f2371a = fVar;
        this.b = androidx.compose.runtime.t.p(u0Var);
        this.f2372c = androidx.compose.runtime.t.p(cVar);
    }

    @Override // androidx.compose.animation.l1
    public final l1 a(x0 x0Var, u0 u0Var, long j2, long j3, long j4) {
        androidx.compose.runtime.h1 h1Var = this.b;
        f.e(this.f2371a, j2, j3, j4, !Intrinsics.e((u0) ((w2) h1Var).getValue(), u0Var));
        ((w2) h1Var).setValue(u0Var);
        return this;
    }

    @Override // androidx.compose.animation.l1
    public final androidx.compose.ui.geometry.c c() {
        return (androidx.compose.ui.geometry.c) ((w2) this.f2372c).getValue();
    }

    @Override // androidx.compose.animation.l1
    public final boolean d() {
        return true;
    }

    @Override // androidx.compose.animation.l1
    public final androidx.appcompat.view.f e() {
        return this.f2371a;
    }

    @Override // androidx.compose.animation.l1
    public final l1 h() {
        androidx.appcompat.view.f fVar = this.f2371a;
        kotlin.jvm.internal.u.a(androidx.compose.ui.geometry.b.g(((androidx.compose.ui.geometry.b) ((w2) ((androidx.compose.runtime.h1) fVar.f371e)).getValue()).f6991a, ((androidx.compose.ui.geometry.b) ((w2) ((androidx.compose.runtime.h1) fVar.f370d)).getValue()).f6991a), ((androidx.compose.ui.geometry.e) ((w2) ((androidx.compose.runtime.h1) fVar.b)).getValue()).f7003a);
        y0 y0Var = ((u0) ((w2) this.b).getValue()).q;
        androidx.compose.runtime.h1 h1Var = y0Var.f2880i;
        a1 a1Var = (a1) ((w2) ((e1) ((w2) h1Var).getValue()).b).getValue();
        androidx.compose.ui.layout.c0 c0Var = y0Var.e().b.f2718g;
        if (c0Var == null) {
            com.google.gson.internal.c.t("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
            return null;
        }
        com.facebook.appevents.cloudbridge.c.g0(c0Var.g());
        a1Var.getClass();
        return n0.f2813a;
    }

    @Override // androidx.compose.animation.l1
    public final void i(androidx.compose.ui.geometry.c cVar) {
        ((w2) this.f2372c).setValue(cVar);
    }

    @Override // androidx.compose.animation.l1
    public final l1 g(u0 u0Var) {
        return this;
    }
}
