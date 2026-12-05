package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes3.dex */
public class c extends kotlinx.coroutines.flow.internal.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f87954d;

    public c(Function2 function2, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        super(coroutineContext, i2, bufferOverflow);
        this.f87954d = function2;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public Object f(kotlinx.coroutines.channels.n nVar, kotlin.coroutines.d dVar) {
        Object objInvoke = this.f87954d.invoke(nVar, dVar);
        return objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED ? objInvoke : Unit.f87273a;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public kotlinx.coroutines.flow.internal.d g(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return new c(this.f87954d, coroutineContext, i2, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final String toString() {
        return "block[" + this.f87954d + "] -> " + super.toString();
    }
}
