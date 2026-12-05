package androidx.camera.core.processing;

import android.util.Size;
import androidx.camera.core.impl.h0;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends h0 {
    public final androidx.concurrent.futures.m o;
    public final androidx.concurrent.futures.j p;
    public h0 q;
    public n r;

    public l(Size size, int i2) {
        super(size, i2);
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = androidx.camera.camera2.internal.l.class;
        try {
            this.p = jVar;
            jVar.f8880a = "SettableFuture hashCode: " + hashCode();
        } catch (Exception e2) {
            mVar.a(e2);
        }
        this.o = mVar;
    }

    @Override // androidx.camera.core.impl.h0
    public final void a() {
        super.a();
        in.swiggy.android.nux.fragments.b.d0(new h(this, 2));
    }

    @Override // androidx.camera.core.impl.h0
    public final com.google.common.util.concurrent.j f() {
        return this.o;
    }

    public final boolean g(h0 h0Var, Runnable runnable) {
        boolean z;
        Size size = this.f1468h;
        in.swiggy.android.nux.fragments.b.v();
        h0Var.getClass();
        int i2 = h0Var.f1469i;
        Size size2 = h0Var.f1468h;
        h0 h0Var2 = this.q;
        if (h0Var2 == h0Var) {
            return false;
        }
        in.swiggy.android.feature.logout.a.o(h0Var2 == null, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
        in.swiggy.android.feature.logout.a.j(size.equals(size2), "The provider's size(" + size + ") must match the parent(" + size2 + ")");
        int i3 = this.f1469i;
        in.swiggy.android.feature.logout.a.j(i3 == i2, w.l("The provider's format(", ") must match the parent(", i3, i2, ")"));
        synchronized (this.f1462a) {
            z = this.f1463c;
        }
        in.swiggy.android.feature.logout.a.o(!z, "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
        this.q = h0Var;
        androidx.camera.core.impl.utils.futures.k.e(true, h0Var.c(), this.p, in.swiggy.android.dodineoutwidgets.di.a.m());
        h0Var.d();
        androidx.camera.core.impl.utils.futures.k.d(this.f1465e).addListener(new i(h0Var, 1), in.swiggy.android.dodineoutwidgets.di.a.m());
        androidx.camera.core.impl.utils.futures.k.d(h0Var.f1467g).addListener(runnable, in.swiggy.android.dodineoutwidgets.di.a.C());
        return true;
    }
}
