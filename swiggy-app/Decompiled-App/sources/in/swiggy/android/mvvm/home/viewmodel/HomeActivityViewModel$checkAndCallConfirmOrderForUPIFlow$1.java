package in.swiggy.android.mvvm.home.viewmodel;

import in.swiggy.android.swiggylynx.plugins.payment.paymentcoreplugin.paymentpending.PaymentPendingRequestPayload;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$checkAndCallConfirmOrderForUPIFlow$1", f = "HomeActivityViewModel.kt", l = {4024}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$checkAndCallConfirmOrderForUPIFlow$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57700a;
    public final /* synthetic */ w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f57701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f57702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PaymentPendingRequestPayload f57703e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$checkAndCallConfirmOrderForUPIFlow$1(w wVar, String str, HashMap map, PaymentPendingRequestPayload paymentPendingRequestPayload, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = wVar;
        this.f57701c = str;
        this.f57702d = map;
        this.f57703e = paymentPendingRequestPayload;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$checkAndCallConfirmOrderForUPIFlow$1(this.b, this.f57701c, this.f57702d, this.f57703e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$checkAndCallConfirmOrderForUPIFlow$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57700a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f57700a = 1;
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
        this.b.R4().a(new in.swiggy.android.mvvm.home.j(this.f57701c, this.f57702d, this.f57703e));
        return Unit.f87273a;
    }
}
