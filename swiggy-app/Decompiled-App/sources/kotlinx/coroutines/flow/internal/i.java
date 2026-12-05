package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.jvm.functions.c f88031e;

    public i(kotlin.jvm.functions.c cVar, kotlinx.coroutines.flow.g gVar, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        super(i2, coroutineContext, bufferOverflow, gVar);
        this.f88031e = cVar;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final d g(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return new i(this.f88031e, this.f88027d, coroutineContext, i2, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.f
    public final Object j(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) throws Throwable {
        Object objK = kotlinx.coroutines.n.k(new ChannelFlowTransformLatest$flowCollect$3(this, hVar, null), dVar);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f87273a;
    }
}
