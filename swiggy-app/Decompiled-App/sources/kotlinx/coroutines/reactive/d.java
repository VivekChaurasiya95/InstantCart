package kotlinx.coroutines.reactive;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements kotlin.coroutines.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CoroutineContext f88196a;
    public final /* synthetic */ e b;

    public d(CoroutineContext coroutineContext, e eVar) {
        this.f88196a = coroutineContext;
        this.b = eVar;
    }

    @Override // kotlin.coroutines.d
    public final CoroutineContext getContext() {
        return this.f88196a;
    }

    @Override // kotlin.coroutines.d
    public final void resumeWith(Object obj) throws Throwable {
        e eVar = this.b;
        com.bumptech.glide.e.T(new FlowSubscription$createInitialContinuation$1$1(1, eVar, e.class, "flowProcessing", "flowProcessing(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), eVar);
    }
}
