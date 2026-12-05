package in.swiggy.android.tejas.oldapi.network.responses.handlers;

import in.swiggy.android.tejas.oldapi.network.responses.p;
import in.swiggy.android.tejas.oldapi.network.responses.q;
import in.swiggy.android.tejas.oldapi.network.responses.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends in.swiggy.android.tejas.b {
    boolean isOverlayUseCaseEnabled;

    public abstract void b(in.swiggy.android.tejas.commons.api.models.a aVar);

    /* JADX WARN: Code duplicated, block: B:17:0x0069 A[PHI: r0
  0x0069: PHI (r0v7 boolean) = (r0v6 boolean), (r0v6 boolean), (r0v9 boolean) binds: [B:19:0x0077, B:22:0x0081, B:15:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // in.swiggy.android.tejas.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void a(in.swiggy.android.tejas.commons.api.models.a aVar) {
        boolean z;
        boolean zD;
        if (aVar.getData() != null) {
            in.swiggy.android.tejas.commons.api.models.a aVar2 = new in.swiggy.android.tejas.commons.api.models.a(aVar.getErrorCode(), aVar.getStatusCode(), aVar.getStatusTitle(), aVar.getStatusMessage(), aVar.getTid(), aVar.getSid(), ((r) aVar.getData()).c());
            if (aVar.h()) {
                b(aVar);
                r rVar = (r) aVar.getData();
                if (rVar == null || rVar.c() == null) {
                    z = false;
                } else {
                    q qVarC = rVar.c();
                    z = true;
                    if (this.isOverlayUseCaseEnabled) {
                        zD = d();
                        boolean zC = qVarC.c();
                        boolean zB = qVarC.b();
                        if (zC) {
                            f(qVarC.croutonData);
                            zD = true;
                        }
                        if (zB) {
                            e(qVarC.croutonData);
                        } else {
                            z = zD;
                        }
                    } else {
                        zD = d();
                        boolean zC2 = qVarC.c();
                        boolean zB2 = qVarC.b();
                        if (zD) {
                            z = zD;
                        } else if (zC2) {
                            f(qVarC.croutonData);
                        } else if (zB2) {
                            e(qVarC.croutonData);
                        } else {
                            z = zD;
                        }
                    }
                }
                if (!z) {
                    h(aVar2);
                }
            } else {
                i(aVar2);
            }
            g(aVar2);
        }
    }

    public abstract boolean d();

    public abstract void e(p pVar);

    public abstract void f(p pVar);

    public abstract void g(in.swiggy.android.tejas.commons.api.models.a aVar);

    public abstract void h(in.swiggy.android.tejas.commons.api.models.a aVar);

    public abstract void i(in.swiggy.android.tejas.commons.api.models.a aVar);

    public final void j(Boolean bool) {
        this.isOverlayUseCaseEnabled = bool.booleanValue();
    }
}
