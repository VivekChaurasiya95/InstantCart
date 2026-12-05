package in.swiggy.swiggylytics.core.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.i;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class AppResume implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static AppResume f85687f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f85688a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f85689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CopyOnWriteArrayList f85690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f85691e;

    public interface ForegroundListener {
        void a();

        void b();
    }

    public static AppResume a(Application application) {
        AppResume appResume = f85687f;
        if (appResume == null && appResume == null) {
            AppResume appResume2 = new AppResume();
            appResume2.f85688a = false;
            appResume2.b = true;
            appResume2.f85689c = new Handler(Looper.getMainLooper());
            appResume2.f85690d = new CopyOnWriteArrayList();
            f85687f = appResume2;
            application.registerActivityLifecycleCallbacks(appResume2);
        }
        return f85687f;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Handler handler = this.f85689c;
        this.b = true;
        i iVar = this.f85691e;
        if (iVar != null) {
            handler.removeCallbacks(iVar);
        }
        i iVar2 = new i(this, 24);
        this.f85691e = iVar2;
        handler.postDelayed(iVar2, 500L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.b = false;
        boolean z = this.f85688a;
        this.f85688a = true;
        i iVar = this.f85691e;
        if (iVar != null) {
            this.f85689c.removeCallbacks(iVar);
        }
        if (z) {
            LogInstrumentation.i("in.swiggy.swiggylytics.core.utils.AppResume", "still foreground");
            return;
        }
        LogInstrumentation.i("in.swiggy.swiggylytics.core.utils.AppResume", "went foreground");
        Iterator it = this.f85690d.iterator();
        while (it.hasNext()) {
            try {
                ((ForegroundListener) it.next()).b();
            } catch (Exception e2) {
                LogInstrumentation.e("in.swiggy.swiggylytics.core.utils.AppResume", "Listener threw exception!", e2);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
