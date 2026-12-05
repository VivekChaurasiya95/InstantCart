package com.moengage.core.internal.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import in.swiggy.android.commons.utils.w;
import java.util.Set;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24162a;

    public /* synthetic */ h(int i2) {
        this.f24162a = i2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.f24162a) {
            case 0:
                activity.getClass();
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.k(this, activity, 13), 7);
                Set set = m.f24167a;
                int i2 = com.moengage.core.internal.inapp.a.f24128a;
                break;
            default:
                w.e("h", "Activity created:" + activity.getLocalClassName() + " " + System.identityHashCode(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.f24162a) {
            case 0:
                activity.getClass();
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.k(this, activity, 12), 7);
                Set set = m.f24167a;
                int i2 = com.moengage.core.internal.inapp.a.f24128a;
                break;
            default:
                w.e("h", "Activity destroyed:" + activity.getLocalClassName() + " " + System.identityHashCode(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.f24162a) {
            case 0:
                activity.getClass();
                break;
            default:
                w.e("h", "Activity paused:" + activity.getLocalClassName() + " " + System.identityHashCode(activity));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.f24162a) {
            case 0:
                activity.getClass();
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.k(this, activity, 11), 7);
                Set set = m.f24167a;
                int i2 = com.moengage.core.internal.inapp.a.f24128a;
                break;
            default:
                w.e("h", "Activity resumed:" + activity.getLocalClassName() + " " + System.identityHashCode(activity));
                if (activity instanceof in.swiggy.android.commoninterfaces.b) {
                    String strL = ((in.swiggy.android.commoninterfaces.b) activity).l();
                    if (!strL.contains("landing")) {
                        in.swiggy.android.analytics.gtm.b.d(strL);
                    }
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.f24162a) {
            case 0:
                activity.getClass();
                bundle.getClass();
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new androidx.lifecycle.viewmodel.navigation3.b(this, activity, 2), 7);
                break;
            default:
                w.e("h", "Activity onActivitySaveInstanceState:" + activity.getLocalClassName() + " " + System.identityHashCode(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.f24162a) {
            case 0:
                activity.getClass();
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.k(this, activity, 15), 7);
                Set set = m.f24167a;
                int i2 = com.moengage.core.internal.inapp.a.f24128a;
                break;
            default:
                w.e("h", "Activity started:" + activity.getLocalClassName() + " " + System.identityHashCode(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.f24162a) {
            case 0:
                activity.getClass();
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.k(this, activity, 14), 7);
                Set set = m.f24167a;
                int i2 = com.moengage.core.internal.inapp.a.f24128a;
                break;
            default:
                w.e("h", "Activity stopped:" + activity.getLocalClassName() + " " + System.identityHashCode(activity));
                break;
        }
    }
}
