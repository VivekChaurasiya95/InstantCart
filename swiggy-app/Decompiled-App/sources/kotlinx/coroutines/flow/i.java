package kotlinx.coroutines.flow;

import androidx.compose.foundation.text.h2;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f87966a = new com.google.android.play.core.appupdate.internal.l("NONE", 2);
    public static final com.google.android.play.core.appupdate.internal.l b = new com.google.android.play.core.appupdate.internal.l("PENDING", 2);

    public static final q0 a(Object obj) {
        if (obj == null) {
            obj = kotlinx.coroutines.flow.internal.b.b;
        }
        return new q0(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(u0 u0Var, kotlin.jvm.functions.c cVar, Throwable th, ContinuationImpl continuationImpl) {
        FlowKt__EmittersKt$invokeSafely$1 flowKt__EmittersKt$invokeSafely$1;
        if (continuationImpl instanceof FlowKt__EmittersKt$invokeSafely$1) {
            flowKt__EmittersKt$invokeSafely$1 = (FlowKt__EmittersKt$invokeSafely$1) continuationImpl;
            int i2 = flowKt__EmittersKt$invokeSafely$1.f87815c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__EmittersKt$invokeSafely$1.f87815c = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__EmittersKt$invokeSafely$1 = new FlowKt__EmittersKt$invokeSafely$1(continuationImpl);
            }
        } else {
            flowKt__EmittersKt$invokeSafely$1 = new FlowKt__EmittersKt$invokeSafely$1(continuationImpl);
        }
        Object obj = flowKt__EmittersKt$invokeSafely$1.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = flowKt__EmittersKt$invokeSafely$1.f87815c;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                flowKt__EmittersKt$invokeSafely$1.f87814a = th;
                flowKt__EmittersKt$invokeSafely$1.f87815c = 1;
                if (cVar.invoke(u0Var, th, flowKt__EmittersKt$invokeSafely$1) == obj2) {
                    return obj2;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = flowKt__EmittersKt$invokeSafely$1.f87814a;
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                kotlin.e.a(th2, th);
            }
            throw th2;
        }
    }

    public static final d0 c(b0 b0Var) {
        return new d0(b0Var, null);
    }

    public static final e0 d(c0 c0Var) {
        return new e0(c0Var, null);
    }

    public static final g e(g gVar, int i2, BufferOverflow bufferOverflow) {
        if (i2 < 0 && i2 != -2 && i2 != -1) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(i2, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "));
            return null;
        }
        if (i2 == -1 && bufferOverflow != BufferOverflow.SUSPEND) {
            com.google.gson.internal.c.t("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i2 == -1) {
            bufferOverflow = BufferOverflow.DROP_OLDEST;
            i2 = 0;
        }
        int i3 = i2;
        BufferOverflow bufferOverflow2 = bufferOverflow;
        return gVar instanceof kotlinx.coroutines.flow.internal.p ? kotlinx.coroutines.flow.internal.p.b((kotlinx.coroutines.flow.internal.p) gVar, null, i3, bufferOverflow2, 1) : new kotlinx.coroutines.flow.internal.g(gVar, null, i3, bufferOverflow2, 2);
    }

    public static final a f(Function2 function2) {
        return new a(function2, EmptyCoroutineContext.f87364a, -2, BufferOverflow.SUSPEND);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Serializable g(g gVar, h hVar, ContinuationImpl continuationImpl) throws Throwable {
        FlowKt__ErrorsKt$catchImpl$1 flowKt__ErrorsKt$catchImpl$1;
        Ref$ObjectRef ref$ObjectRef;
        g1 g1Var;
        CancellationException cancellationExceptionQ;
        if (continuationImpl instanceof FlowKt__ErrorsKt$catchImpl$1) {
            flowKt__ErrorsKt$catchImpl$1 = (FlowKt__ErrorsKt$catchImpl$1) continuationImpl;
            int i2 = flowKt__ErrorsKt$catchImpl$1.f87839c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ErrorsKt$catchImpl$1.f87839c = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__ErrorsKt$catchImpl$1 = new FlowKt__ErrorsKt$catchImpl$1(continuationImpl);
            }
        } else {
            flowKt__ErrorsKt$catchImpl$1 = new FlowKt__ErrorsKt$catchImpl$1(continuationImpl);
        }
        Object obj = flowKt__ErrorsKt$catchImpl$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = flowKt__ErrorsKt$catchImpl$1.f87839c;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = defpackage.w.z(obj);
            try {
                h rVar = new r(hVar, ref$ObjectRefZ, 0);
                flowKt__ErrorsKt$catchImpl$1.f87838a = ref$ObjectRefZ;
                flowKt__ErrorsKt$catchImpl$1.f87839c = 1;
                if (gVar.collect(rVar, flowKt__ErrorsKt$catchImpl$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                ref$ObjectRef = ref$ObjectRefZ;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = flowKt__ErrorsKt$catchImpl$1.f87838a;
            try {
                kotlin.l.b(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) ref$ObjectRef.f87429a;
        if ((th3 != null && th3.equals(th)) || ((g1Var = (g1) flowKt__ErrorsKt$catchImpl$1.getContext().get(kotlinx.coroutines.a0.b)) != null && g1Var.isCancelled() && (cancellationExceptionQ = g1Var.q()) != null && cancellationExceptionQ.equals(th))) {
            throw th;
        }
        if (th3 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            kotlin.e.a(th3, th);
            throw th3;
        }
        kotlin.e.a(th, th3);
        throw th;
    }

    public static final Object h(g gVar, Function2 function2, kotlin.coroutines.d dVar) {
        Object objCollect = e(p(function2, gVar), 0, BufferOverflow.SUSPEND).collect(kotlinx.coroutines.flow.internal.r.f88037a, dVar);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objCollect != coroutineSingletons) {
            objCollect = Unit.f87273a;
        }
        return objCollect == coroutineSingletons ? objCollect : Unit.f87273a;
    }

    public static final g i(g gVar) {
        if (gVar instanceof p0) {
            return gVar;
        }
        h2 h2Var = k.f88052a;
        if (gVar instanceof e) {
            e eVar = (e) gVar;
            if (eVar.b == h2Var) {
                return eVar;
            }
        }
        return new e(h2Var, gVar);
    }

    public static final Object j(h hVar, g gVar, kotlin.coroutines.d dVar) throws Throwable {
        if (hVar instanceof u0) {
            throw ((u0) hVar).f88077a;
        }
        Object objCollect = gVar.collect(hVar, dVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object k(g gVar, kotlin.coroutines.d dVar) {
        FlowKt__ReduceKt$first$1 flowKt__ReduceKt$first$1;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e2;
        v vVar;
        com.google.android.play.core.appupdate.internal.l lVar = kotlinx.coroutines.flow.internal.b.b;
        if (dVar instanceof FlowKt__ReduceKt$first$1) {
            flowKt__ReduceKt$first$1 = (FlowKt__ReduceKt$first$1) dVar;
            int i2 = flowKt__ReduceKt$first$1.f87874d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$1.f87874d = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(dVar);
            }
        } else {
            flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(dVar);
        }
        Object obj = flowKt__ReduceKt$first$1.f87873c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = flowKt__ReduceKt$first$1.f87874d;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = defpackage.w.z(obj);
            ref$ObjectRefZ.f87429a = lVar;
            v vVar2 = new v(ref$ObjectRefZ);
            try {
                flowKt__ReduceKt$first$1.f87872a = ref$ObjectRefZ;
                flowKt__ReduceKt$first$1.b = vVar2;
                flowKt__ReduceKt$first$1.f87874d = 1;
                if (gVar.collect(vVar2, flowKt__ReduceKt$first$1) == obj2) {
                    return obj2;
                }
                ref$ObjectRef = ref$ObjectRefZ;
            } catch (AbortFlowException e3) {
                ref$ObjectRef = ref$ObjectRefZ;
                e2 = e3;
                vVar = vVar2;
                if (e2.f87968a == vVar) {
                    throw e2;
                }
                kotlinx.coroutines.n.n(flowKt__ReduceKt$first$1.getContext());
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vVar = flowKt__ReduceKt$first$1.b;
            ref$ObjectRef = flowKt__ReduceKt$first$1.f87872a;
            try {
                kotlin.l.b(obj);
            } catch (AbortFlowException e4) {
                e2 = e4;
                if (e2.f87968a == vVar) {
                    throw e2;
                }
                kotlinx.coroutines.n.n(flowKt__ReduceKt$first$1.getContext());
            }
        }
        Object obj3 = ref$ObjectRef.f87429a;
        if (obj3 != lVar) {
            return obj3;
        }
        com.google.gson.internal.c.u("Expected at least one element");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object l(g gVar, Function2 function2, kotlin.coroutines.d dVar) {
        FlowKt__ReduceKt$first$3 flowKt__ReduceKt$first$3;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e2;
        r rVar;
        com.google.android.play.core.appupdate.internal.l lVar = kotlinx.coroutines.flow.internal.b.b;
        if (dVar instanceof FlowKt__ReduceKt$first$3) {
            flowKt__ReduceKt$first$3 = (FlowKt__ReduceKt$first$3) dVar;
            int i2 = flowKt__ReduceKt$first$3.f87877d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$3.f87877d = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(dVar);
            }
        } else {
            flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(dVar);
        }
        Object obj = flowKt__ReduceKt$first$3.f87876c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = flowKt__ReduceKt$first$3.f87877d;
        int i4 = 1;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = defpackage.w.z(obj);
            ref$ObjectRefZ.f87429a = lVar;
            r rVar2 = new r(function2, ref$ObjectRefZ, i4);
            try {
                flowKt__ReduceKt$first$3.f87875a = ref$ObjectRefZ;
                flowKt__ReduceKt$first$3.b = rVar2;
                flowKt__ReduceKt$first$3.f87877d = 1;
                if (gVar.collect(rVar2, flowKt__ReduceKt$first$3) == obj2) {
                    return obj2;
                }
                ref$ObjectRef = ref$ObjectRefZ;
            } catch (AbortFlowException e3) {
                ref$ObjectRef = ref$ObjectRefZ;
                e2 = e3;
                rVar = rVar2;
                if (e2.f87968a == rVar) {
                    throw e2;
                }
                kotlinx.coroutines.n.n(flowKt__ReduceKt$first$3.getContext());
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rVar = flowKt__ReduceKt$first$3.b;
            ref$ObjectRef = flowKt__ReduceKt$first$3.f87875a;
            try {
                kotlin.l.b(obj);
            } catch (AbortFlowException e4) {
                e2 = e4;
                if (e2.f87968a == rVar) {
                    throw e2;
                }
                kotlinx.coroutines.n.n(flowKt__ReduceKt$first$3.getContext());
            }
        }
        Object obj3 = ref$ObjectRef.f87429a;
        if (obj3 != lVar) {
            return obj3;
        }
        com.google.gson.internal.c.u("Expected at least one element matching the predicate");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object m(g gVar, ContinuationImpl continuationImpl) {
        FlowKt__ReduceKt$firstOrNull$1 flowKt__ReduceKt$firstOrNull$1;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e2;
        w wVar;
        if (continuationImpl instanceof FlowKt__ReduceKt$firstOrNull$1) {
            flowKt__ReduceKt$firstOrNull$1 = (FlowKt__ReduceKt$firstOrNull$1) continuationImpl;
            int i2 = flowKt__ReduceKt$firstOrNull$1.f87880d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$firstOrNull$1.f87880d = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$firstOrNull$1 = new FlowKt__ReduceKt$firstOrNull$1(continuationImpl);
            }
        } else {
            flowKt__ReduceKt$firstOrNull$1 = new FlowKt__ReduceKt$firstOrNull$1(continuationImpl);
        }
        Object obj = flowKt__ReduceKt$firstOrNull$1.f87879c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = flowKt__ReduceKt$firstOrNull$1.f87880d;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = defpackage.w.z(obj);
            w wVar2 = new w(ref$ObjectRefZ, 0);
            try {
                flowKt__ReduceKt$firstOrNull$1.f87878a = ref$ObjectRefZ;
                flowKt__ReduceKt$firstOrNull$1.b = wVar2;
                flowKt__ReduceKt$firstOrNull$1.f87880d = 1;
                if (gVar.collect(wVar2, flowKt__ReduceKt$firstOrNull$1) == obj2) {
                    return obj2;
                }
                ref$ObjectRef = ref$ObjectRefZ;
            } catch (AbortFlowException e3) {
                ref$ObjectRef = ref$ObjectRefZ;
                e2 = e3;
                wVar = wVar2;
                if (e2.f87968a == wVar) {
                    throw e2;
                }
                kotlinx.coroutines.n.n(flowKt__ReduceKt$firstOrNull$1.getContext());
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wVar = flowKt__ReduceKt$firstOrNull$1.b;
            ref$ObjectRef = flowKt__ReduceKt$firstOrNull$1.f87878a;
            try {
                kotlin.l.b(obj);
            } catch (AbortFlowException e4) {
                e2 = e4;
                if (e2.f87968a == wVar) {
                    throw e2;
                }
                kotlinx.coroutines.n.n(flowKt__ReduceKt$firstOrNull$1.getContext());
            }
        }
        return ref$ObjectRef.f87429a;
    }

    public static final g n(g gVar, CoroutineContext coroutineContext) {
        if (coroutineContext.get(kotlinx.coroutines.a0.b) != null) {
            kotlinx.io.a.x(coroutineContext, "Flow context cannot contain job in it. Had ");
            return null;
        }
        if (coroutineContext.equals(EmptyCoroutineContext.f87364a)) {
            return gVar;
        }
        return gVar instanceof kotlinx.coroutines.flow.internal.p ? kotlinx.coroutines.flow.internal.p.b((kotlinx.coroutines.flow.internal.p) gVar, coroutineContext, 0, null, 6) : new kotlinx.coroutines.flow.internal.g(gVar, coroutineContext, 0, null, 12);
    }

    public static final u1 o(g gVar, kotlinx.coroutines.d0 d0Var) {
        return kotlinx.coroutines.n.w(d0Var, null, null, new FlowKt__CollectKt$launchIn$1(gVar, null), 3);
    }

    public static final kotlinx.coroutines.flow.internal.i p(Function2 function2, g gVar) {
        int i2 = u.f88076a;
        return v(gVar, new FlowKt__MergeKt$mapLatest$1(function2, null));
    }

    public static final kotlinx.coroutines.flow.internal.j q(g... gVarArr) {
        int i2 = u.f88076a;
        return new kotlinx.coroutines.flow.internal.j(gVarArr.length == 0 ? EmptyList.f87280a : new kotlin.collections.v(gVarArr, 0));
    }

    public static final b r(kotlinx.coroutines.channels.e eVar) {
        return new b(eVar, false);
    }

    public static n s(g gVar, long j2) {
        FlowKt__ErrorsKt$retry$1 flowKt__ErrorsKt$retry$1 = new FlowKt__ErrorsKt$retry$1();
        if (j2 > 0) {
            return new n(gVar, new FlowKt__ErrorsKt$retry$3(j2, flowKt__ErrorsKt$retry$1, null), 2);
        }
        kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "Expected positive amount of retries, but had "));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object t(g gVar, kotlin.coroutines.d dVar) {
        FlowKt__ReduceKt$single$1 flowKt__ReduceKt$single$1;
        Ref$ObjectRef ref$ObjectRef;
        com.google.android.play.core.appupdate.internal.l lVar = kotlinx.coroutines.flow.internal.b.b;
        if (dVar instanceof FlowKt__ReduceKt$single$1) {
            flowKt__ReduceKt$single$1 = (FlowKt__ReduceKt$single$1) dVar;
            int i2 = flowKt__ReduceKt$single$1.f87882c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$single$1.f87882c = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$single$1 = new FlowKt__ReduceKt$single$1(dVar);
            }
        } else {
            flowKt__ReduceKt$single$1 = new FlowKt__ReduceKt$single$1(dVar);
        }
        Object obj = flowKt__ReduceKt$single$1.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = flowKt__ReduceKt$single$1.f87882c;
        int i4 = 1;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = defpackage.w.z(obj);
            ref$ObjectRefZ.f87429a = lVar;
            h wVar = new w(ref$ObjectRefZ, i4);
            flowKt__ReduceKt$single$1.f87881a = ref$ObjectRefZ;
            flowKt__ReduceKt$single$1.f87882c = 1;
            if (gVar.collect(wVar, flowKt__ReduceKt$single$1) == obj2) {
                return obj2;
            }
            ref$ObjectRef = ref$ObjectRefZ;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = flowKt__ReduceKt$single$1.f87881a;
            kotlin.l.b(obj);
        }
        Object obj3 = ref$ObjectRef.f87429a;
        if (obj3 != lVar) {
            return obj3;
        }
        com.google.gson.internal.c.u("Flow is empty");
        return null;
    }

    public static final e0 u(g gVar, kotlinx.coroutines.d0 d0Var, m0 m0Var, Object obj) {
        com.google.android.exoplayer2.util.r rVarD = k.d(gVar, 1);
        q0 q0VarA = a(obj);
        return new e0(q0VarA, k.g(d0Var, (CoroutineContext) rVarD.f19748d, (g) rVarD.b, q0VarA, m0Var, obj));
    }

    public static final kotlinx.coroutines.flow.internal.i v(g gVar, kotlin.jvm.functions.c cVar) {
        int i2 = u.f88076a;
        return new kotlinx.coroutines.flow.internal.i(cVar, gVar, EmptyCoroutineContext.f87364a, -2, BufferOverflow.SUSPEND);
    }
}
