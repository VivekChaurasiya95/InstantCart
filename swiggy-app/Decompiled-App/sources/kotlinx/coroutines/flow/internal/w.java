package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f88041a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function2 f88042c;

    public w(kotlinx.coroutines.flow.h hVar, CoroutineContext coroutineContext) {
        this.f88041a = coroutineContext;
        this.b = kotlinx.coroutines.internal.u.b(coroutineContext);
        this.f88042c = new UndispatchedContextCollector$emitRef$1(hVar, null);
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        Object objB = e.b(this.f88041a, obj, this.b, this.f88042c, dVar);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f87273a;
    }
}
