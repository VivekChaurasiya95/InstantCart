package androidx.compose.material;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f5698a;
    public final /* synthetic */ kotlinx.coroutines.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f5699c;

    public k(Ref$ObjectRef ref$ObjectRef, kotlinx.coroutines.d0 d0Var, Function2 function2) {
        this.f5698a = ref$ObjectRef;
        this.b = d0Var;
        this.f5699c = function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        AnchoredDraggableKt$restartable$2$1$emit$1 anchoredDraggableKt$restartable$2$1$emit$1;
        if (dVar instanceof AnchoredDraggableKt$restartable$2$1$emit$1) {
            anchoredDraggableKt$restartable$2$1$emit$1 = (AnchoredDraggableKt$restartable$2$1$emit$1) dVar;
            int i2 = anchoredDraggableKt$restartable$2$1$emit$1.f5355d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableKt$restartable$2$1$emit$1.f5355d = i2 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableKt$restartable$2$1$emit$1 = new AnchoredDraggableKt$restartable$2$1$emit$1(this, dVar);
            }
        } else {
            anchoredDraggableKt$restartable$2$1$emit$1 = new AnchoredDraggableKt$restartable$2$1$emit$1(this, dVar);
        }
        Object obj2 = anchoredDraggableKt$restartable$2$1$emit$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = anchoredDraggableKt$restartable$2$1$emit$1.f5355d;
        Ref$ObjectRef ref$ObjectRef = this.f5698a;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            kotlinx.coroutines.g1 g1Var = (kotlinx.coroutines.g1) ref$ObjectRef.f87429a;
            if (g1Var != null) {
                g1Var.e(new AnchoredDragFinishedSignal());
                anchoredDraggableKt$restartable$2$1$emit$1.f5353a = obj;
                anchoredDraggableKt$restartable$2$1$emit$1.f5355d = 1;
                if (g1Var.M(anchoredDraggableKt$restartable$2$1$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = anchoredDraggableKt$restartable$2$1$emit$1.f5353a;
            kotlin.l.b(obj2);
        }
        CoroutineStart coroutineStart = CoroutineStart.UNDISPATCHED;
        Function2 function2 = this.f5699c;
        kotlinx.coroutines.d0 d0Var = this.b;
        ref$ObjectRef.f87429a = kotlinx.coroutines.n.w(d0Var, null, coroutineStart, new AnchoredDraggableKt$restartable$2$1$2(function2, obj, d0Var, null), 1);
        return Unit.f87273a;
    }
}
