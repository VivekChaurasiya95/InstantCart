package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends kotlinx.coroutines.flow.internal.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f87951f = AtomicIntegerFieldUpdater.newUpdater(b.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.channels.e f87952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f87953e;

    public /* synthetic */ b(kotlinx.coroutines.channels.e eVar, boolean z) {
        this(eVar, z, EmptyCoroutineContext.f87364a, -3, BufferOverflow.SUSPEND);
    }

    @Override // kotlinx.coroutines.flow.internal.d, kotlinx.coroutines.flow.g
    public final Object collect(h hVar, kotlin.coroutines.d dVar) throws Throwable {
        if (this.b != -3) {
            Object objCollect = super.collect(hVar, dVar);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
        }
        boolean z = this.f87953e;
        if (z && f87951f.getAndSet(this, 1) == 1) {
            defpackage.e.f("ReceiveChannel.consumeAsFlow can be collected just once");
            return null;
        }
        Object objE = k.e(hVar, this.f87952d, z, dVar);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final String d() {
        return "channel=" + this.f87952d;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final Object f(kotlinx.coroutines.channels.n nVar, kotlin.coroutines.d dVar) throws Throwable {
        Object objE = k.e(new kotlinx.coroutines.flow.internal.t(nVar), this.f87952d, this.f87953e, dVar);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final kotlinx.coroutines.flow.internal.d g(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return new b(this.f87952d, this.f87953e, coroutineContext, i2, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final g h() {
        return new b(this.f87952d, this.f87953e);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final kotlinx.coroutines.channels.e i(kotlinx.coroutines.d0 d0Var) {
        if (!this.f87953e || f87951f.getAndSet(this, 1) != 1) {
            return this.b == -3 ? this.f87952d : super.i(d0Var);
        }
        defpackage.e.f("ReceiveChannel.consumeAsFlow can be collected just once");
        return null;
    }

    public b(kotlinx.coroutines.channels.e eVar, boolean z, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        super(coroutineContext, i2, bufferOverflow);
        this.f87952d = eVar;
        this.f87953e = z;
    }
}
