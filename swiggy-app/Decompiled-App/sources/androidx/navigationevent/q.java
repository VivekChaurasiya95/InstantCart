package androidx.navigationevent;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class q implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f11275a;

    public q(r rVar) {
        this.f11275a = rVar;
    }

    public final void onBackCancelled() {
        r rVar = this.f11275a;
        c cVar = rVar.f11259a;
        if (cVar == null) {
            defpackage.e.f("This input is not added to any dispatcher.");
            return;
        }
        if (!rVar.b) {
            cVar.e(rVar, null);
        }
        cVar.d();
        j jVar = cVar.f11219c;
        jVar.getClass();
        if (rVar.equals(jVar.f11266h) && -1 == jVar.f11265g) {
            e eVarC = jVar.f11264f;
            if (eVarC == null) {
                eVarC = jVar.c(-1);
            }
            jVar.f11264f = null;
            jVar.f11265g = 0;
            jVar.f11266h = null;
            k kVar = k.f11272a;
            if (eVarC != null) {
                eVarC.f11251d = kVar;
                eVarC.a();
            }
            q0 q0Var = jVar.f11260a;
            q0Var.getClass();
            q0Var.l(null, kVar);
        }
        rVar.b = false;
    }

    public final void onBackInvoked() {
        this.f11275a.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        b bVarA = i.a(backEvent);
        r rVar = this.f11275a;
        c cVar = rVar.f11259a;
        if (cVar == null) {
            defpackage.e.f("This input is not added to any dispatcher.");
            return;
        }
        if (rVar.b) {
            cVar.d();
            j jVar = cVar.f11219c;
            jVar.getClass();
            if (rVar.equals(jVar.f11266h) && -1 == jVar.f11265g) {
                e eVarC = jVar.f11264f;
                if (eVarC == null) {
                    eVarC = jVar.c(-1);
                }
                if (eVarC != null) {
                    eVarC.f11251d = new l(bVarA, -1);
                    eVarC.c(bVarA);
                }
                q0 q0Var = jVar.f11260a;
                l lVar = new l(bVarA, -1);
                q0Var.getClass();
                q0Var.l(null, lVar);
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        b bVarA = i.a(backEvent);
        r rVar = this.f11275a;
        c cVar = rVar.f11259a;
        if (cVar == null) {
            defpackage.e.f("This input is not added to any dispatcher.");
        } else {
            if (rVar.b) {
                return;
            }
            cVar.e(rVar, bVarA);
            rVar.b = true;
        }
    }
}
