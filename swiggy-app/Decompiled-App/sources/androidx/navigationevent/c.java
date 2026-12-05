package androidx.navigationevent;

import androidx.collection.m0;
import androidx.collection.v0;
import androidx.core.view.d2;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f11218a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f11219c = new j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m0 f11220d = v0.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m0 f11221e = v0.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m0 f11222f = v0.a();

    public c(n nVar) {
        this.f11218a = nVar;
    }

    public static void a(c cVar, e eVar) {
        cVar.getClass();
        eVar.getClass();
        cVar.d();
        if (cVar.f11221e.a(eVar)) {
            j jVar = cVar.f11219c;
            jVar.getClass();
            if (eVar.f11254g != null) {
                d2.h(eVar, "Handler '", "' is already registered with a dispatcher");
                return;
            }
            jVar.f11263e.addFirst(eVar);
            eVar.f11254g = cVar;
            jVar.b();
        }
    }

    public final void b(h hVar) {
        hVar.getClass();
        d();
        if (this.f11222f.a(hVar)) {
            this.f11219c.a(this, hVar, -1);
        }
    }

    public final void c(r rVar, int i2) {
        d();
        if (i2 != 1 && i2 != 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(i2, "Unsupported priority value: "));
        } else if (this.f11222f.a(rVar)) {
            this.f11219c.a(this, rVar, i2);
        }
    }

    public final void d() {
        if (this.b) {
            defpackage.e.f("This NavigationEventDispatcher has already been disposed and cannot be used.");
        }
    }

    public final void e(h hVar, b bVar) {
        d();
        j jVar = this.f11219c;
        jVar.getClass();
        if (jVar.f11265g != 0) {
            return;
        }
        e eVarC = jVar.c(-1);
        jVar.f11264f = eVarC;
        jVar.f11265g = -1;
        jVar.f11266h = hVar;
        if (bVar != null) {
            if (eVarC != null) {
                eVarC.f11251d = new l(bVar, -1);
                eVarC.d(bVar);
            }
            q0 q0Var = jVar.f11260a;
            l lVar = new l(bVar, -1);
            q0Var.getClass();
            q0Var.l(null, lVar);
        }
    }
}
