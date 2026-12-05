package kotlinx.coroutines.flow.internal;

import androidx.compose.foundation.text.h2;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.x;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.flow.g f88027d;

    public f(int i2, CoroutineContext coroutineContext, BufferOverflow bufferOverflow, kotlinx.coroutines.flow.g gVar) {
        super(coroutineContext, i2, bufferOverflow);
        this.f88027d = gVar;
    }

    @Override // kotlinx.coroutines.flow.internal.d, kotlinx.coroutines.flow.g
    public final Object collect(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar) {
        if (this.b == -3) {
            CoroutineContext context = dVar.getContext();
            Boolean bool = Boolean.FALSE;
            h2 h2Var = new h2(7);
            CoroutineContext coroutineContext = this.f88025a;
            CoroutineContext coroutineContextPlus = !((Boolean) coroutineContext.fold(bool, h2Var)).booleanValue() ? context.plus(coroutineContext) : x.a(context, coroutineContext, false);
            if (Intrinsics.e(coroutineContextPlus, context)) {
                Object objJ = j(hVar, dVar);
                return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f87273a;
            }
            kotlin.coroutines.e eVar = kotlin.coroutines.f.i1;
            if (Intrinsics.e(coroutineContextPlus.get(eVar), context.get(eVar))) {
                Object objB = e.b(coroutineContextPlus, e.a(hVar, dVar.getContext()), kotlinx.coroutines.internal.u.b(coroutineContextPlus), new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), dVar);
                return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f87273a;
            }
        }
        Object objCollect = super.collect(hVar, dVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final Object f(kotlinx.coroutines.channels.n nVar, kotlin.coroutines.d dVar) {
        Object objJ = j(new t(nVar), dVar);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f87273a;
    }

    public abstract Object j(kotlinx.coroutines.flow.h hVar, kotlin.coroutines.d dVar);

    @Override // kotlinx.coroutines.flow.internal.d
    public final String toString() {
        return this.f88027d + " -> " + super.toString();
    }
}
