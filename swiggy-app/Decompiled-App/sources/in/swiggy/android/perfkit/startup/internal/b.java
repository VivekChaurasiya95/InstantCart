package in.swiggy.android.perfkit.startup.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Window;
import androidx.compose.foundation.y;
import androidx.fragment.app.Fragment;
import curtains.h;
import defpackage.w;
import in.swiggy.android.mvvm.home.viewmodel.t;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import in.swiggy.android.perfkit.startup.internal.app_lifecycle.e;
import in.swiggy.android.perfkit.startup.internal.app_lifecycle.f;
import in.swiggy.android.perfkit.startup.internal.data.ActivityState;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.collections.g0;
import kotlin.collections.p0;
import kotlin.collections.t0;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f62073a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.perfkit.utils.b f62074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f62075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f62076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f62077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f62078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f62079h;

    public b(Application application, t tVar, Lazy lazy, in.swiggy.android.perfkit.utils.b bVar, y yVar) {
        application.getClass();
        bVar.getClass();
        this.f62073a = application;
        this.b = lazy;
        this.f62074c = bVar;
        this.f62075d = yVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0058  */
    public static final void a(b bVar) throws PackageManager.NameNotFoundException {
        boolean z;
        String strH;
        Application application = bVar.f62073a;
        application.getClass();
        d dVar = new d(application);
        Thread.setDefaultUncaughtExceptionHandler(new c(dVar, Thread.getDefaultUncaughtExceptionHandler()));
        in.swiggy.android.perfkit.startup.internal.data.a aVarA = d.a(dVar);
        dVar.b().edit().putLong("last_cold_launch_time", System.currentTimeMillis()).apply();
        long j2 = m.f87446e;
        if (j2 == 0 || m.f87447f == 0 || m.f87448g == 0 || m.f87449h == 0) {
            z = false;
        } else {
            long j3 = m.f87450i;
            if (j3 == 0 || j3 - j2 >= 30000) {
                z = false;
            } else {
                z = true;
            }
        }
        y yVar = bVar.f62075d;
        if (z) {
            yVar.invoke(new in.swiggy.android.perfkit.a(new in.swiggy.android.perfkit.startup.b(), aVarA, m.f87452k, m.f87453l, m.f87454m));
            return;
        }
        if (j2 == 0) {
            strH = "Not able to track process start time";
        } else if (m.f87447f == 0) {
            strH = "Not able to track content provider start time";
        } else if (m.f87448g == 0) {
            strH = "Not able to App created. Please make sure that AppStartUpTracer.start() added before super.onCreate() on App OnCreate.";
        } else if (m.f87449h == 0) {
            strH = "Not able to track the end of App.onCreate()";
        } else {
            long j4 = m.f87450i;
            if (j4 == 0) {
                strH = "Not able to track first draw";
            } else {
                long j5 = j4 - j2;
                strH = j5 >= 30000 ? w.h(j5, "Process start to first draw is ", ". it exceeded 30 Sec. check android.os.Process.getStartUptimeMillis() returning right values") : "unknown";
            }
        }
        yVar.invoke(new in.swiggy.android.perfkit.b(new IllegalStateException(strH)));
    }

    public static final void b(b bVar, String str, ActivityManager.RunningAppProcessInfo runningAppProcessInfo, String str2) throws PackageManager.NameNotFoundException {
        ActivityState activityState;
        LinkedHashMap linkedHashMap = f.f62069a;
        if (linkedHashMap.containsKey(str)) {
            in.swiggy.android.perfkit.startup.internal.app_lifecycle.c cVar = (in.swiggy.android.perfkit.startup.internal.app_lifecycle.c) p0.d(linkedHashMap, str);
            if (cVar.f62062a) {
                activityState = cVar.b ? ActivityState.CREATED_WITH_STATE : ActivityState.CREATED_NO_STATE;
            } else {
                LinkedHashMap linkedHashMap2 = f.b;
                activityState = (linkedHashMap2.containsKey(str) && !((e) p0.d(linkedHashMap2, str)).f62068a) ? ActivityState.RESUMED : ActivityState.STARTED;
            }
            ActivityState activityState2 = activityState;
            Application application = bVar.f62073a;
            application.getClass();
            d dVar = new d(application);
            Thread.setDefaultUncaughtExceptionHandler(new c(dVar, Thread.getDefaultUncaughtExceptionHandler()));
            in.swiggy.android.perfkit.startup.internal.data.a aVarA = d.a(dVar);
            dVar.b().edit().putLong("last_cold_launch_time", System.currentTimeMillis()).apply();
            LinkedHashMap linkedHashMap3 = f.f62070c;
            if (linkedHashMap3.containsKey(str)) {
                LinkedHashMap linkedHashMap4 = f.b;
                if (linkedHashMap4.containsKey(str)) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    bVar.f62075d.invoke(new in.swiggy.android.perfkit.c(new in.swiggy.android.perfkit.f(jUptimeMillis - ((in.swiggy.android.perfkit.startup.internal.app_lifecycle.d) p0.d(linkedHashMap3, str)).f62067a, jUptimeMillis - ((in.swiggy.android.perfkit.startup.internal.app_lifecycle.c) p0.d(linkedHashMap, str)).f62066f, Long.valueOf(((in.swiggy.android.perfkit.startup.internal.app_lifecycle.d) p0.d(linkedHashMap3, str)).f62067a - ((in.swiggy.android.perfkit.startup.internal.app_lifecycle.c) p0.d(linkedHashMap, str)).f62066f), Long.valueOf(((in.swiggy.android.perfkit.startup.internal.app_lifecycle.d) p0.d(linkedHashMap3, str)).f62067a - ((e) p0.d(linkedHashMap4, str)).b)), aVarA, activityState2, runningAppProcessInfo != null ? Integer.valueOf(runningAppProcessInfo.importance) : null, cVar.f62064d, cVar.f62063c, cVar.f62065e, str2));
                }
            }
        }
    }

    public static Fragment c(List list) {
        Iterator it = g0.G(list).iterator();
        while (true) {
            ListIterator listIterator = ((t0) it).f87350a;
            if (!listIterator.hasPrevious()) {
                return null;
            }
            Fragment fragment = (Fragment) listIterator.previous();
            if (fragment.isResumed() && fragment.getView() != null) {
                List<Fragment> fragments = fragment.getChildFragmentManager().getFragments();
                fragments.getClass();
                Fragment fragmentC = c(fragments);
                return fragmentC != null ? fragmentC : fragment;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Window window;
        activity.getClass();
        f.b(activity, bundle);
        if (!this.f62077f) {
            this.f62077f = true;
            m.f87451j = SystemClock.uptimeMillis();
            m.f87452k = activity.getLocalClassName();
            m.f87453l = String.valueOf(activity.getReferrer());
            m.f87454m = activity.getIntent();
        }
        if (this.f62076e || (window = activity.getWindow()) == null) {
            return;
        }
        h.b(window, new in.swiggy.android.feature.bottombar.c(this, 24));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        f.f62069a.remove(Integer.toHexString(System.identityHashCode(activity)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
        f.f62070c.remove(Integer.toHexString(System.identityHashCode(activity)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        f.b(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreResumed(Activity activity) {
        activity.getClass();
        f.c(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreStarted(Activity activity) {
        activity.getClass();
        if (!this.f62079h) {
            this.f62079h = true;
            m.o = SystemClock.uptimeMillis();
        }
        f.d(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        try {
            String strC = f.c(activity);
            if (!this.f62078g) {
                this.f62078g = true;
                m.n = SystemClock.uptimeMillis();
            }
            if (f.f62071d == null) {
                in.swiggy.android.perfkit.utils.b bVar = this.f62074c;
                bVar.getClass();
                bVar.b(PerfkitLogLevel.DEBUG, "launchInProgress is null");
            } else {
                Window window = activity.getWindow();
                window.getClass();
                h.b(window, new androidx.compose.foundation.relocation.f(8, this, activity, strC));
            }
        } catch (Throwable th) {
            in.swiggy.android.perfkit.logging.a aVar = new in.swiggy.android.perfkit.logging.a("common", "guarded_operation_failed", PerfkitLogLevel.ERROR, "A guarded PerfKit operation failed", null, th, 16);
            in.swiggy.android.perfkit.utils.b bVar2 = com.facebook.appevents.c.f15951c;
            if (bVar2 != null) {
                bVar2.a(aVar);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
        if (!this.f62079h) {
            this.f62079h = true;
            m.o = SystemClock.uptimeMillis();
        }
        f.d(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
        LinkedHashMap linkedHashMap = f.b;
        linkedHashMap.remove(Integer.toHexString(System.identityHashCode(activity)));
        if (linkedHashMap.isEmpty()) {
            f.f62072e = Long.valueOf(SystemClock.elapsedRealtime());
        }
    }
}
