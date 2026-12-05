package kotlinx.coroutines.flow;

import androidx.compose.foundation.text.h2;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h2 f88052a = new h2(10);
    public static final com.google.android.play.core.appupdate.internal.l b = new com.google.android.play.core.appupdate.internal.l("NO_VALUE", 2);

    public static final j0 a(int i2, int i3, BufferOverflow bufferOverflow) {
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(i2, "replay cannot be negative, but was "));
            return null;
        }
        if (i3 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(i3, "extraBufferCapacity cannot be negative, but was "));
            return null;
        }
        if (i2 <= 0 && i3 <= 0 && bufferOverflow != BufferOverflow.SUSPEND) {
            kotlinx.io.a.x(bufferOverflow, "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ");
            return null;
        }
        int i4 = i3 + i2;
        if (i4 < 0) {
            i4 = Integer.MAX_VALUE;
        }
        return new j0(i2, i4, bufferOverflow);
    }

    public static /* synthetic */ j0 b(int i2, int i3, BufferOverflow bufferOverflow, int i4) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return a(i2, i3, bufferOverflow);
    }

    public static final void c(Object[] objArr, long j2, Object obj) {
        objArr[((int) j2) & (objArr.length - 1)] = obj;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0030  */
    public static final com.google.android.exoplayer2.util.r d(g gVar, int i2) {
        kotlinx.coroutines.channels.e.j1.getClass();
        int i3 = kotlinx.coroutines.channels.d.b;
        if (i2 >= i3) {
            i3 = i2;
        }
        int i4 = i3 - i2;
        if (gVar instanceof kotlinx.coroutines.flow.internal.d) {
            kotlinx.coroutines.flow.internal.d dVar = (kotlinx.coroutines.flow.internal.d) gVar;
            BufferOverflow bufferOverflow = dVar.f88026c;
            g gVarH = dVar.h();
            if (gVarH != null) {
                int i5 = dVar.b;
                if (i5 != -3 && i5 != -2 && i5 != 0) {
                    i4 = i5;
                } else if (bufferOverflow == BufferOverflow.SUSPEND) {
                    if (i5 == 0) {
                        i4 = 0;
                    }
                } else if (i2 == 0) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                return new com.google.android.exoplayer2.util.r(i4, dVar.f88025a, bufferOverflow, gVarH);
            }
        }
        return new com.google.android.exoplayer2.util.r(i4, (CoroutineContext) EmptyCoroutineContext.f87364a, BufferOverflow.SUSPEND, gVar);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0054, B:29:0x0069, B:31:0x0071, B:20:0x0045, B:24:0x0050), top: B:50:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r2.emit(r10, r0) == r1) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0083 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(h hVar, kotlinx.coroutines.channels.e eVar, boolean z, kotlin.coroutines.d dVar) throws Throwable {
        FlowKt__ChannelsKt$emitAllImpl$1 flowKt__ChannelsKt$emitAllImpl$1;
        kotlinx.coroutines.channels.a it;
        kotlinx.coroutines.channels.a aVar;
        h hVar2;
        Object objB;
        if (dVar instanceof FlowKt__ChannelsKt$emitAllImpl$1) {
            flowKt__ChannelsKt$emitAllImpl$1 = (FlowKt__ChannelsKt$emitAllImpl$1) dVar;
            int i2 = flowKt__ChannelsKt$emitAllImpl$1.f87795f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ChannelsKt$emitAllImpl$1.f87795f = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__ChannelsKt$emitAllImpl$1 = new FlowKt__ChannelsKt$emitAllImpl$1(dVar);
            }
        } else {
            flowKt__ChannelsKt$emitAllImpl$1 = new FlowKt__ChannelsKt$emitAllImpl$1(dVar);
        }
        Object obj = flowKt__ChannelsKt$emitAllImpl$1.f87794e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = flowKt__ChannelsKt$emitAllImpl$1.f87795f;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                if (hVar instanceof u0) {
                    throw ((u0) hVar).f88077a;
                }
                it = eVar.iterator();
                flowKt__ChannelsKt$emitAllImpl$1.f87791a = hVar;
                flowKt__ChannelsKt$emitAllImpl$1.b = eVar;
                flowKt__ChannelsKt$emitAllImpl$1.f87792c = it;
                flowKt__ChannelsKt$emitAllImpl$1.f87793d = z;
                flowKt__ChannelsKt$emitAllImpl$1.f87795f = 1;
                objB = it.b(flowKt__ChannelsKt$emitAllImpl$1);
                if (objB == coroutineSingletons) {
                    hVar2 = hVar;
                    aVar = it;
                    obj = objB;
                    if (!((Boolean) obj).booleanValue()) {
                        if (z) {
                            eVar.e(null);
                        }
                        return Unit.f87273a;
                    }
                    Object objC = aVar.c();
                    flowKt__ChannelsKt$emitAllImpl$1.f87791a = hVar2;
                    flowKt__ChannelsKt$emitAllImpl$1.b = eVar;
                    flowKt__ChannelsKt$emitAllImpl$1.f87792c = aVar;
                    flowKt__ChannelsKt$emitAllImpl$1.f87793d = z;
                    flowKt__ChannelsKt$emitAllImpl$1.f87795f = 2;
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                z = flowKt__ChannelsKt$emitAllImpl$1.f87793d;
                aVar = flowKt__ChannelsKt$emitAllImpl$1.f87792c;
                eVar = flowKt__ChannelsKt$emitAllImpl$1.b;
                hVar2 = flowKt__ChannelsKt$emitAllImpl$1.f87791a;
                kotlin.l.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    if (z) {
                        eVar.e(null);
                    }
                    return Unit.f87273a;
                }
                Object objC2 = aVar.c();
                flowKt__ChannelsKt$emitAllImpl$1.f87791a = hVar2;
                flowKt__ChannelsKt$emitAllImpl$1.b = eVar;
                flowKt__ChannelsKt$emitAllImpl$1.f87792c = aVar;
                flowKt__ChannelsKt$emitAllImpl$1.f87793d = z;
                flowKt__ChannelsKt$emitAllImpl$1.f87795f = 2;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = flowKt__ChannelsKt$emitAllImpl$1.f87793d;
                aVar = flowKt__ChannelsKt$emitAllImpl$1.f87792c;
                eVar = flowKt__ChannelsKt$emitAllImpl$1.b;
                hVar2 = flowKt__ChannelsKt$emitAllImpl$1.f87791a;
                kotlin.l.b(obj);
            }
            it = aVar;
            hVar = hVar2;
            flowKt__ChannelsKt$emitAllImpl$1.f87791a = hVar;
            flowKt__ChannelsKt$emitAllImpl$1.b = eVar;
            flowKt__ChannelsKt$emitAllImpl$1.f87792c = it;
            flowKt__ChannelsKt$emitAllImpl$1.f87793d = z;
            flowKt__ChannelsKt$emitAllImpl$1.f87795f = 1;
            objB = it.b(flowKt__ChannelsKt$emitAllImpl$1);
            if (objB == coroutineSingletons) {
                hVar2 = hVar;
                aVar = it;
                obj = objB;
                if (!((Boolean) obj).booleanValue()) {
                    if (z) {
                        eVar.e(null);
                    }
                    return Unit.f87273a;
                }
                Object objC3 = aVar.c();
                flowKt__ChannelsKt$emitAllImpl$1.f87791a = hVar2;
                flowKt__ChannelsKt$emitAllImpl$1.b = eVar;
                flowKt__ChannelsKt$emitAllImpl$1.f87792c = aVar;
                flowKt__ChannelsKt$emitAllImpl$1.f87793d = z;
                flowKt__ChannelsKt$emitAllImpl$1.f87795f = 2;
            }
            return coroutineSingletons;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z) {
                    CancellationException cancellationExceptionA = th instanceof CancellationException ? th : null;
                    if (cancellationExceptionA == null) {
                        cancellationExceptionA = kotlinx.coroutines.f.a("Channel was consumed, consumer had failed", th);
                    }
                    eVar.e(cancellationExceptionA);
                }
                throw th2;
            }
        }
    }

    public static final g f(g0 g0Var, CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return ((i2 == 0 || i2 == -3) && bufferOverflow == BufferOverflow.SUSPEND) ? g0Var : new kotlinx.coroutines.flow.internal.g(i2, coroutineContext, bufferOverflow, g0Var);
    }

    public static final u1 g(kotlinx.coroutines.d0 d0Var, CoroutineContext coroutineContext, g gVar, b0 b0Var, m0 m0Var, Object obj) {
        return kotlinx.coroutines.n.v(d0Var, coroutineContext, m0Var.equals(l0.f88055a) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED, new FlowKt__ShareKt$launchSharing$1(m0Var, gVar, b0Var, obj, null));
    }
}
