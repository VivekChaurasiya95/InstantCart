package in.swiggy.android.commonapp.search.compose.result.veg;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.navigation.p0;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements LifecycleOwner, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f31712a;
    public final LifecycleRegistry b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f31713c;

    public c(d dVar, p0 p0Var) {
        this.f31713c = dVar;
        this.f31712a = p0Var;
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
        this.b = lifecycleRegistry;
    }

    public final void a() {
        LifecycleRegistry lifecycleRegistry = this.b;
        if (lifecycleRegistry.getState() != Lifecycle.State.CREATED) {
            return;
        }
        d dVar = this.f31713c;
        dVar.f31714a.getSupportFragmentManager().setFragmentResultListener(dVar.b, this, new com.phonepe.intent.sdk.api.c(3, dVar, this));
        lifecycleRegistry.setCurrentState(Lifecycle.State.STARTED);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        LifecycleRegistry lifecycleRegistry = this.b;
        Lifecycle.State state = lifecycleRegistry.getState();
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state == state2) {
            return;
        }
        d dVar = this.f31713c;
        if (dVar.f31717e == this) {
            dVar.f31717e = null;
        }
        lifecycleRegistry.setCurrentState(state2);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }
}
