package androidx.emoji.text;

import android.content.Context;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import androidx.appcompat.app.v;
import androidx.compose.foundation.text.input.internal.n;
import androidx.work.impl.model.s;
import androidx.work.r;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerLib;
import com.google.android.gms.cloudmessaging.zzt;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.e0;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.q;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.SwiggyFCMListenerService;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.utils.w;
import java.nio.MappedByteBuffer;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.f0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10544a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10545c;

    public /* synthetic */ h(int i2, Object obj, Object obj2) {
        this.f10544a = i2;
        this.f10545c = obj;
        this.b = obj2;
    }

    private final void a() {
        com.google.android.gms.cloudmessaging.j jVar = (com.google.android.gms.cloudmessaging.j) this.b;
        IBinder iBinder = (IBinder) this.f10545c;
        synchronized (jVar) {
            if (iBinder == null) {
                jVar.a("Null service connection");
                return;
            }
            try {
                jVar.f20548c = new n(iBinder);
                jVar.f20547a = 2;
                ((ScheduledExecutorService) jVar.f20551f.f20559d).execute(new com.google.android.gms.cloudmessaging.h(jVar, 0));
            } catch (RemoteException e2) {
                jVar.a(e2.getMessage());
            }
        }
    }

    private final void b() {
        com.google.android.gms.cloudmessaging.j jVar = (com.google.android.gms.cloudmessaging.j) this.b;
        int i2 = ((com.google.android.gms.cloudmessaging.k) this.f10545c).f20552a;
        synchronized (jVar) {
            com.google.android.gms.cloudmessaging.k kVar = (com.google.android.gms.cloudmessaging.k) jVar.f20550e.get(i2);
            if (kVar != null) {
                LogInstrumentation.w("MessengerIpcClient", "Timing out request: " + i2);
                jVar.f20550e.remove(i2);
                kVar.b(new zzt("Timed out waiting for response", null));
                jVar.c();
            }
        }
    }

    private final void c() {
        com.google.android.gms.tasks.n nVar = (com.google.android.gms.tasks.n) this.f10545c;
        synchronized (nVar.f21816c) {
            try {
                OnCompleteListener onCompleteListener = (OnCompleteListener) nVar.f21817d;
                if (onCompleteListener != null) {
                    onCompleteListener.onComplete((Task) this.b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void d() {
        com.google.android.gms.tasks.n nVar = (com.google.android.gms.tasks.n) this.f10545c;
        synchronized (nVar.f21816c) {
            try {
                com.google.android.gms.tasks.e eVar = (com.google.android.gms.tasks.e) nVar.f21817d;
                if (eVar != null) {
                    Exception excM = ((Task) this.b).m();
                    c0.i(excM);
                    eVar.onFailure(excM);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void e() {
        com.google.android.gms.tasks.n nVar = (com.google.android.gms.tasks.n) this.f10545c;
        synchronized (nVar.f21816c) {
            try {
                com.google.android.gms.tasks.f fVar = (com.google.android.gms.tasks.f) nVar.f21817d;
                if (fVar != null) {
                    fVar.onSuccess(((Task) this.b).n());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void f() {
        if (g0.f30334g) {
            String string = ((SwiggyFCMListenerService) this.f10545c).f29249f.getString("FCM_KEY", "");
            if (string != null && !string.isEmpty() && !string.equals((String) this.b)) {
                ((in.swiggy.android.analytics.impl.a) ((SwiggyFCMListenerService) this.f10545c).f29248e.get()).y((String) this.b);
                ((SwiggyFCMListenerService) this.f10545c).f29249f.edit().putString("FCM_KEY", (String) this.b).apply();
            }
        } else {
            g0.f30334g = true;
            ((SwiggyFCMListenerService) this.f10545c).f29249f.edit().putString("FCM_KEY", (String) this.b).apply();
        }
        int i2 = 0;
        if (com.moengage.firebase.a.b == null) {
            synchronized (com.moengage.firebase.a.class) {
                if (com.moengage.firebase.a.b == null) {
                    com.moengage.firebase.a.b = new com.moengage.firebase.a(i2);
                }
            }
        }
        com.moengage.firebase.a aVar = com.moengage.firebase.a.b;
        aVar.getClass();
        aVar.p(((SwiggyFCMListenerService) this.f10545c).getApplicationContext(), (String) this.b);
        Context applicationContext = ((SwiggyFCMListenerService) this.f10545c).getApplicationContext();
        in.swiggy.android.dependencyconfig.a aVar2 = (in.swiggy.android.dependencyconfig.a) ((SwiggyFCMListenerService) this.f10545c).f29251h.get();
        String str = (String) this.b;
        ((in.swiggy.android.commoninterfaces.d) ((SwiggyFCMListenerService) this.f10545c).f29253j.get()).getClass();
        try {
            AppsFlyerLib appsFlyerLibA = in.swiggy.android.analytics.appsflyer.n.a(applicationContext, aVar2, false, (AppsFlyerConversionListener) ((SwiggyFCMListenerService) this.f10545c).f29254k.get());
            if (appsFlyerLibA != null) {
                appsFlyerLibA.updateServerUninstallToken(applicationContext, str);
            }
        } catch (Throwable th) {
            w.l("n", th);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.common.internal.l lVar;
        int i2 = 0;
        switch (this.f10544a) {
            case 0:
                i iVar = (i) this.f10545c;
                iVar.f10551g = (v) this.b;
                try {
                    androidx.core.provider.h hVarC = iVar.c();
                    int i3 = hVarC.f9832f;
                    if (i3 == 2) {
                        synchronized (iVar.f10548d) {
                            break;
                        }
                    }
                    if (i3 != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i3 + ")");
                    }
                    com.moengage.firebase.a aVar = (com.moengage.firebase.a) iVar.f10547c;
                    Context context = (Context) iVar.f10546a;
                    aVar.getClass();
                    Typeface typefaceA = androidx.core.graphics.h.a(context, new androidx.core.provider.h[]{hVarC}, 0);
                    MappedByteBuffer mappedByteBufferM = m.M((Context) iVar.f10546a, hVarC.f9828a);
                    if (mappedByteBufferM == null) {
                        throw new RuntimeException("Unable to open file.");
                    }
                    ((v) iVar.f10551g).t(androidx.work.impl.model.j.z(typefaceA, mappedByteBufferM));
                    iVar.a();
                    return;
                } catch (Throwable th) {
                    ((a) ((v) iVar.f10551g).b).f10523a.c(th);
                    iVar.a();
                    return;
                }
            case 1:
                r rVarE = r.e();
                String str = androidx.work.impl.background.greedy.a.f12431e;
                StringBuilder sb = new StringBuilder("Scheduling work ");
                s sVar = (s) this.b;
                sb.append(sVar.f12654a);
                rVarE.a(str, sb.toString());
                ((androidx.work.impl.background.greedy.a) this.f10545c).f12432a.b(sVar);
                return;
            case 2:
                try {
                    ((Runnable) this.f10545c).run();
                    synchronized (((androidx.appcompat.app.r) this.b).f299d) {
                        ((androidx.appcompat.app.r) this.b).a();
                        break;
                    }
                    return;
                } catch (Throwable th2) {
                    synchronized (((androidx.appcompat.app.r) this.b).f299d) {
                        ((androidx.appcompat.app.r) this.b).a();
                        throw th2;
                    }
                }
            case 3:
                com.bumptech.glide.load.engine.executor.c cVar = (com.bumptech.glide.load.engine.executor.c) this.f10545c;
                if (cVar.f15225d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    ((Runnable) this.b).run();
                    return;
                } catch (Throwable th3) {
                    cVar.f15224c.getClass();
                    if (Log.isLoggable("GlideExecutor", 6)) {
                        LogInstrumentation.e("GlideExecutor", "Request threw uncaught throwable", th3);
                        return;
                    }
                    return;
                }
            case 4:
                a();
                return;
            case 5:
                b();
                return;
            case 6:
                ConnectionResult connectionResult = (ConnectionResult) this.b;
                e0 e0Var = (e0) this.f10545c;
                com.google.android.gms.common.api.internal.h hVar = (com.google.android.gms.common.api.internal.h) e0Var.f20623f;
                com.google.android.gms.common.api.g gVar = (com.google.android.gms.common.api.g) e0Var.b;
                com.google.android.gms.common.api.internal.c0 c0Var = (com.google.android.gms.common.api.internal.c0) hVar.f20632j.get((com.google.android.gms.common.api.internal.a) e0Var.f20620c);
                if (c0Var == null) {
                    return;
                }
                if (connectionResult.b != 0) {
                    c0Var.l(connectionResult, null);
                    return;
                }
                e0Var.f20619a = true;
                if (gVar.requiresSignIn()) {
                    if (!e0Var.f20619a || (lVar = (com.google.android.gms.common.internal.l) e0Var.f20621d) == null) {
                        return;
                    }
                    gVar.getRemoteService(lVar, (Set) e0Var.f20622e);
                    return;
                }
                try {
                    gVar.getRemoteService(null, gVar.getScopesForConnectionlessNonSignIn());
                    return;
                } catch (SecurityException e2) {
                    LogInstrumentation.e("GoogleApiManager", "Failed to get service from broker. ", e2);
                    gVar.disconnect("Failed to get service from broker.");
                    c0Var.l(new ConnectionResult(10, null, null), null);
                    return;
                }
            case 7:
                Task task = (Task) this.b;
                boolean zP = task.p();
                com.google.android.gms.tasks.m mVar = (com.google.android.gms.tasks.m) this.f10545c;
                q qVar = mVar.f21814d;
                if (zP) {
                    qVar.x();
                    return;
                }
                try {
                    qVar.u(mVar.f21813c.then(task));
                    return;
                } catch (RuntimeExecutionException e3) {
                    if (e3.getCause() instanceof Exception) {
                        qVar.w((Exception) e3.getCause());
                        return;
                    } else {
                        qVar.w(e3);
                        return;
                    }
                } catch (Exception e4) {
                    qVar.w(e4);
                    return;
                }
            case 8:
                com.google.android.gms.tasks.m mVar2 = (com.google.android.gms.tasks.m) this.f10545c;
                q qVar2 = mVar2.f21814d;
                try {
                    Task task2 = (Task) mVar2.f21813c.then((Task) this.b);
                    if (task2 == null) {
                        mVar2.onFailure(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    androidx.appcompat.app.s sVar2 = com.google.android.gms.tasks.j.b;
                    task2.h(sVar2, mVar2);
                    task2.e(sVar2, mVar2);
                    task2.a(sVar2, mVar2);
                    return;
                } catch (RuntimeExecutionException e5) {
                    if (e5.getCause() instanceof Exception) {
                        qVar2.w((Exception) e5.getCause());
                        return;
                    } else {
                        qVar2.w(e5);
                        return;
                    }
                } catch (Exception e6) {
                    qVar2.w(e6);
                    return;
                }
            case 9:
                c();
                return;
            case 10:
                d();
                return;
            case 11:
                e();
                return;
            case 12:
                com.google.android.gms.tasks.n nVar = (com.google.android.gms.tasks.n) this.f10545c;
                q qVar3 = (q) nVar.f21817d;
                try {
                    Task taskThen = ((com.google.android.gms.tasks.h) nVar.f21816c).then(((Task) this.b).n());
                    if (taskThen == null) {
                        qVar3.w(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    androidx.appcompat.app.s sVar3 = com.google.android.gms.tasks.j.b;
                    taskThen.h(sVar3, nVar);
                    taskThen.e(sVar3, nVar);
                    taskThen.a(sVar3, nVar);
                    return;
                } catch (RuntimeExecutionException e7) {
                    if (e7.getCause() instanceof Exception) {
                        nVar.onFailure((Exception) e7.getCause());
                        return;
                    } else {
                        qVar3.w(e7);
                        return;
                    }
                } catch (CancellationException unused) {
                    nVar.onCanceled();
                    return;
                } catch (Exception e8) {
                    qVar3.w(e8);
                    return;
                }
            case 13:
                q qVar4 = (q) this.b;
                try {
                    qVar4.u(((Callable) this.f10545c).call());
                    return;
                } catch (Exception e9) {
                    qVar4.w(e9);
                    return;
                } catch (Throwable th4) {
                    qVar4.w(new RuntimeException(th4));
                    return;
                }
            case 14:
                f();
                return;
        }
        while (true) {
            try {
                ((Runnable) this.b).run();
            } catch (Throwable th5) {
                f0.c(th5, EmptyCoroutineContext.f87364a);
            }
            try {
                Runnable runnableU = ((kotlinx.coroutines.internal.g) this.f10545c).U();
                if (runnableU == null) {
                    return;
                }
                this.b = runnableU;
                i2++;
                if (i2 >= 16) {
                    kotlinx.coroutines.internal.g gVar2 = (kotlinx.coroutines.internal.g) this.f10545c;
                    if (kotlinx.coroutines.internal.f.f(gVar2.b, gVar2)) {
                        kotlinx.coroutines.internal.g gVar3 = (kotlinx.coroutines.internal.g) this.f10545c;
                        kotlinx.coroutines.internal.f.e(gVar3.b, gVar3, this);
                        return;
                    }
                }
            } catch (Throwable th6) {
                kotlinx.coroutines.internal.g gVar4 = (kotlinx.coroutines.internal.g) this.f10545c;
                synchronized (gVar4.f88115f) {
                    kotlinx.coroutines.internal.g.f88110g.decrementAndGet(gVar4);
                    throw th6;
                }
            }
        }
    }

    public /* synthetic */ h(Object obj, Object obj2, boolean z, int i2) {
        this.f10544a = i2;
        this.b = obj;
        this.f10545c = obj2;
    }
}
