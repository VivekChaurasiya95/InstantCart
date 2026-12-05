package kotlinx.coroutines.flow.internal;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.x;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Iterable f88032d;

    public /* synthetic */ j(Iterable iterable) {
        this(iterable, EmptyCoroutineContext.f87364a, -2, BufferOverflow.SUSPEND);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final Object f(kotlinx.coroutines.channels.n nVar, kotlin.coroutines.d dVar) {
        t tVar = new t(nVar);
        Iterator it = this.f88032d.iterator();
        while (it.hasNext()) {
            kotlinx.coroutines.n.w(nVar, null, null, new ChannelLimitedFlowMerge$collectTo$2$1((kotlinx.coroutines.flow.g) it.next(), tVar, null), 3);
        }
        return Unit.f87273a;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final d g(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return new j(this.f88032d, coroutineContext, i2, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final kotlinx.coroutines.channels.e i(d0 d0Var) {
        ChannelFlow$collectToFun$1 channelFlow$collectToFun$1 = new ChannelFlow$collectToFun$1(this, null);
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        kotlinx.coroutines.channels.m mVar = new kotlinx.coroutines.channels.m(x.b(d0Var, this.f88025a), kotlinx.coroutines.channels.l.a(this.b, 4, bufferOverflow));
        coroutineStart.invoke(channelFlow$collectToFun$1, mVar, mVar);
        return mVar;
    }

    public j(Iterable iterable, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        super(coroutineContext, i2, bufferOverflow);
        this.f88032d = iterable;
    }
}
