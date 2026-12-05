package com.moengage.core.internal.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.compose.runtime.snapshots.x;
import com.moengage.core.internal.model.t;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24155a = 0;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f24156c;

    public b(t tVar, x xVar) {
        tVar.getClass();
        xVar.getClass();
        this.b = tVar;
        this.f24156c = xVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.f24155a) {
            case 0:
                t tVar = (t) this.b;
                activity.getClass();
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.k(this, activity, 4), 7);
                    ((x) this.f24156c).e(activity);
                } catch (Throwable th) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.initialisation.g(this, 19), 4);
                    return;
                }
                break;
            default:
                activity.getClass();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.f24155a) {
            case 0:
                t tVar = (t) this.b;
                activity.getClass();
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.k(this, activity, 2), 7);
                    ((x) this.f24156c).f(activity);
                } catch (Throwable th) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.initialisation.g(this, 19), 4);
                    return;
                }
                break;
            default:
                activity.getClass();
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        int i2 = this.f24155a;
        activity.getClass();
        switch (i2) {
            case 0:
                com.moengage.core.internal.logger.g.a(((t) this.b).a(), 0, null, null, new com.moengage.core.internal.k(this, activity, 3), 7);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        int i2 = this.f24155a;
        Object obj = this.f24156c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                t tVar = (t) obj2;
                activity.getClass();
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.k(this, activity, 1), 7);
                    x xVar = (x) obj;
                    t tVar2 = (t) xVar.b;
                    try {
                        if (com.bumptech.glide.e.z(tVar2)) {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new c(xVar, 0), 7);
                            com.moengage.core.internal.m.a(activity, tVar2);
                        }
                    } catch (Throwable th) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th, null, new c(xVar, 1), 4);
                        return;
                    }
                } catch (Throwable th2) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new com.moengage.core.internal.initialisation.g(this, 18), 4);
                    return;
                }
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new com.moengage.core.internal.initialisation.g(this, 18), 4);
                break;
            default:
                activity.getClass();
                in.swiggy.android.application.h hVar = (in.swiggy.android.application.h) obj2;
                Executor executor = (Executor) obj;
                boolean z = hVar.f30202m > 0;
                if (z) {
                    executor.execute(new androidx.compose.ui.platform.l(3, new in.swiggy.android.application.d(hVar, Resources.getSystem().getConfiguration().uiMode, z)));
                    break;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        int i2 = this.f24155a;
        activity.getClass();
        bundle.getClass();
        switch (i2) {
            case 0:
                com.moengage.core.internal.logger.g.a(((t) this.b).a(), 0, null, null, new androidx.lifecycle.viewmodel.navigation3.b(this, activity, 1), 7);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        int i2 = this.f24155a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                t tVar = (t) obj;
                activity.getClass();
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.k(this, activity, 6), 7);
                    ((x) this.f24156c).g(activity);
                } catch (Throwable th) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.initialisation.g(this, 21), 4);
                    return;
                }
                break;
            default:
                activity.getClass();
                ((in.swiggy.android.application.h) obj).f30202m++;
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i2 = this.f24155a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                t tVar = (t) obj;
                activity.getClass();
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.k(this, activity, 5), 7);
                    ((x) this.f24156c).h(activity);
                } catch (Throwable th) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.initialisation.g(this, 20), 4);
                    return;
                }
                break;
            default:
                activity.getClass();
                in.swiggy.android.application.h hVar = (in.swiggy.android.application.h) obj;
                int i3 = hVar.f30202m - 1;
                if (i3 < 0) {
                    i3 = 0;
                }
                hVar.f30202m = i3;
                break;
        }
    }

    public b(in.swiggy.android.application.h hVar, Executor executor) {
        this.b = hVar;
        this.f24156c = executor;
    }
}
