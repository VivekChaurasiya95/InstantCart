package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes3.dex */
public class q extends kotlinx.coroutines.a implements kotlin.coroutines.jvm.internal.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.coroutines.d f88131d;

    public q(kotlin.coroutines.d dVar, CoroutineContext coroutineContext) {
        super(coroutineContext, true, true);
        this.f88131d = dVar;
    }

    @Override // kotlinx.coroutines.m1
    public final boolean V() {
        return true;
    }

    @Override // kotlin.coroutines.jvm.internal.b
    public final kotlin.coroutines.jvm.internal.b getCallerFrame() {
        kotlin.coroutines.d dVar = this.f88131d;
        if (dVar instanceof kotlin.coroutines.jvm.internal.b) {
            return (kotlin.coroutines.jvm.internal.b) dVar;
        }
        return null;
    }

    public void k0() {
    }

    @Override // kotlinx.coroutines.m1
    public void p(Object obj) {
        f.d(kotlinx.coroutines.n.x(obj), kotlin.coroutines.intrinsics.a.c(this.f88131d));
    }

    @Override // kotlinx.coroutines.m1
    public void t(Object obj) {
        this.f88131d.resumeWith(kotlinx.coroutines.n.x(obj));
    }
}
