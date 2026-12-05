package com.moengage.core.internal.lifecycle;

import android.content.Context;
import androidx.appcompat.app.n;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Set;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public final class i implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24163a;

    public i(Context context) {
        context.getClass();
        this.f24163a = context;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(5, null, null, new f(this, 3), 6);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(5, null, null, new com.moengage.core.internal.debugger.crashtracker.a(this, 20), 6);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(5, null, null, new com.moengage.core.internal.debugger.crashtracker.a(this, 19), 6);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(5, null, null, new f(this, 4), 6);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        int i2 = 4;
        try {
            Set set = m.f24167a;
            Context context = this.f24163a;
            context.getClass();
            try {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new f(11), 7);
                com.google.android.play.core.appupdate.b.b = true;
                com.moengage.core.internal.global.b.a().execute(new androidx.profileinstaller.f(context, i2));
            } catch (Throwable th) {
                Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new f(12), 4);
            }
        } catch (Throwable th2) {
            Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th2, null, new f(this, 5), 4);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        int i2 = 1;
        try {
            Set set = m.f24167a;
            Context context = this.f24163a;
            context.getClass();
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(29), 7);
            com.google.android.play.core.appupdate.b.b = false;
            com.moengage.core.internal.global.b.a().execute(new n(context, i2));
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.debugger.crashtracker.a(this, 18), 4);
        }
    }
}
