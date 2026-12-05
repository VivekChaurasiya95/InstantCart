package io.ktor.util.pipeline;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements kotlin.coroutines.jvm.internal.b, kotlin.coroutines.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f86296a = new i();

    @Override // kotlin.coroutines.jvm.internal.b
    public final kotlin.coroutines.jvm.internal.b getCallerFrame() {
        return null;
    }

    @Override // kotlin.coroutines.d
    public final CoroutineContext getContext() {
        return EmptyCoroutineContext.f87364a;
    }

    @Override // kotlin.coroutines.d
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("Failed to capture stack frame. This is usually happens when a coroutine is running so the frame stack is changing quickly and the coroutine debug agent is unable to capture it concurrently. You may retry running your test to see this particular trace.");
    }
}
