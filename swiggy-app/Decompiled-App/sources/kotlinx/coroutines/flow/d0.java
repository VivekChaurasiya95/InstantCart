package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements g0, g, kotlinx.coroutines.flow.internal.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f87958a;
    private final g1 job;

    public d0(b0 b0Var, u1 u1Var) {
        this.f87958a = b0Var;
        this.job = u1Var;
    }

    @Override // kotlinx.coroutines.flow.internal.p
    public final g c(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return k.f(this, coroutineContext, i2, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(h hVar, kotlin.coroutines.d dVar) {
        return this.f87958a.collect(hVar, dVar);
    }
}
