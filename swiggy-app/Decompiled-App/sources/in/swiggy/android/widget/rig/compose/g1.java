package in.swiggy.android.widget.rig.compose;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes8.dex */
public final class g1 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.h f77604a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f77605c;

    public g1(kotlinx.coroutines.flow.h hVar, int i2, Ref$BooleanRef ref$BooleanRef) {
        this.f77604a = hVar;
        this.b = i2;
        this.f77605c = ref$BooleanRef;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        RigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1 rigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1;
        if (dVar instanceof RigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1) {
            rigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1 = (RigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1) dVar;
            int i2 = rigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1.b = i2 - Integer.MIN_VALUE;
            } else {
                rigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1 = new RigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
            }
        } else {
            rigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1 = new RigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
        }
        Object obj2 = rigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1.f77418a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = rigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1.b;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            if (((Boolean) obj).booleanValue() && this.b > 1 && !this.f77605c.f87424a) {
                rigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                if (this.f77604a.emit(obj, rigToingRendererKt$RigToingDishRail$2$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj2);
        }
        return Unit.f87273a;
    }
}
