package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.open.item.v4.compose.factory.BaseGridOpenItemV4ComposeViewModel$switchHalfCardDismissalEvents$1", f = "GridOpenItemV4ComposeViewModel.kt", l = {497}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/channels/n;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/n;)V"}, k = 3, mv = {2, 2, 0})
final class BaseGridOpenItemV4ComposeViewModel$switchHalfCardDismissalEvents$1 extends SuspendLambda implements Function2<kotlinx.coroutines.channels.n, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f72489a;
    public /* synthetic */ Object b;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        BaseGridOpenItemV4ComposeViewModel$switchHalfCardDismissalEvents$1 baseGridOpenItemV4ComposeViewModel$switchHalfCardDismissalEvents$1 = new BaseGridOpenItemV4ComposeViewModel$switchHalfCardDismissalEvents$1(2, dVar);
        baseGridOpenItemV4ComposeViewModel$switchHalfCardDismissalEvents$1.b = obj;
        return baseGridOpenItemV4ComposeViewModel$switchHalfCardDismissalEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseGridOpenItemV4ComposeViewModel$switchHalfCardDismissalEvents$1) create((kotlinx.coroutines.channels.n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.channels.n nVar = (kotlinx.coroutines.channels.n) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f72489a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            h hVar = new h(nVar, 0);
            in.swiggy.android.imCart.customisation.b.f52160c.add(hVar);
            h hVar2 = new h(hVar, 1);
            this.b = null;
            this.f72489a = 1;
            if (kotlinx.coroutines.channels.l.b(nVar, hVar2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
