package androidx.activity;

import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f170a;
    public final androidx.navigationevent.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g0 f171c;

    public i0(Runnable runnable) {
        this.f170a = runnable;
        androidx.navigationevent.c cVar = new androidx.navigationevent.c(new f0(this, 0));
        this.b = cVar;
        g0 g0Var = new g0();
        this.f171c = g0Var;
        cVar.b(g0Var);
    }

    public final void a(d0 d0Var) {
        d0Var.getClass();
        androidx.navigationevent.c.a(this.b, d0Var.createNavigationEventHandler$activity(new e0(d0Var, null)));
    }

    public final void b(d0 d0Var, LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        d0Var.getClass();
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
            return;
        }
        androidx.navigationevent.e eVarCreateNavigationEventHandler$activity = d0Var.createNavigationEventHandler$activity(new e0(d0Var, lifecycleOwner));
        eVarCreateNavigationEventHandler$activity.g(false);
        androidx.navigationevent.c.a(this.b, eVarCreateNavigationEventHandler$activity);
        h0 h0Var = new h0(eVarCreateNavigationEventHandler$activity, d0Var, this, lifecycle);
        lifecycle.addObserver(h0Var);
        d0Var.addCloseable$activity(h0Var);
    }

    public final void c() {
        this.f171c.a();
    }

    public final void d(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        onBackInvokedDispatcher.getClass();
        androidx.navigationevent.o oVar = new androidx.navigationevent.o(onBackInvokedDispatcher, 0);
        androidx.navigationevent.c cVar = this.b;
        cVar.c(oVar, 1);
        cVar.c(new androidx.navigationevent.o(onBackInvokedDispatcher, 1000000), 0);
    }
}
