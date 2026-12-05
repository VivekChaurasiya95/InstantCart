package coil.request;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lifecycle f13318a;
    public final g1 b;

    public a(Lifecycle lifecycle, g1 g1Var) {
        this.f13318a = lifecycle;
        this.b = g1Var;
    }

    @Override // coil.request.r
    public final void b() {
        this.f13318a.removeObserver(this);
    }

    @Override // coil.request.r
    public final void c() {
        this.f13318a.addObserver(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        this.b.e(null);
    }
}
