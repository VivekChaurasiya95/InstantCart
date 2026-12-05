package coil3.request;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements m, DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lifecycle f13828a;
    public final g1 b;

    public j(Lifecycle lifecycle, g1 g1Var) {
        this.f13828a = lifecycle;
        this.b = g1Var;
    }

    @Override // coil3.request.m
    public final void a() {
        this.f13828a.removeObserver(this);
    }

    @Override // coil3.request.m
    public final Object b(kotlin.coroutines.d dVar) {
        return coil3.util.g.a(this.f13828a, (ContinuationImpl) dVar);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        this.b.e(null);
    }

    @Override // coil3.request.m
    public final void start() {
        this.f13828a.addObserver(this);
    }
}
