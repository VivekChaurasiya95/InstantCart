package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88068a;
    public final /* synthetic */ Ref$ObjectRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f88069c;

    public /* synthetic */ r(Object obj, Ref$ObjectRef ref$ObjectRef, int i2) {
        this.f88068a = i2;
        this.f88069c = obj;
        this.b = ref$ObjectRef;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        FlowKt__ErrorsKt$catchImpl$2$emit$1 flowKt__ErrorsKt$catchImpl$2$emit$1;
        FlowKt__ReduceKt$first$$inlined$collectWhile$2$1 flowKt__ReduceKt$first$$inlined$collectWhile$2$1;
        int i2 = this.f88068a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        Object obj2 = this.f88069c;
        switch (i2) {
            case 0:
                if (dVar instanceof FlowKt__ErrorsKt$catchImpl$2$emit$1) {
                    flowKt__ErrorsKt$catchImpl$2$emit$1 = (FlowKt__ErrorsKt$catchImpl$2$emit$1) dVar;
                    int i3 = flowKt__ErrorsKt$catchImpl$2$emit$1.f87841c;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        flowKt__ErrorsKt$catchImpl$2$emit$1.f87841c = i3 - Integer.MIN_VALUE;
                    } else {
                        flowKt__ErrorsKt$catchImpl$2$emit$1 = new FlowKt__ErrorsKt$catchImpl$2$emit$1(this, dVar);
                    }
                } else {
                    flowKt__ErrorsKt$catchImpl$2$emit$1 = new FlowKt__ErrorsKt$catchImpl$2$emit$1(this, dVar);
                }
                Object obj3 = flowKt__ErrorsKt$catchImpl$2$emit$1.f87840a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = flowKt__ErrorsKt$catchImpl$2$emit$1.f87841c;
                try {
                    if (i4 == 0) {
                        kotlin.l.b(obj3);
                        flowKt__ErrorsKt$catchImpl$2$emit$1.f87841c = 1;
                        if (((h) obj2).emit(obj, flowKt__ErrorsKt$catchImpl$2$emit$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i4 != 1) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.l.b(obj3);
                    }
                    return Unit.f87273a;
                } catch (Throwable th) {
                    ref$ObjectRef.f87429a = th;
                    throw th;
                }
            default:
                if (dVar instanceof FlowKt__ReduceKt$first$$inlined$collectWhile$2$1) {
                    flowKt__ReduceKt$first$$inlined$collectWhile$2$1 = (FlowKt__ReduceKt$first$$inlined$collectWhile$2$1) dVar;
                    int i5 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.b;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        flowKt__ReduceKt$first$$inlined$collectWhile$2$1.b = i5 - Integer.MIN_VALUE;
                    } else {
                        flowKt__ReduceKt$first$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2$1(this, dVar);
                    }
                } else {
                    flowKt__ReduceKt$first$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2$1(this, dVar);
                }
                Object objInvoke = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.f87869a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i6 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.b;
                if (i6 == 0) {
                    kotlin.l.b(objInvoke);
                    flowKt__ReduceKt$first$$inlined$collectWhile$2$1.f87871d = obj;
                    flowKt__ReduceKt$first$$inlined$collectWhile$2$1.b = 1;
                    objInvoke = ((Function2) obj2).invoke(obj, flowKt__ReduceKt$first$$inlined$collectWhile$2$1);
                    if (objInvoke == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (i6 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.f87871d;
                    kotlin.l.b(objInvoke);
                }
                if (!((Boolean) objInvoke).booleanValue()) {
                    return Unit.f87273a;
                }
                ref$ObjectRef.f87429a = obj;
                throw new AbortFlowException(this);
        }
    }
}
