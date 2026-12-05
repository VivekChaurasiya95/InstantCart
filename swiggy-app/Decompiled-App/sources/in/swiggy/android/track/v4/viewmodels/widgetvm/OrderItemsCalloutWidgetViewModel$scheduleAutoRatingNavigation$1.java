package in.swiggy.android.track.v4.viewmodels.widgetvm;

import in.swiggy.android.track.v4.deeplink.model.RatingHalfCardExtraData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.widgetvm.OrderItemsCalloutWidgetViewModel$scheduleAutoRatingNavigation$1", f = "OrderItemsCalloutWidgetViewModel.kt", l = {228}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OrderItemsCalloutWidgetViewModel$scheduleAutoRatingNavigation$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67624a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f67625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.superbutton.model.a f67626d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderItemsCalloutWidgetViewModel$scheduleAutoRatingNavigation$1(k kVar, String str, in.swiggy.android.tejas.feature.superbutton.model.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f67625c = str;
        this.f67626d = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OrderItemsCalloutWidgetViewModel$scheduleAutoRatingNavigation$1(this.b, this.f67625c, this.f67626d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OrderItemsCalloutWidgetViewModel$scheduleAutoRatingNavigation$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67624a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f67624a = 1;
            if (kotlinx.coroutines.n.l(3000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        k kVar = this.b;
        kVar.f67733i.a(this.f67625c, this.f67626d.b().getCtaInfo(), new RatingHalfCardExtraData(kVar.f67730f));
        return Unit.f87273a;
    }
}
