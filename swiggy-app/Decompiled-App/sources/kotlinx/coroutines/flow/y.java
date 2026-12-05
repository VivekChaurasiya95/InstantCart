package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f88081a;
    public final /* synthetic */ kotlin.jvm.functions.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f88082c;

    public y(Ref$ObjectRef ref$ObjectRef, kotlin.jvm.functions.c cVar, h hVar) {
        this.f88081a = ref$ObjectRef;
        this.b = cVar;
        this.f88082c = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r7.f88082c.emit(r8, r0) == r1) goto L22;
     */
    @Override // kotlinx.coroutines.flow.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        FlowKt__TransformKt$runningFold$1$1$emit$1 flowKt__TransformKt$runningFold$1$1$emit$1;
        Ref$ObjectRef ref$ObjectRef;
        if (dVar instanceof FlowKt__TransformKt$runningFold$1$1$emit$1) {
            flowKt__TransformKt$runningFold$1$1$emit$1 = (FlowKt__TransformKt$runningFold$1$1$emit$1) dVar;
            int i2 = flowKt__TransformKt$runningFold$1$1$emit$1.f87906d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__TransformKt$runningFold$1$1$emit$1.f87906d = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__TransformKt$runningFold$1$1$emit$1 = new FlowKt__TransformKt$runningFold$1$1$emit$1(this, dVar);
            }
        } else {
            flowKt__TransformKt$runningFold$1$1$emit$1 = new FlowKt__TransformKt$runningFold$1$1$emit$1(this, dVar);
        }
        Object objInvoke = flowKt__TransformKt$runningFold$1$1$emit$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = flowKt__TransformKt$runningFold$1$1$emit$1.f87906d;
        Ref$ObjectRef ref$ObjectRef2 = this.f88081a;
        if (i3 != 0) {
            if (i3 == 1) {
                ref$ObjectRef = flowKt__TransformKt$runningFold$1$1$emit$1.f87904a;
                kotlin.l.b(objInvoke);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objInvoke);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(objInvoke);
        Object obj2 = ref$ObjectRef2.f87429a;
        flowKt__TransformKt$runningFold$1$1$emit$1.f87904a = ref$ObjectRef2;
        flowKt__TransformKt$runningFold$1$1$emit$1.f87906d = 1;
        objInvoke = this.b.invoke(obj2, obj, flowKt__TransformKt$runningFold$1$1$emit$1);
        if (objInvoke != coroutineSingletons) {
            ref$ObjectRef = ref$ObjectRef2;
        }
        return coroutineSingletons;
        ref$ObjectRef.f87429a = objInvoke;
        Object obj3 = ref$ObjectRef2.f87429a;
        flowKt__TransformKt$runningFold$1$1$emit$1.f87904a = null;
        flowKt__TransformKt$runningFold$1$1$emit$1.f87906d = 2;
    }
}
