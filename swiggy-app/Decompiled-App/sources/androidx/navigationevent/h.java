package androidx.navigationevent;

import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f11259a;
    public boolean b;

    public final void a() {
        c cVar = this.f11259a;
        if (cVar == null) {
            defpackage.e.f("This input is not added to any dispatcher.");
            return;
        }
        if (!this.b) {
            cVar.e(this, null);
        }
        cVar.d();
        j jVar = cVar.f11219c;
        n nVar = cVar.f11218a;
        jVar.getClass();
        if (equals(jVar.f11266h) && -1 == jVar.f11265g) {
            e eVarC = jVar.f11264f;
            if (eVarC == null) {
                eVarC = jVar.c(-1);
            }
            jVar.f11264f = null;
            jVar.f11265g = 0;
            jVar.f11266h = null;
            k kVar = k.f11272a;
            if (eVarC == null) {
                nVar.a();
            } else {
                eVarC.f11251d = kVar;
                eVarC.b();
            }
            q0 q0Var = jVar.f11260a;
            q0Var.getClass();
            q0Var.l(null, kVar);
        }
        this.b = false;
    }

    public void b(boolean z) {
    }

    public void c() {
    }
}
