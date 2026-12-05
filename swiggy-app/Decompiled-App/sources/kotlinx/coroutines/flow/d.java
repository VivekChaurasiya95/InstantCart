package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87955a = 1;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f87956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f87957d;

    public d(Ref$BooleanRef ref$BooleanRef, h hVar, Function2 function2) {
        this.f87956c = ref$BooleanRef;
        this.b = hVar;
        this.f87957d = function2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        if (r6.emit(r11, r0) == r12) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007c, code lost:
    
        if (r6.emit(r11, r0) == r12) goto L32;
     */
    @Override // kotlinx.coroutines.flow.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        DistinctFlowImpl$collect$2$emit$1 distinctFlowImpl$collect$2$emit$1;
        FlowKt__LimitKt$dropWhile$1$1$emit$1 flowKt__LimitKt$dropWhile$1$1$emit$1;
        int i2 = this.f87955a;
        Object obj2 = this.f87957d;
        Object obj3 = this.f87956c;
        h hVar = this.b;
        switch (i2) {
            case 0:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj2;
                e eVar = (e) obj3;
                if (dVar instanceof DistinctFlowImpl$collect$2$emit$1) {
                    distinctFlowImpl$collect$2$emit$1 = (DistinctFlowImpl$collect$2$emit$1) dVar;
                    int i3 = distinctFlowImpl$collect$2$emit$1.f87784c;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        distinctFlowImpl$collect$2$emit$1.f87784c = i3 - Integer.MIN_VALUE;
                    } else {
                        distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, dVar);
                    }
                } else {
                    distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, dVar);
                }
                Object obj4 = distinctFlowImpl$collect$2$emit$1.f87783a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = distinctFlowImpl$collect$2$emit$1.f87784c;
                if (i4 == 0) {
                    kotlin.l.b(obj4);
                    Object obj5 = ref$ObjectRef.f87429a;
                    if (obj5 == kotlinx.coroutines.flow.internal.b.b || !((Boolean) eVar.b.invoke(obj5, obj)).booleanValue()) {
                        ref$ObjectRef.f87429a = obj;
                        distinctFlowImpl$collect$2$emit$1.f87784c = 1;
                        if (hVar.emit(obj, distinctFlowImpl$collect$2$emit$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj4);
                }
                return Unit.f87273a;
            default:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj3;
                if (dVar instanceof FlowKt__LimitKt$dropWhile$1$1$emit$1) {
                    flowKt__LimitKt$dropWhile$1$1$emit$1 = (FlowKt__LimitKt$dropWhile$1$1$emit$1) dVar;
                    int i5 = flowKt__LimitKt$dropWhile$1$1$emit$1.f87857d;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        flowKt__LimitKt$dropWhile$1$1$emit$1.f87857d = i5 - Integer.MIN_VALUE;
                    } else {
                        flowKt__LimitKt$dropWhile$1$1$emit$1 = new FlowKt__LimitKt$dropWhile$1$1$emit$1(this, dVar);
                    }
                } else {
                    flowKt__LimitKt$dropWhile$1$1$emit$1 = new FlowKt__LimitKt$dropWhile$1$1$emit$1(this, dVar);
                }
                Object objInvoke = flowKt__LimitKt$dropWhile$1$1$emit$1.b;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i6 = flowKt__LimitKt$dropWhile$1$1$emit$1.f87857d;
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 == 2) {
                            obj = flowKt__LimitKt$dropWhile$1$1$emit$1.f87855a;
                            kotlin.l.b(objInvoke);
                            if (!((Boolean) objInvoke).booleanValue()) {
                                ref$BooleanRef.f87424a = true;
                                flowKt__LimitKt$dropWhile$1$1$emit$1.f87855a = null;
                                flowKt__LimitKt$dropWhile$1$1$emit$1.f87857d = 3;
                                break;
                            }
                            return Unit.f87273a;
                        }
                        if (i6 != 3) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    kotlin.l.b(objInvoke);
                    return Unit.f87273a;
                }
                kotlin.l.b(objInvoke);
                if (ref$BooleanRef.f87424a) {
                    flowKt__LimitKt$dropWhile$1$1$emit$1.f87855a = null;
                    flowKt__LimitKt$dropWhile$1$1$emit$1.f87857d = 1;
                    break;
                } else {
                    flowKt__LimitKt$dropWhile$1$1$emit$1.f87855a = obj;
                    flowKt__LimitKt$dropWhile$1$1$emit$1.f87857d = 2;
                    objInvoke = ((Function2) obj2).invoke(obj, flowKt__LimitKt$dropWhile$1$1$emit$1);
                    if (objInvoke != coroutineSingletons2) {
                        if (!((Boolean) objInvoke).booleanValue()) {
                            ref$BooleanRef.f87424a = true;
                            flowKt__LimitKt$dropWhile$1$1$emit$1.f87855a = null;
                            flowKt__LimitKt$dropWhile$1$1$emit$1.f87857d = 3;
                            break;
                        }
                        return Unit.f87273a;
                    }
                }
                return coroutineSingletons2;
        }
    }

    public d(e eVar, Ref$ObjectRef ref$ObjectRef, h hVar) {
        this.f87956c = eVar;
        this.f87957d = ref$ObjectRef;
        this.b = hVar;
    }
}
