package in.swiggy.android.track.v4.viewmodels.widgetvm;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.widgetvm.FyiScrollableViewModel$handleAutoScroll$$inlined$delayOnUiThread$1", f = "FyiScrollableViewModel.kt", l = {138}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class FyiScrollableViewModel$handleAutoScroll$$inlined$delayOnUiThread$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67622a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f67623c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FyiScrollableViewModel$handleAutoScroll$$inlined$delayOnUiThread$1(kotlin.coroutines.d dVar, e eVar) {
        super(2, dVar);
        this.f67623c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FyiScrollableViewModel$handleAutoScroll$$inlined$delayOnUiThread$1 fyiScrollableViewModel$handleAutoScroll$$inlined$delayOnUiThread$1 = new FyiScrollableViewModel$handleAutoScroll$$inlined$delayOnUiThread$1(dVar, this.f67623c);
        fyiScrollableViewModel$handleAutoScroll$$inlined$delayOnUiThread$1.b = obj;
        return fyiScrollableViewModel$handleAutoScroll$$inlined$delayOnUiThread$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FyiScrollableViewModel$handleAutoScroll$$inlined$delayOnUiThread$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67622a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = d0Var;
            this.f67622a = 1;
            if (kotlinx.coroutines.n.l(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        this.f67623c.f67687k.setValue(Boolean.TRUE);
        return Unit.f87273a;
    }
}
