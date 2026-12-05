package com.mixpanel.android.mpmetrics;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Double f23568g;
    public com.google.android.material.snackbar.g b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f23572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f23573f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f23569a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23570c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23571d = true;

    public u(t tVar, o oVar) {
        this.f23572e = tVar;
        this.f23573f = oVar;
        if (f23568g == null) {
            f23568g = Double.valueOf(System.currentTimeMillis());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f23571d = true;
        com.google.android.material.snackbar.g gVar = this.b;
        Handler handler = this.f23569a;
        if (gVar != null) {
            handler.removeCallbacks(gVar);
        }
        com.google.android.material.snackbar.g gVar2 = new com.google.android.material.snackbar.g(this, 2);
        this.b = gVar2;
        handler.postDelayed(gVar2, 500L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        new WeakReference(activity);
        this.f23571d = false;
        boolean z = this.f23570c;
        this.f23570c = true;
        com.google.android.material.snackbar.g gVar = this.b;
        if (gVar != null) {
            this.f23569a.removeCallbacks(gVar);
        }
        if (z) {
            return;
        }
        f23568g = Double.valueOf(System.currentTimeMillis());
        this.f23572e.f23564j.b();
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
