package androidx.activity;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements LifecycleEventObserver, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.navigationevent.e f167a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Lifecycle f168c;

    public h0(androidx.navigationevent.e eVar, d0 d0Var, i0 i0Var, Lifecycle lifecycle) {
        this.f167a = eVar;
        this.b = d0Var;
        this.f168c = lifecycle;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f168c.removeObserver(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        lifecycleOwner.getClass();
        event.getClass();
        boolean z = event.getTargetState().isAtLeast(Lifecycle.State.STARTED) && this.b.isEnabled();
        androidx.navigationevent.e eVar = this.f167a;
        eVar.g(z);
        if (event == Lifecycle.Event.ON_DESTROY) {
            eVar.f();
            this.f168c.removeObserver(this);
        }
    }
}
