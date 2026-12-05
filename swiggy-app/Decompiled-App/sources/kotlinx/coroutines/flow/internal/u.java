package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes8.dex */
public final class u implements kotlin.coroutines.d, kotlin.coroutines.jvm.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.d f88040a;
    public final CoroutineContext b;

    public u(kotlin.coroutines.d dVar, CoroutineContext coroutineContext) {
        this.f88040a = dVar;
        this.b = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.b
    public final kotlin.coroutines.jvm.internal.b getCallerFrame() {
        return (kotlin.coroutines.jvm.internal.b) this.f88040a;
    }

    @Override // kotlin.coroutines.d
    public final CoroutineContext getContext() {
        return this.b;
    }

    @Override // kotlin.coroutines.d
    public final void resumeWith(Object obj) {
        this.f88040a.resumeWith(obj);
    }
}
