package androidx.core.view;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class u1 extends y1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f10004c;

    public u1(k2 k2Var) {
        super(k2Var);
        WindowInsets windowInsetsG = k2Var.g();
        this.f10004c = windowInsetsG != null ? androidx.compose.foundation.p2.d(windowInsetsG) : androidx.compose.ui.graphics.r.b();
    }

    @Override // androidx.core.view.y1
    public k2 b() {
        a();
        k2 k2VarH = k2.h(null, this.f10004c.build());
        k2VarH.f9964a.r(this.b);
        return k2VarH;
    }

    @Override // androidx.core.view.y1
    public void d(androidx.core.graphics.c cVar) {
        this.f10004c.setMandatorySystemGestureInsets(cVar.e());
    }

    @Override // androidx.core.view.y1
    public void e(androidx.core.graphics.c cVar) {
        this.f10004c.setStableInsets(cVar.e());
    }

    @Override // androidx.core.view.y1
    public void f(androidx.core.graphics.c cVar) {
        this.f10004c.setSystemGestureInsets(cVar.e());
    }

    @Override // androidx.core.view.y1
    public void g(androidx.core.graphics.c cVar) {
        this.f10004c.setSystemWindowInsets(cVar.e());
    }

    @Override // androidx.core.view.y1
    public void h(androidx.core.graphics.c cVar) {
        this.f10004c.setTappableElementInsets(cVar.e());
    }

    public u1() {
        this.f10004c = androidx.compose.ui.graphics.r.b();
    }
}
