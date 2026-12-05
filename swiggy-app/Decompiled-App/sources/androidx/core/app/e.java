package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f9595a;
    public Activity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9597d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9598e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9599f = false;

    public e(Activity activity) {
        this.b = activity;
        this.f9596c = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.b == activity) {
            this.b = null;
            this.f9598e = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f9598e || this.f9599f || this.f9597d) {
            return;
        }
        Object obj = this.f9595a;
        try {
            Object obj2 = f.f9615c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.f9596c) {
                f.f9619g.postAtFrontOfQueue(new com.google.common.util.concurrent.h(2, f.b.get(activity), obj2));
                this.f9599f = true;
                this.f9595a = null;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.b == activity) {
            this.f9597d = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
