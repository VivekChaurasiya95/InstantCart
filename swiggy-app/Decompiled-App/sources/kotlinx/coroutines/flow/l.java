package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88054a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i2) {
        this.f88054a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1 flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1;
        FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1 flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1;
        int i2 = this.f88054a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                if (dVar instanceof FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1) {
                    flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1 = (FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1) dVar;
                    int i3 = flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.f87813c;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.f87813c = i3 - Integer.MIN_VALUE;
                    } else {
                        flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1 = new FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1(this, dVar);
                    }
                } else {
                    flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1 = new FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1(this, dVar);
                }
                Object obj3 = flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.f87812a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.f87813c;
                if (i4 == 0) {
                    kotlin.l.b(obj3);
                    kotlinx.coroutines.channels.n nVar = (kotlinx.coroutines.channels.n) obj2;
                    if (obj == null) {
                        obj = kotlinx.coroutines.flow.internal.b.b;
                    }
                    flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1.f87813c = 1;
                    if (((kotlinx.coroutines.channels.m) nVar).f87766d.n(obj, flowKt__DelayKt$debounceInternal$1$values$1$1$emit$1) == coroutineSingletons) {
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
            default:
                if (dVar instanceof FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1) {
                    flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1 = (FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1) dVar;
                    int i5 = flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1.b;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1.b = i5 - Integer.MIN_VALUE;
                    } else {
                        flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1 = new FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1(this, dVar);
                    }
                } else {
                    flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1 = new FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1(this, dVar);
                }
                Object obj4 = flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1.f87892a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i6 = flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1.b;
                if (i6 == 0) {
                    kotlin.l.b(obj4);
                    h hVar = (h) obj2;
                    if (obj != null) {
                        flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1.b = 1;
                        if (hVar.emit(obj, flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1) == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                    }
                } else {
                    if (i6 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj4);
                }
                return Unit.f87273a;
        }
    }
}
