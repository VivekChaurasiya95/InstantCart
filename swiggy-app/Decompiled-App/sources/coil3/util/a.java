package coil3.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import coil3.m;
import coil3.n;
import coil3.o;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f13881a;
    public final /* synthetic */ androidx.browser.customtabs.d b;

    public a(androidx.browser.customtabs.d dVar, o oVar) {
        this.b = dVar;
        n nVar = oVar.f13767a;
        androidx.core.view.accessibility.d dVar2 = m.f13678a;
        Object obj = nVar.b.n.f13608a.get(m.f13680d);
        this.f13881a = ((Number) (obj == null ? Double.valueOf(1.0d) : obj)).doubleValue();
    }

    public final void a(Context context) {
        long j2;
        double d2 = this.f13881a;
        if (d2 == 1.0d) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
        androidx.browser.customtabs.d dVar = this.b;
        o oVar = (o) ((WeakReference) dVar.f896c).get();
        if (oVar == null) {
            dVar.m();
            return;
        }
        coil3.memory.d dVarC = oVar.c();
        if (dVarC != null) {
            synchronized (dVarC.f13686c) {
                j2 = dVarC.f13685a.f1917a;
            }
            dVarC.a((long) (d2 * j2));
        }
    }

    public final void b(Context context) {
        long j2;
        if (this.f13881a == 1.0d) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this);
        androidx.browser.customtabs.d dVar = this.b;
        o oVar = (o) ((WeakReference) dVar.f896c).get();
        if (oVar == null) {
            dVar.m();
            return;
        }
        coil3.memory.d dVarC = oVar.c();
        if (dVarC != null) {
            synchronized (dVarC.f13686c) {
                j2 = dVarC.f13685a.f1917a;
            }
            dVarC.a(j2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
