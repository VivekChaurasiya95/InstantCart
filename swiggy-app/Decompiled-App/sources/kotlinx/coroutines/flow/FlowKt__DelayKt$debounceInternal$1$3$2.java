package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", l = {236}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/channels/h;", "", "value", "", "<anonymous>", "(Lkotlinx/coroutines/channels/h;)V"}, k = 3, mv = {2, 2, 0})
final class FlowKt__DelayKt$debounceInternal$1$3$2 extends SuspendLambda implements Function2<kotlinx.coroutines.channels.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$ObjectRef f87806a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f87807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f87808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f87809e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$debounceInternal$1$3$2(kotlin.coroutines.d dVar, Ref$ObjectRef ref$ObjectRef, h hVar) {
        super(2, dVar);
        this.f87808d = ref$ObjectRef;
        this.f87809e = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FlowKt__DelayKt$debounceInternal$1$3$2 flowKt__DelayKt$debounceInternal$1$3$2 = new FlowKt__DelayKt$debounceInternal$1$3$2(dVar, this.f87808d, this.f87809e);
        flowKt__DelayKt$debounceInternal$1$3$2.f87807c = ((kotlinx.coroutines.channels.h) obj).f87762a;
        return flowKt__DelayKt$debounceInternal$1$3$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = ((kotlinx.coroutines.channels.h) obj).f87762a;
        FlowKt__DelayKt$debounceInternal$1$3$2 flowKt__DelayKt$debounceInternal$1$3$2 = new FlowKt__DelayKt$debounceInternal$1$3$2((kotlin.coroutines.d) obj2, this.f87808d, this.f87809e);
        flowKt__DelayKt$debounceInternal$1$3$2.f87807c = obj3;
        return flowKt__DelayKt$debounceInternal$1$3$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Object obj2 = this.f87807c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            boolean z = obj2 instanceof kotlinx.coroutines.channels.g;
            ref$ObjectRef = this.f87808d;
            if (!z) {
                ref$ObjectRef.f87429a = obj2;
            }
            if (z) {
                Throwable thA = kotlinx.coroutines.channels.h.a(obj2);
                if (thA != null) {
                    throw thA;
                }
                Object obj3 = ref$ObjectRef.f87429a;
                if (obj3 != null) {
                    if (obj3 == kotlinx.coroutines.flow.internal.b.b) {
                        obj3 = null;
                    }
                    this.f87807c = null;
                    this.f87806a = ref$ObjectRef;
                    this.b = 1;
                    if (this.f87809e.emit(obj3, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    ref$ObjectRef2 = ref$ObjectRef;
                }
                ref$ObjectRef.f87429a = kotlinx.coroutines.flow.internal.b.f88024d;
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ref$ObjectRef2 = this.f87806a;
        kotlin.l.b(obj);
        ref$ObjectRef = ref$ObjectRef2;
        ref$ObjectRef.f87429a = kotlinx.coroutines.flow.internal.b.f88024d;
        return Unit.f87273a;
    }
}
