package in.swiggy.android.imOverlay.viewmodels;

import in.swiggy.android.imCart.y;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.viewmodels.MiniMxnFragmentViewModel$onResume$1", f = "MiniMxnFragmentViewModel.kt", l = {294}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MiniMxnFragmentViewModel$onResume$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52697a;
    public final /* synthetic */ MiniMxnFragmentViewModel b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniMxnFragmentViewModel$onResume$1(MiniMxnFragmentViewModel miniMxnFragmentViewModel, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = miniMxnFragmentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MiniMxnFragmentViewModel$onResume$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MiniMxnFragmentViewModel$onResume$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52697a;
        if (i2 == 0) {
            l.b(obj);
            y yVar = (y) this.b.R3().get();
            OfferToastInfo offerToastInfo = new OfferToastInfo("", null, null, null, null, null, false, null, null, null, 0, 2046, null);
            this.f52697a = 1;
            if (yVar.d(offerToastInfo, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
