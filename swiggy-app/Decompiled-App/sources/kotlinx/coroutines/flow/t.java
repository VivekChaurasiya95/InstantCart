package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88073a = 0;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f88074c;

    public t(h hVar, Function2 function2) {
        this.b = hVar;
        this.f88074c = function2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
    
        if (r3.emit(r12, r0) == r13) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00be, code lost:
    
        if (r3.emit(r12, r0) == r5) goto L45;
     */
    @Override // kotlinx.coroutines.flow.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        FlowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1 flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1;
        int i2 = this.f88073a;
        Function2 function2 = this.f88074c;
        int i3 = 0;
        h hVar = this.b;
        switch (i2) {
            case 0:
                if (dVar instanceof FlowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1) {
                    flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1 = (FlowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1) dVar;
                    int i4 = flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1.b;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1.b = i4 - Integer.MIN_VALUE;
                    } else {
                        flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1 = new FlowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1(this, dVar);
                    }
                } else {
                    flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1 = new FlowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1(this, dVar);
                }
                Object objInvoke = flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1.f87861a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i5 = flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1.b;
                if (i5 == 0) {
                    kotlin.l.b(objInvoke);
                    flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1.f87863d = obj;
                    flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1.f87864e = 0;
                    flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1.b = 1;
                    objInvoke = function2.invoke(obj, flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1);
                    if (objInvoke != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i5 == 1) {
                    i3 = flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1.f87864e;
                    obj = flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1.f87863d;
                    kotlin.l.b(objInvoke);
                } else {
                    if (i5 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(objInvoke);
                }
                return Unit.f87273a;
                if (!((Boolean) objInvoke).booleanValue()) {
                    throw new AbortFlowException(this);
                }
                flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1.f87863d = null;
                flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1.f87864e = i3;
                flowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1$1.b = 2;
                break;
                break;
            default:
                if (dVar instanceof FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1) {
                    flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 = (FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1) dVar;
                    int i6 = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.b;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.b = i6 - Integer.MIN_VALUE;
                    } else {
                        flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 = new FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1(this, dVar);
                    }
                } else {
                    flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 = new FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1(this, dVar);
                }
                Object obj2 = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.f87894a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i7 = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.b;
                if (i7 == 0) {
                    kotlin.l.b(obj2);
                    flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.f87896d = obj;
                    flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.f87897e = hVar;
                    flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.f87898f = 0;
                    flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.b = 1;
                    if (function2.invoke(obj, flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1) != coroutineSingletons2) {
                    }
                    return coroutineSingletons2;
                }
                if (i7 == 1) {
                    i3 = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.f87898f;
                    hVar = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.f87897e;
                    obj = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.f87896d;
                    kotlin.l.b(obj2);
                } else {
                    if (i7 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj2);
                }
                return Unit.f87273a;
                flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.f87896d = null;
                flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.f87897e = null;
                flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.f87898f = i3;
                flowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1.b = 2;
                break;
        }
    }

    public t(Function2 function2, h hVar) {
        this.f88074c = function2;
        this.b = hVar;
    }
}
