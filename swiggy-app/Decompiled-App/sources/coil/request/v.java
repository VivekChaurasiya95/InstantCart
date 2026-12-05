package coil.request;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final coil.g f13387a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final coil.target.a f13388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lifecycle f13389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g1 f13390e;

    public v(coil.g gVar, k kVar, coil.target.a aVar, Lifecycle lifecycle, g1 g1Var) {
        this.f13387a = gVar;
        this.b = kVar;
        this.f13388c = aVar;
        this.f13389d = lifecycle;
        this.f13390e = g1Var;
    }

    @Override // coil.request.r
    public final void a() {
        coil.target.a aVar = this.f13388c;
        if (aVar.b.isAttachedToWindow()) {
            return;
        }
        w wVarC = coil.util.h.c(aVar.b);
        v vVar = wVarC.f13393d;
        if (vVar != null) {
            Lifecycle lifecycle = vVar.f13389d;
            vVar.f13390e.e(null);
            coil.target.a aVar2 = vVar.f13388c;
            if (aVar2 instanceof LifecycleObserver) {
                lifecycle.removeObserver(aVar2);
            }
            lifecycle.removeObserver(vVar);
        }
        wVarC.f13393d = this;
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // coil.request.r
    public final void c() {
        Lifecycle lifecycle = this.f13389d;
        lifecycle.addObserver(this);
        coil.target.a aVar = this.f13388c;
        if (aVar instanceof LifecycleObserver) {
            coil.target.a aVar2 = aVar;
            lifecycle.removeObserver(aVar2);
            lifecycle.addObserver(aVar2);
        }
        w wVarC = coil.util.h.c(aVar.b);
        v vVar = wVarC.f13393d;
        if (vVar != null) {
            Lifecycle lifecycle2 = vVar.f13389d;
            vVar.f13390e.e(null);
            coil.target.a aVar3 = vVar.f13388c;
            if (aVar3 instanceof LifecycleObserver) {
                lifecycle2.removeObserver(aVar3);
            }
            lifecycle2.removeObserver(vVar);
        }
        wVarC.f13393d = this;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        coil.util.h.c(this.f13388c.b).a();
    }
}
