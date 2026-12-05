package in.swiggy.android.irctc;

import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.l;
import in.swiggy.koordinates.compass.core.dataModels.m;
import in.swiggy.koordinates.compass.core.dataModels.n;
import in.swiggy.koordinates.compass.core.dataModels.o;
import in.swiggy.koordinates.compass.core.dataModels.p;
import in.swiggy.koordinates.compass.core.dataModels.q;
import in.swiggy.koordinates.core.e;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f55263a;

    public final void a(in.swiggy.koordinates.compass.core.b bVar) {
        bVar.getClass();
        j jVar = this.f55263a;
        if (jVar == null) {
            return;
        }
        e eVar = jVar.f84864a;
        q qVar = jVar.b;
        if (qVar instanceof l) {
            ((in.swiggy.koordinates.compass.impl.c) bVar).g(eVar, ((l) qVar).f84868a);
        } else if (qVar instanceof m) {
            ((in.swiggy.koordinates.compass.impl.c) bVar).h(eVar, ((m) qVar).f84869a);
        } else if (qVar instanceof n) {
            in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) bVar;
            if (cVar.f85012h.getValue() != null) {
                cVar.e();
            } else {
                cVar.f(eVar);
            }
        } else {
            if (!qVar.equals(o.f84871a) && !qVar.equals(p.f84872a)) {
                androidx.work.impl.model.p.j();
                return;
            }
            ((in.swiggy.koordinates.compass.impl.c) bVar).f(eVar);
        }
        this.f55263a = null;
    }
}
