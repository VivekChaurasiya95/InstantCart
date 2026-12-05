package in.swiggy.android.menucommons.prefetch;

import android.os.SystemClock;
import androidx.concurrent.futures.q;
import in.swiggy.android.commons.utils.w;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f56139a;
    public final q b;

    public a(e eVar) {
        eVar.getClass();
        this.f56139a = eVar;
        w1 w1VarD = n.d();
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        this.b = n.a(g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) throws Throwable {
        PrefetchCoordinator$consume$1 prefetchCoordinator$consume$1;
        j0 j0Var;
        if (continuationImpl instanceof PrefetchCoordinator$consume$1) {
            prefetchCoordinator$consume$1 = (PrefetchCoordinator$consume$1) continuationImpl;
            int i2 = prefetchCoordinator$consume$1.f56134d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                prefetchCoordinator$consume$1.f56134d = i2 - Integer.MIN_VALUE;
            } else {
                prefetchCoordinator$consume$1 = new PrefetchCoordinator$consume$1(this, continuationImpl);
            }
        } else {
            prefetchCoordinator$consume$1 = new PrefetchCoordinator$consume$1(this, continuationImpl);
        }
        Object obj = prefetchCoordinator$consume$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = prefetchCoordinator$consume$1.f56134d;
        try {
            if (i3 != 0) {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str2 = prefetchCoordinator$consume$1.f56132a;
                l.b(obj);
                return obj;
            }
            l.b(obj);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            e eVar = this.f56139a;
            eVar.getClass();
            str.getClass();
            d dVar = (d) eVar.f56146a.remove(str);
            if (dVar == null) {
                j0Var = null;
            } else {
                long j2 = dVar.b;
                j0Var = dVar.f56145a;
                if (j2 <= jElapsedRealtime) {
                    j0Var.e(null);
                    w.e("MenuPrefetchStore", "MENU_PREFETCH_STORE key=" + str + " action=take_expired");
                    j0Var = null;
                }
            }
            if (j0Var != null) {
                prefetchCoordinator$consume$1.f56132a = str;
                prefetchCoordinator$consume$1.f56134d = 1;
                Object objW = j0Var.w(prefetchCoordinator$consume$1);
                return objW == coroutineSingletons ? coroutineSingletons : objW;
            }
            w.e("MenuPrefetchStore", "MENU_PREFETCH_STORE key=" + str + " action=take_absent");
            return null;
        } catch (CancellationException unused) {
            n.n(prefetchCoordinator$consume$1.getContext());
            w.e("MenuPrefetchStore", "MENU_PREFETCH_STORE key=" + str + " action=consumer_cancelled");
            return null;
        } catch (Exception e2) {
            w.e("MenuPrefetchStore", "MENU_PREFETCH_STORE key=" + str + " action=task_failed exception=" + e2.getClass().getSimpleName());
            return null;
        }
    }

    public final void b(String str, Function1 function1) {
        CoroutineStart coroutineStart = CoroutineStart.LAZY;
        PrefetchCoordinator$prefetch$deferred$1 prefetchCoordinator$prefetch$deferred$1 = new PrefetchCoordinator$prefetch$deferred$1(function1, null);
        q qVar = this.b;
        j0 j0VarE = n.e(qVar, null, coroutineStart, prefetchCoordinator$prefetch$deferred$1, 1);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        e eVar = this.f56139a;
        eVar.getClass();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = "insert";
        eVar.f56146a.compute(str, new c(0, new b(jElapsedRealtime, ref$BooleanRef, ref$ObjectRef, j0VarE, jElapsedRealtime + 5000)));
        w.e("MenuPrefetchStore", "MENU_PREFETCH_STORE key=" + str + " action=" + ref$ObjectRef.f87429a + " inserted=" + ref$BooleanRef.f87424a);
        if (ref$BooleanRef.f87424a) {
            j0VarE.start();
            n.w(qVar, null, null, new PrefetchCoordinator$prefetch$1(this, str, j0VarE, null), 3);
            return;
        }
        j0VarE.e(null);
        w.e("MenuPrefetchStore", "MENU_PREFETCH_STORE key=" + str + " action=replace_existing");
    }
}
