package com.moengage.core.internal.lifecycle;

import android.content.Context;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.moengage.core.internal.model.t;

/* JADX INFO: loaded from: classes.dex */
public final class g implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24161a;
    public final t b;

    public g(Context context, t tVar) {
        context.getClass();
        tVar.getClass();
        this.f24161a = context;
        this.b = tVar;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new f(this, 1), 7);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(this, 15), 7);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(this, 17), 7);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new f(this, 0), 7);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        t tVar = this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new f(this, 2), 7);
        try {
            com.moengage.core.internal.f fVarC = com.moengage.core.internal.h.c(tVar);
            Context context = this.f24161a;
            context.getClass();
            fVarC.f24093a.c().e(new com.moengage.core.internal.executor.e("APP_OPEN", false, new com.moengage.core.internal.e(fVarC, context)));
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new f(this, 2), 4);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        t tVar = this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.debugger.crashtracker.a(this, 16), 7);
        try {
            com.moengage.core.internal.f fVarC = com.moengage.core.internal.h.c(tVar);
            Context context = this.f24161a;
            context.getClass();
            fVarC.f24093a.c().e(new com.moengage.core.internal.executor.e("APP_CLOSE", false, new com.moengage.core.internal.d(fVarC, context, 1)));
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.debugger.crashtracker.a(this, 16), 4);
        }
    }
}
