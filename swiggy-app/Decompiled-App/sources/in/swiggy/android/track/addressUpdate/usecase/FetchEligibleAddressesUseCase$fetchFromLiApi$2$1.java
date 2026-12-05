package in.swiggy.android.track.addressUpdate.usecase;

import in.swiggy.android.track.addressUpdate.models.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.addressUpdate.usecase.FetchEligibleAddressesUseCase$fetchFromLiApi$2$1", f = "FetchEligibleAddressesUseCase.kt", l = {53}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lretrofit2/Response;", "Lin/swiggy/android/track/addressUpdate/models/g;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lretrofit2/Response;"}, k = 3, mv = {2, 2, 0})
final class FetchEligibleAddressesUseCase$fetchFromLiApi$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Response<g>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66245a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.addressUpdate.models.f f66246c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchEligibleAddressesUseCase$fetchFromLiApi$2$1(f fVar, in.swiggy.android.track.addressUpdate.models.f fVar2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f66246c = fVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FetchEligibleAddressesUseCase$fetchFromLiApi$2$1(this.b, this.f66246c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FetchEligibleAddressesUseCase$fetchFromLiApi$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f66245a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        in.swiggy.android.track.addressUpdate.api.c cVar = this.b.f66250a;
        this.f66245a = 1;
        Object objA = cVar.a(this.f66246c, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
