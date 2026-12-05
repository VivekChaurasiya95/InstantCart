package in.swiggy.android.perfkit.perfkit;

import android.app.Activity;
import android.app.Application;
import android.os.Process;
import com.facebook.appevents.j;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.home.viewmodel.t;
import in.swiggy.android.mvvm.viewmodels.y;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.perfkit.jankstats.internal.i;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import in.swiggy.android.perfkit.utils.ILogger$Level;
import in.swiggy.android.perfmetrics.startup.StartupConfig;
import in.swiggy.android.widget.commons.mediapolicy.h;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.k;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f61953a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f61954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Application f61955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f61956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f61957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f61958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f61959h;

    public g(dagger.a aVar, dagger.a aVar2, dagger.a aVar3, Application application, dagger.a aVar4) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        application.getClass();
        aVar4.getClass();
        this.f61953a = aVar;
        this.b = aVar2;
        this.f61954c = aVar3;
        this.f61955d = application;
        this.f61956e = aVar4;
        this.f61957f = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(11));
        final int i2 = 0;
        this.f61958g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.perfkit.perfkit.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.perfkit.e eVar;
                int i3 = i2;
                g gVar = this.b;
                switch (i3) {
                    case 0:
                        return v.r((IFeatureFlags) gVar.b.get());
                    default:
                        AtomicBoolean atomicBoolean = in.swiggy.android.perfkit.e.f61853e;
                        Application application2 = gVar.f61955d;
                        application2.getClass();
                        AtomicBoolean atomicBoolean2 = in.swiggy.android.perfkit.e.f61853e;
                        if (atomicBoolean2.get()) {
                            eVar = in.swiggy.android.perfkit.e.f61854f;
                            if (eVar == null) {
                                Intrinsics.l("perfkit");
                                throw null;
                            }
                        } else {
                            in.swiggy.android.perfkit.e.f61854f = new in.swiggy.android.perfkit.e(application2);
                            atomicBoolean2.set(true);
                            eVar = in.swiggy.android.perfkit.e.f61854f;
                            if (eVar == null) {
                                Intrinsics.l("perfkit");
                                throw null;
                            }
                        }
                        ILogger$Level iLogger$Level = ILogger$Level.NONE;
                        iLogger$Level.getClass();
                        in.swiggy.android.perfkit.utils.b bVar = eVar.f61857d;
                        bVar.getClass();
                        bVar.f62104a = iLogger$Level;
                        eVar.f61857d.b = new in.swiggy.android.analytics.gtm.b(12);
                        com.bumptech.glide.d.f14993j = new in.swiggy.android.perfkit.mediapolicy.a(new y(gVar, 7));
                        return eVar;
                }
            }
        });
        final int i3 = 1;
        this.f61959h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.perfkit.perfkit.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.perfkit.e eVar;
                int i4 = i3;
                g gVar = this.b;
                switch (i4) {
                    case 0:
                        return v.r((IFeatureFlags) gVar.b.get());
                    default:
                        AtomicBoolean atomicBoolean = in.swiggy.android.perfkit.e.f61853e;
                        Application application2 = gVar.f61955d;
                        application2.getClass();
                        AtomicBoolean atomicBoolean2 = in.swiggy.android.perfkit.e.f61853e;
                        if (atomicBoolean2.get()) {
                            eVar = in.swiggy.android.perfkit.e.f61854f;
                            if (eVar == null) {
                                Intrinsics.l("perfkit");
                                throw null;
                            }
                        } else {
                            in.swiggy.android.perfkit.e.f61854f = new in.swiggy.android.perfkit.e(application2);
                            atomicBoolean2.set(true);
                            eVar = in.swiggy.android.perfkit.e.f61854f;
                            if (eVar == null) {
                                Intrinsics.l("perfkit");
                                throw null;
                            }
                        }
                        ILogger$Level iLogger$Level = ILogger$Level.NONE;
                        iLogger$Level.getClass();
                        in.swiggy.android.perfkit.utils.b bVar = eVar.f61857d;
                        bVar.getClass();
                        bVar.f62104a = iLogger$Level;
                        eVar.f61857d.b = new in.swiggy.android.analytics.gtm.b(12);
                        com.bumptech.glide.d.f14993j = new in.swiggy.android.perfkit.mediapolicy.a(new y(gVar, 7));
                        return eVar;
                }
            }
        });
    }

    public final void a() {
        try {
            LinkedHashMap linkedHashMap = in.swiggy.android.perfmetrics.utils.a.f62144a;
            in.swiggy.android.perfmetrics.utils.a.f62145c = p0.k(in.swiggy.android.perfmetrics.utils.a.f62145c, ((h) this.f61958g.getF87262a()).b());
            c();
            d0 d0Var = (d0) this.f61957f.getF87262a();
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            n.w(d0Var, m.f88127a, null, new SwiggyPerfTracker$installEarlyCrashRecovery$1(this, null), 2);
        } catch (Throwable th) {
            w.k(th);
        }
    }

    public final void b() {
        Object failure;
        Object failure2;
        in.swiggy.android.perfkit.memory.e eVar;
        Object obj = this.f61956e.get();
        obj.getClass();
        c0 c0Var = (c0) obj;
        boolean zBooleanValue = ((Boolean) c0Var.p.getF87262a()).booleanValue();
        if (!zBooleanValue) {
            in.swiggy.android.perfkit.recyclerview.f.o.b().o(false);
            return;
        }
        boolean zO = j.O(((StartupConfig) this.f61954c.get()).getValue("android_jank_memory_metrics_enabled", "true"), true);
        boolean zO2 = j.O(((StartupConfig) this.f61954c.get()).getValue("android_jank_memory_anomaly_enabled", "true"), false);
        boolean zO3 = j.O(((StartupConfig) this.f61954c.get()).getValue("android_jank_rv_metrics_enabled", "true"), false);
        in.swiggy.android.apps.swiggy.a aVar = in.swiggy.android.perfkit.recyclerview.f.o;
        aVar.b().o(zO3);
        in.swiggy.android.perfkit.e eVar2 = (in.swiggy.android.perfkit.e) this.f61959h.getF87262a();
        dagger.a aVar2 = this.f61953a;
        Boolean bool = (Boolean) c0Var.q.getF87262a();
        bool.getClass();
        Pair pair = new Pair("im_session_replay_enabled", bool);
        Boolean bool2 = (Boolean) c0Var.r.getF87262a();
        bool2.getClass();
        b bVar = new b(aVar2, zBooleanValue, p0.k(p0.g(pair, new Pair("im_session_replay_kill_switch", bool2)), ((h) this.f61958g.getF87262a()).b()), new in.swiggy.android.nux.feature.fraudDetection.a(10));
        in.swiggy.android.perfkit.jankstats.c cVar = new in.swiggy.android.perfkit.jankstats.c(zO3, zO, zO2);
        c cVar2 = new c(this.f61953a, zO2);
        eVar2.getClass();
        in.swiggy.android.perfkit.jankstats.b bVar2 = in.swiggy.android.perfkit.jankstats.b.f61864a;
        Application application = eVar2.f61855a;
        in.swiggy.android.perfkit.utils.b bVar3 = eVar2.f61857d;
        in.swiggy.android.nux.login.b bVar4 = new in.swiggy.android.nux.login.b(bVar, 9);
        in.swiggy.android.nux.login.b bVar5 = new in.swiggy.android.nux.login.b(cVar2, 10);
        synchronized (bVar2) {
            application.getClass();
            if (in.swiggy.android.perfkit.jankstats.b.f61866d != null) {
                in.swiggy.android.perfkit.jankstats.b.d("duplicate_initialization", PerfkitLogLevel.WARN, "Ignoring duplicate JankMonitor initialization", null);
                return;
            }
            in.swiggy.android.perfkit.jankstats.b.f61867e = bVar3;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            try {
                k kVar = Result.b;
                in.swiggy.android.perfkit.recyclerview.f fVarB = cVar.b() ? aVar.b() : null;
                if (cVar.c() || cVar.a()) {
                    eVar = new in.swiggy.android.perfkit.memory.e();
                    application.registerComponentCallbacks(eVar);
                } else {
                    eVar = null;
                }
                ref$ObjectRef.f87429a = eVar;
                failure = new i(fVarB, eVar != null ? new in.swiggy.android.accounts.fragmentservices.impl.e(new androidx.work.impl.model.m(application, 15), eVar, new in.swiggy.android.perfkit.memory.d(cVar.c())) : null, bVar5, cVar.a(), bVar3);
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Throwable thA = Result.a(failure);
            if (thA != null) {
                in.swiggy.android.perfkit.memory.e eVar3 = (in.swiggy.android.perfkit.memory.e) ref$ObjectRef.f87429a;
                if (eVar3 != null) {
                    application.unregisterComponentCallbacks(eVar3);
                }
                in.swiggy.android.perfkit.jankstats.b bVar6 = in.swiggy.android.perfkit.jankstats.b.f61864a;
                in.swiggy.android.perfkit.jankstats.b.d("initialization_create_failed", PerfkitLogLevel.ERROR, "Unable to create JankMonitor", thA);
                return;
            }
            i iVar = (i) failure;
            iVar.y(bVar4);
            try {
                application.registerActivityLifecycleCallbacks(iVar);
                failure2 = Unit.f87273a;
            } catch (Throwable th2) {
                k kVar3 = Result.b;
                failure2 = new Result.Failure(th2);
            }
            Throwable thA2 = Result.a(failure2);
            if (thA2 != null) {
                in.swiggy.android.perfkit.memory.e eVar4 = (in.swiggy.android.perfkit.memory.e) ref$ObjectRef.f87429a;
                if (eVar4 != null) {
                    application.unregisterComponentCallbacks(eVar4);
                }
                in.swiggy.android.perfkit.jankstats.b bVar7 = in.swiggy.android.perfkit.jankstats.b.f61864a;
                in.swiggy.android.perfkit.jankstats.b.d("initialization_register_failed", PerfkitLogLevel.ERROR, "Unable to register JankMonitor lifecycle callbacks", thA2);
            }
            if (failure2 instanceof Result.Failure) {
                return;
            }
            in.swiggy.android.perfkit.jankstats.b.f61866d = iVar;
            for (Pair pair2 : in.swiggy.android.perfkit.jankstats.b.f61868f.a()) {
                String str = (String) pair2.f87263a;
                Activity activity = (Activity) pair2.b;
                in.swiggy.android.perfkit.jankstats.b bVar8 = in.swiggy.android.perfkit.jankstats.b.f61864a;
                in.swiggy.android.perfkit.jankstats.b.e(new in.swiggy.android.perfkit.jankstats.a(str, activity, iVar, 1));
            }
        }
    }

    public final void c() {
        in.swiggy.android.perfkit.e eVar = (in.swiggy.android.perfkit.e) this.f61959h.getF87262a();
        e eVar2 = new e(this.f61953a, this.f61954c);
        Lazy lazy = this.f61957f;
        Application application = eVar.f61855a;
        in.swiggy.android.perfkit.utils.b bVar = eVar.f61857d;
        if (lazy == null) {
            lazy = eVar.b;
        }
        Lazy lazy2 = lazy;
        application.getClass();
        bVar.getClass();
        lazy2.getClass();
        try {
            bVar.b(PerfkitLogLevel.DEBUG, "StartUpTracker init");
            application.registerActivityLifecycleCallbacks(new in.swiggy.android.perfkit.startup.internal.b(application, new t(10), lazy2, bVar, new androidx.compose.foundation.y(11, bVar, eVar2)));
            try {
                long startUptimeMillis = Process.getStartUptimeMillis();
                kotlin.jvm.internal.m.f87446e = startUptimeMillis;
                long j2 = kotlin.jvm.internal.m.f87447f;
                if (j2 - startUptimeMillis > 30000) {
                    kotlin.jvm.internal.m.f87446e = j2;
                }
            } catch (Throwable th) {
                in.swiggy.android.perfkit.logging.a aVar = new in.swiggy.android.perfkit.logging.a("common", "guarded_operation_failed", PerfkitLogLevel.ERROR, "A guarded PerfKit operation failed", null, th, 16);
                in.swiggy.android.perfkit.utils.b bVar2 = com.facebook.appevents.c.f15951c;
                if (bVar2 != null) {
                    bVar2.a(aVar);
                }
            }
            bVar.b(PerfkitLogLevel.DEBUG, "StartUpTracker init done");
        } catch (Throwable th2) {
            in.swiggy.android.perfkit.logging.a aVar2 = new in.swiggy.android.perfkit.logging.a("common", "guarded_operation_failed", PerfkitLogLevel.ERROR, "A guarded PerfKit operation failed", null, th2, 16);
            in.swiggy.android.perfkit.utils.b bVar3 = com.facebook.appevents.c.f15951c;
            if (bVar3 != null) {
                bVar3.a(aVar2);
            }
        }
    }
}
