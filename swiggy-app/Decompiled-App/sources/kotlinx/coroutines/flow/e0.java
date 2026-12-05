package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements p0, g, kotlinx.coroutines.flow.internal.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f87960a;
    private final g1 job;

    public e0(c0 c0Var, u1 u1Var) {
        this.f87960a = c0Var;
        this.job = u1Var;
    }

    @Override // kotlinx.coroutines.flow.internal.p
    public final g c(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return (((i2 < 0 || i2 >= 2) && i2 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? k.f(this, coroutineContext, i2, bufferOverflow) : this;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(h hVar, kotlin.coroutines.d dVar) {
        return this.f87960a.collect(hVar, dVar);
    }

    @Override // kotlinx.coroutines.flow.p0
    public final Object getValue() {
        return this.f87960a.getValue();
    }
}
