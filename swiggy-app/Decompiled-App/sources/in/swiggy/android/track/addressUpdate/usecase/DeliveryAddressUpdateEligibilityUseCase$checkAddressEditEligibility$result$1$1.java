package in.swiggy.android.track.addressUpdate.usecase;

import com.swiggy.pos.service.grpc.v1.AddressEditStateResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.addressUpdate.usecase.DeliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$result$1$1", f = "DeliveryAddressUpdateEligibilityUseCase.kt", l = {29}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lretrofit2/Response;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditStateResponse;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lretrofit2/Response;"}, k = 3, mv = {2, 2, 0})
final class DeliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$result$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Response<AddressEditStateResponse>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66241a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f66242c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$result$1$1(a aVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f66242c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DeliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$result$1$1(this.b, this.f66242c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeliveryAddressUpdateEligibilityUseCase$checkAddressEditEligibility$result$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f66241a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        in.swiggy.android.track.addressUpdate.api.a aVar = this.b.f66247a;
        this.f66241a = 1;
        Object objA = aVar.a(this.f66242c, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
