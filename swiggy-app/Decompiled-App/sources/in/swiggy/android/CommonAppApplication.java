package in.swiggy.android;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import androidx.work.h0;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.imCart.v0;
import in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsInstrumentationEventSender;
import in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsNewRelicUtil;
import in.swiggy.swiggylytics.core.interfaces.SwiggyOkHttpClientBuilderProvider;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManagerProvider;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsInstrumentationEventProvider;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsNewRelicProvider;
import in.swiggy.swiggylytics.core.models.config.NetworkConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import okhttp3.OkHttpClient;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f2\u00020\u00102\u00020\u00112\u00020\u00122\u00020\u00132\u00020\u00142\u00020\u00152\u00020\u00162\u00020\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/CommonAppApplication;", "Landroid/app/Application;", "Lin/swiggy/android/utils/g;", "Landroidx/work/a;", "Lin/swiggy/android/commonsui/glide/f;", "Lin/swiggy/android/networkutils/b;", "Lin/swiggy/android/cappingsdk/core/a;", "Lcoil/e;", "Lin/swiggy/android/commoninterfaces/m;", "Lcom/moengage/core/listeners/a;", "Lin/swiggy/android/dls/bottomhalfcards/l;", "Ldagger/android/d;", "Lin/swiggy/swiggylytics/core/interfaces/SwiggylyticsConfigManagerProvider;", "Lin/swiggy/swiggylytics/core/interfaces/SwiggyOkHttpClientBuilderProvider;", "Lin/swiggy/android/commoninterfaces/j;", "Lin/swiggy/android/interfaces/d;", "Lin/swiggy/android/interfaces/a;", "Lin/swiggy/android/interfaces/b;", "Lin/swiggy/android/nux_kit/interfaces/a;", "Lin/swiggy/android/commoninterfaces/n;", "Lin/swiggy/swiggylytics/core/interfaces/SwiggylyticsNewRelicProvider;", "Lin/swiggy/swiggylytics/core/interfaces/SwiggylyticsInstrumentationEventProvider;", "Lin/swiggy/android/interfaces/e;", "Lin/swiggy/android/commonapp_kit/interfaces/a;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"DefaultLocale", "VisibleForTests"})
public abstract class CommonAppApplication extends Application implements in.swiggy.android.utils.g, androidx.work.a, in.swiggy.android.commonsui.glide.f, in.swiggy.android.networkutils.b, in.swiggy.android.cappingsdk.core.a, coil.e, in.swiggy.android.commoninterfaces.m, com.moengage.core.listeners.a, in.swiggy.android.dls.bottomhalfcards.l, dagger.android.d, SwiggylyticsConfigManagerProvider, SwiggyOkHttpClientBuilderProvider, in.swiggy.android.commoninterfaces.j, in.swiggy.android.interfaces.d, in.swiggy.android.interfaces.a, in.swiggy.android.interfaces.b, in.swiggy.android.nux_kit.interfaces.a, in.swiggy.android.commoninterfaces.n, SwiggylyticsNewRelicProvider, SwiggylyticsInstrumentationEventProvider, in.swiggy.android.interfaces.e, in.swiggy.android.commonapp_kit.interfaces.a {
    public static String c0 = "";
    public static final Lazy p0 = LazyKt.lazy(new com.moengage.pushamp.internal.e(21));
    public dagger.a A;
    public dagger.a B;
    public dagger.a C;
    public dagger.a D;
    public dagger.a E;
    public dagger.a F;
    public dagger.a G;
    public dagger.a H;
    public dagger.a I;
    public dagger.a J;
    public dagger.a K;
    public dagger.a L;
    public dagger.a M;
    public dagger.a N;
    public Set O;
    public volatile boolean S;
    public volatile boolean U;
    public dagger.a X;
    public dagger.a Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dagger.a f29216a;
    public dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dagger.a f29217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f29218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f29219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f29220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f29221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f29222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f29223i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f29224j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f29225k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f29226l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f29227m;
    public dagger.a n;
    public dagger.a o;
    public dagger.a p;
    public dagger.a q;
    public dagger.a r;
    public dagger.a s;
    public dagger.a t;
    public dagger.a u;
    public dagger.a v;
    public dagger.a w;
    public dagger.a x;
    public dagger.a y;
    public dagger.a z;
    public final Lazy P = LazyKt.lazy(new j(this, 1));
    public WeakReference Q = new WeakReference(null);
    public final AtomicInteger R = new AtomicInteger(0);
    public final Object T = new Object();
    public final ExecutorService V = Executors.newSingleThreadExecutor();
    public final AtomicBoolean W = new AtomicBoolean(false);
    public final Lazy Z = LazyKt.lazy(new j(this, 2));

    @Override // in.swiggy.android.utils.g
    public final void a() {
        in.swiggy.android.commons.utils.w.e("CommonAppApplication", "app went to background");
        com.google.android.gms.dynamite.f.f20944j = true;
        kotlinx.coroutines.n.w(in.swiggy.android.commons.utils.f.a(), null, null, new CommonAppApplication$onBecameBackground$1(this, null), 3);
        int i2 = 0;
        g0.f30331d = false;
        com.facebook.appevents.f.f16029a = true;
        try {
            String str = in.swiggy.android.analytics.gtm.b.b;
            in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) o().get();
            if (!com.bumptech.glide.d.e0(str) || str.equals("-")) {
                str = "ux4-home-page";
            }
            ((in.swiggy.android.analytics.interfaces.a) o().get()).a(aVar.t(str, "app-background", "-", 9999));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("CommonAppApplication", e2);
        }
        com.google.android.gms.analytics.b.o(this).n();
        try {
            com.facebook.internal.x.F(new androidx.work.impl.utils.g(this, 4));
        } catch (Exception e3) {
            in.swiggy.android.commons.utils.w.l("CommonAppApplication", e3);
        }
        kotlinx.coroutines.n.w((d0) p0.getF87262a(), null, null, new CommonAppApplication$persistFiles$2(this, null), 3);
        dagger.a aVar2 = this.v;
        if (aVar2 == null) {
            Intrinsics.l("remoteConfig");
            throw null;
        }
        if (((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar2.get())).a("android_in_app_update", false)) {
            dagger.a aVar3 = this.r;
            if (aVar3 == null) {
                Intrinsics.l("appUpdateManager");
                throw null;
            }
            in.swiggy.android.apputils.appUpdate.e eVar = (in.swiggy.android.apputils.appUpdate.e) aVar3.get();
            com.google.android.play.core.appupdate.e eVar2 = eVar.f30284a;
            synchronized (eVar2) {
                com.google.android.play.core.appupdate.c cVar = eVar2.b;
                synchronized (cVar) {
                    cVar.f22640a.d("unregisterListener", new Object[0]);
                    cVar.f22642d.remove(eVar);
                    cVar.a();
                }
            }
        }
        dagger.a aVar4 = this.f29221g;
        if (aVar4 == null) {
            Intrinsics.l("chatBubbleHelper");
            throw null;
        }
        ((in.swiggy.android.commonapp.helper.a) aVar4.get()).getClass();
        in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a.a();
        HashMap map = in.swiggy.android.commonsui.glide.preload.monitor.b.f32269a;
        long jA = 0;
        for (Map.Entry entry : map.entrySet()) {
            in.swiggy.android.commonsui.glide.preload.monitor.a aVar5 = (in.swiggy.android.commonsui.glide.preload.monitor.a) entry.getValue();
            if (aVar5.c()) {
                jA += aVar5.a();
                i2++;
            }
        }
        if (i2 != 0) {
            long j2 = jA / ((long) i2);
            in.swiggy.android.feature.featureFlags.v2.validation.c cVar2 = in.swiggy.android.commonsui.glide.preload.monitor.b.b;
            if (cVar2 != null) {
                cVar2.f48768a.e("placeholder-average-visibility-time-ux4-home-page", j2, new LinkedHashMap());
            }
            map.clear();
        }
        in.swiggy.android.commonsui.utils.glide.a.f32601a.clear();
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        String processName;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Object next;
        context.getClass();
        super.attachBaseContext(context);
        if (Build.VERSION.SDK_INT >= 28) {
            processName = Application.getProcessName();
        } else {
            processName = null;
            try {
                Object systemService = context.getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                    Iterator<T> it = runningAppProcesses.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((ActivityManager.RunningAppProcessInfo) next).pid != Process.myPid());
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                    if (runningAppProcessInfo != null) {
                        processName = runningAppProcessInfo.processName;
                    }
                }
            } catch (Exception unused) {
            }
        }
        String packageName = context.getPackageName();
        if (processName == null || processName.equals(packageName)) {
            com.google.android.play.core.splitcompat.a.c(context, false);
        }
    }

    @Override // in.swiggy.android.utils.g
    public final void b() {
        in.swiggy.android.commons.utils.w.e("CommonAppApplication", "app came to foreground");
        Lazy lazy = p0;
        kotlinx.coroutines.n.w((d0) lazy.getF87262a(), null, null, new CommonAppApplication$onBecameForeground$1(this, null), 3);
        kotlinx.coroutines.n.w((d0) lazy.getF87262a(), null, null, new CommonAppApplication$onBecameForeground$2(this, null), 3);
        dagger.a aVar = this.v;
        if (aVar == null) {
            Intrinsics.l("remoteConfig");
            throw null;
        }
        if (((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).a("android_in_app_update", false)) {
            dagger.a aVar2 = this.r;
            if (aVar2 == null) {
                Intrinsics.l("appUpdateManager");
                throw null;
            }
            in.swiggy.android.apputils.appUpdate.e eVar = (in.swiggy.android.apputils.appUpdate.e) aVar2.get();
            com.google.android.play.core.appupdate.e eVar2 = eVar.f30284a;
            synchronized (eVar2) {
                com.google.android.play.core.appupdate.c cVar = eVar2.b;
                synchronized (cVar) {
                    cVar.f22640a.d("registerListener", new Object[0]);
                    cVar.f22642d.add(eVar);
                    cVar.a();
                }
            }
        }
        dagger.a aVar3 = this.A;
        if (aVar3 == null) {
            Intrinsics.l("gpsLocationHelper");
            throw null;
        }
        ((in.swiggy.android.apputils.location.a) aVar3.get()).a();
        dagger.a aVar4 = this.E;
        if (aVar4 == null) {
            Intrinsics.l("ozoneTokenFetchAndRefreshManagerObj");
            throw null;
        }
        Object obj = aVar4.get();
        obj.getClass();
        ((in.swiggy.android.feature.ozone.c) ((in.swiggy.android.commons.ozone.a) obj)).a("CommonAppApplication");
        LinkedHashMap linkedHashMap = in.swiggy.android.commonsui.utils.glide.a.f32601a;
        in.swiggy.android.commonsui.utils.glide.a.b = com.facebook.appevents.j.O(((IFeatureFlags) n().get()).getValue("bitmap_size_logging_key"), false);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggyOkHttpClientBuilderProvider
    public final OkHttpClient.Builder c() {
        Object obj = n().get();
        obj.getClass();
        return in.swiggy.android.commons.utils.p.e((IFeatureFlags) obj);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManagerProvider
    public final ArrayList d() {
        dagger.a aVar = this.u;
        if (aVar != null) {
            return ((in.swiggy.android.dependencyconfig.a) aVar.get()).a();
        }
        Intrinsics.l("analyticsFeatureGate");
        throw null;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManagerProvider
    public final SwiggylyticsConfigManager e() {
        dagger.a aVar = this.b;
        if (aVar == null) {
            Intrinsics.l("swiggylyticsConfigManager");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        return (SwiggylyticsConfigManager) obj;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsInstrumentationEventProvider
    public final ISwiggylyticsInstrumentationEventSender f() {
        try {
            dagger.a aVar = this.f29218d;
            if (aVar != null) {
                return (ISwiggylyticsInstrumentationEventSender) aVar.get();
            }
            Intrinsics.l("swiggylyticsInstrumentationEventSender");
            throw null;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("CommonAppApplication", new Throwable(defpackage.w.k("getSwiggylyticsInstrumentationEventSender() Exception ", e2.getMessage())));
            return null;
        }
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsNewRelicProvider
    public final ISwiggylyticsNewRelicUtil g() {
        try {
            dagger.a aVar = this.f29217c;
            if (aVar != null) {
                return (ISwiggylyticsNewRelicUtil) aVar.get();
            }
            Intrinsics.l("swiggylyticsNewRelicUtil");
            throw null;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("CommonAppApplication", new Throwable(defpackage.w.k("getSwiggylyticsNewRelicUtil() Exception ", e2.getMessage())));
            return null;
        }
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManagerProvider
    public final NetworkConfig h() {
        try {
            dagger.a aVar = this.F;
            if (aVar != null) {
                return new NetworkConfig(((in.swiggy.android.tejas.network.retrofit.utils.d) aVar.get()).d());
            }
            Intrinsics.l("networkConfigUtils");
            throw null;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("CommonAppApplication", new Throwable(defpackage.w.k("getNetworkConfig() Exception ", e2.getMessage())));
            return null;
        }
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManagerProvider
    public final Set i() {
        dagger.a aVar = this.f29219e;
        if (aVar != null) {
            return ((in.swiggy.android.swiggylytics.a) aVar.get()).a();
        }
        Intrinsics.l("eventHandlerSetProvider");
        throw null;
    }

    @Override // in.swiggy.android.interfaces.b
    public final void j(in.swiggy.android.base.h hVar) {
        if (hVar instanceof in.swiggy.android.base.g) {
            ((w1) ((SwiggyApplication) this).u()).Z((in.swiggy.android.base.g) hVar);
        }
    }

    public final dagger.a k() {
        dagger.a aVar = this.f29226l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("commonAppInjectService");
        throw null;
    }

    public final dagger.a l() {
        dagger.a aVar = this.f29216a;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("commonAppNavigator");
        throw null;
    }

    public final Activity m() {
        return (Activity) this.Q.get();
    }

    public final dagger.a n() {
        dagger.a aVar = this.J;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("featureFlag");
        throw null;
    }

    public final dagger.a o() {
        dagger.a aVar = this.f29225k;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        r();
        dagger.a aVar = this.D;
        if (aVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        Integer num = ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar.get())).b.f32005e;
        if (num != null) {
            if (num.intValue() != Resources.getSystem().getDisplayMetrics().densityDpi) {
                try {
                    com.airbnb.lottie.n.b(getBaseContext().getApplicationContext());
                } catch (Exception unused) {
                    in.swiggy.android.commons.utils.w.l("CommonAppApplication", new Throwable("Lottie Cache Clear Failed"));
                }
            }
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        AtomicBoolean atomicBoolean = in.swiggy.android.perfkit.e.f61853e;
        kotlin.jvm.internal.m.f87448g = SystemClock.uptimeMillis();
        androidx.compose.ui.graphics.b.h();
        System.currentTimeMillis();
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        ConcurrentLinkedQueue concurrentLinkedQueue = in.swiggy.android.perfmetrics.k.f62131a;
        in.swiggy.android.perfmetrics.k.f62133d = SystemClock.uptimeMillis();
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.d("app_onCreate_event"));
        super.onCreate();
        in.swiggy.android.application.c cVar = (in.swiggy.android.application.c) this.P.getF87262a();
        cVar.getClass();
        Executors.newSingleThreadExecutor().execute(new defpackage.i(cVar, 19));
        if (Build.VERSION.SDK_INT < 30) {
            androidx.work.impl.utils.a.h(cVar.f30184a);
        }
        int i2 = 1;
        g0.f30333f = true;
        if (in.swiggy.android.utils.h.f68024g == null) {
            in.swiggy.android.utils.h.c(this);
        }
        in.swiggy.android.utils.h.f68024g.f68028e.add(this);
        registerActivityLifecycleCallbacks(new com.moengage.core.internal.lifecycle.h(i2));
        com.facebook.appevents.j.b = new com.google.gson.internal.c(12);
        this.V.execute(new i(this, 0));
        registerActivityLifecycleCallbacks(new k(this));
        com.moengage.core.internal.global.a.b.put("ZSAABXBPA4UG8QS646VLDG3V", this);
        in.swiggy.android.perfmetrics.h.f62125g = SystemClock.uptimeMillis() - in.swiggy.android.perfmetrics.k.a();
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.c("app_onCreate_event"));
        androidx.compose.ui.graphics.b.g();
        kotlin.jvm.internal.m.f87449h = SystemClock.uptimeMillis();
    }

    @Override // android.app.Application
    public final void onTerminate() {
        if (in.swiggy.android.utils.h.f68024g == null) {
            in.swiggy.android.utils.h.c(this);
        }
        in.swiggy.android.utils.h.f68024g.f68028e.remove(this);
        dagger.a aVar = v0.f52491a;
        v0.e();
        super.onTerminate();
    }

    public final androidx.work.b p() {
        r();
        androidx.work.impl.model.j jVar = new androidx.work.impl.model.j();
        dagger.a aVar = this.w;
        if (aVar == null) {
            Intrinsics.l("customWorkerFactory");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        jVar.f12629a = (h0) obj;
        String packageName = getPackageName();
        packageName.getClass();
        jVar.f12631d = packageName;
        jVar.b = new h(0);
        jVar.f12630c = new h(1);
        return new androidx.work.b(jVar);
    }

    public final void q() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String packageName = "A1ARLXJTNUTBI";
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            ExecutorService executorService = com.amazon.android.amazonpay.api.a.f14611a;
            if (StringsKt.T("A1ARLXJTNUTBI")) {
                if (applicationContext.getPackageName() != null) {
                    packageName = applicationContext.getPackageName();
                    packageName.getClass();
                } else {
                    packageName = "UNKNOWN";
                }
            }
            InstrumentUtil.init(applicationContext, packageName);
            com.amazon.android.amazonpay.api.a.f14611a.submit(new androidx.profileinstaller.f(applicationContext, 2));
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            in.swiggy.android.commons.utils.w.e("CommonAppApplication", "apb - SDK init Time = " + (jCurrentTimeMillis2 - jCurrentTimeMillis));
            in.swiggy.android.network.interceptors.v.f60258c = Long.valueOf(jCurrentTimeMillis2);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("CommonAppApplication", e2);
            dagger.a aVar = this.f29217c;
            if (aVar != null) {
                ((in.swiggy.android.analytics.i) aVar.get()).a("Amazon Pay_error_event", p0.i(new Pair("payment_platform", "native"), new Pair(FirebaseAnalytics.Param.PAYMENT_TYPE, "Amazon Pay"), new Pair("event_source", "event_source_sdk"), new Pair("op", "op_sdk_init"), new Pair("error_message", b0.F(e2))));
            } else {
                Intrinsics.l("swiggylyticsNewRelicUtil");
                throw null;
            }
        }
    }

    public final void r() {
        if (this.U) {
            return;
        }
        synchronized (this.T) {
            if (this.U) {
                return;
            }
            SwiggyApplication swiggyApplication = (SwiggyApplication) this;
            ((w1) swiggyApplication.u()).inject(swiggyApplication);
            this.U = true;
        }
    }

    public final void s() {
        AtomicBoolean atomicBoolean = in.swiggy.android.apputils.network.f.f30374a;
        Object obj = n().get();
        obj.getClass();
        if (in.swiggy.android.apputils.network.f.d((IFeatureFlags) obj)) {
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            AtomicBoolean atomicBoolean2 = in.swiggy.android.apputils.network.f.f30374a;
            if (atomicBoolean2.compareAndSet(false, true)) {
                Object systemService = applicationContext.getApplicationContext().getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager == null) {
                    atomicBoolean2.set(false);
                    return;
                }
                in.swiggy.android.apputils.network.f.f30375c = connectivityManager;
                in.swiggy.android.apputils.network.d dVarC = in.swiggy.android.apputils.network.f.c(connectivityManager);
                q0 q0Var = in.swiggy.android.apputils.network.f.b;
                q0Var.getClass();
                q0Var.l(null, dVarC);
                try {
                    connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), in.swiggy.android.apputils.network.f.f30377e);
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("NetworkStateMonitor", e2);
                    atomicBoolean2.set(false);
                }
            }
        }
    }
}
