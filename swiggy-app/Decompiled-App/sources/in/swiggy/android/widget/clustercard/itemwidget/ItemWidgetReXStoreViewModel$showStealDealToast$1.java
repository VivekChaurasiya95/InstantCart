package in.swiggy.android.widget.clustercard.itemwidget;

import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.itemwidget.ItemWidgetReXStoreViewModel$showStealDealToast$1", f = "ItemWidgetReXStoreViewModel.kt", l = {512}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ItemWidgetReXStoreViewModel$showStealDealToast$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69333a;
    public final /* synthetic */ r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f69334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f69335d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemWidgetReXStoreViewModel$showStealDealToast$1(r rVar, String str, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = rVar;
        this.f69334c = str;
        this.f69335d = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ItemWidgetReXStoreViewModel$showStealDealToast$1(this.b, this.f69334c, this.f69335d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ItemWidgetReXStoreViewModel$showStealDealToast$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f69333a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.imCart.listeners.k kVar = this.b.f69430g;
            OfferToastInfo offerToastInfo = new OfferToastInfo(this.f69334c, OfferToastType.RE_X_TOAST, this.f69335d, null, null, null, false, null, null, null, 0, 1912, null);
            this.f69333a = 1;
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
