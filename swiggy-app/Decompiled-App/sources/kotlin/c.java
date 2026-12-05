package kotlin;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends b implements kotlin.coroutines.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.functions.c f87277a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.coroutines.d f87278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f87279d;

    @Override // kotlin.b
    public final CoroutineSingletons a(Unit unit, kotlin.coroutines.d dVar) {
        this.f87278c = dVar;
        this.b = unit;
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.d
    public final CoroutineContext getContext() {
        return EmptyCoroutineContext.f87364a;
    }

    @Override // kotlin.coroutines.d
    public final void resumeWith(Object obj) {
        this.f87278c = null;
        this.f87279d = obj;
    }
}
