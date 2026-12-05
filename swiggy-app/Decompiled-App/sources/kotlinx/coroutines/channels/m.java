package kotlinx.coroutines.channels;

import androidx.compose.foundation.text.t1;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.f0;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends kotlinx.coroutines.a implements n, e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f87766d;

    public m(CoroutineContext coroutineContext, b bVar) {
        super(coroutineContext, true, true);
        this.f87766d = bVar;
    }

    @Override // kotlinx.coroutines.m1, kotlinx.coroutines.g1, kotlinx.coroutines.channels.e
    public final void e(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(A(), null, this);
        }
        y(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.p
    public final Object g(Object obj) {
        return this.f87766d.g(obj);
    }

    @Override // kotlinx.coroutines.channels.e
    public final in.swiggy.klytics.transformer.c h() {
        return this.f87766d.h();
    }

    @Override // kotlinx.coroutines.channels.e
    public final Object i() {
        return this.f87766d.i();
    }

    @Override // kotlinx.coroutines.a
    public final void i0(Throwable th, boolean z) {
        if (this.f87766d.k(th, false) || z) {
            return;
        }
        f0.c(th, this.f87707c);
    }

    @Override // kotlinx.coroutines.channels.e
    public final a iterator() {
        b bVar = this.f87766d;
        bVar.getClass();
        return new a(bVar);
    }

    @Override // kotlinx.coroutines.channels.e
    public final Object j(kotlin.coroutines.d dVar) {
        b bVar = this.f87766d;
        bVar.getClass();
        Object objD = b.D(bVar, (ContinuationImpl) dVar);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objD;
    }

    @Override // kotlinx.coroutines.a
    public final void j0(Object obj) {
        this.f87766d.f(null);
    }

    public final boolean k0(Throwable th) {
        return this.f87766d.k(th, false);
    }

    @Override // kotlinx.coroutines.channels.e
    public final Object l(kotlin.coroutines.d dVar) {
        return this.f87766d.l(dVar);
    }

    public final void l0(t1 t1Var) {
        b bVar = this.f87766d;
        bVar.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f87745l;
        while (!atomicReferenceFieldUpdater.compareAndSet(bVar, null, t1Var)) {
            if (atomicReferenceFieldUpdater.get(bVar) != null) {
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(bVar);
                    com.google.android.play.core.appupdate.internal.l lVar = c.q;
                    if (obj != lVar) {
                        if (obj == c.r) {
                            defpackage.e.f("Another handler was already registered and successfully invoked");
                            return;
                        } else {
                            com.google.gson.internal.c.j(obj, "Another handler is already registered: ");
                            return;
                        }
                    }
                    com.google.android.play.core.appupdate.internal.l lVar2 = c.r;
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(bVar, lVar, lVar2)) {
                            t1Var.invoke(bVar.r());
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(bVar) == lVar);
                }
            }
        }
    }

    @Override // kotlinx.coroutines.channels.p
    public final Object n(Object obj, kotlin.coroutines.d dVar) {
        return this.f87766d.n(obj, dVar);
    }

    @Override // kotlinx.coroutines.m1
    public final void y(Throwable th) {
        CancellationException cancellationException = (CancellationException) th;
        this.f87766d.k(cancellationException, true);
        x(cancellationException);
    }
}
