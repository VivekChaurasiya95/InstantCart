package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.instamart.item.grid.viewModel.StealDealItemV3ViewModel$showStealDealToast$1", f = "StealDealItemV3ViewModel.kt", l = {640}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class StealDealItemV3ViewModel$showStealDealToast$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74146a;
    public final /* synthetic */ h2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f74147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f74148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsData f74149e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StealDealItemV3ViewModel$showStealDealToast$1(h2 h2Var, String str, String str2, AnalyticsData analyticsData, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = h2Var;
        this.f74147c = str;
        this.f74148d = str2;
        this.f74149e = analyticsData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new StealDealItemV3ViewModel$showStealDealToast$1(this.b, this.f74147c, this.f74148d, this.f74149e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StealDealItemV3ViewModel$showStealDealToast$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f74146a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.imCart.listeners.k kVar = this.b.f74179e;
            OfferToastInfo offerToastInfo = new OfferToastInfo(this.f74147c, OfferToastType.RE_X_TOAST, this.f74148d, null, null, null, false, this.f74149e, null, null, 0, 1912, null);
            this.f74146a = 1;
            if (kVar.d(offerToastInfo, this) == coroutineSingletons) {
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
