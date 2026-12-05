package in.swiggy.android.discovery.utils.cache;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.FoodDiscoveryCacheManager$cacheFoodResponse$1$3", f = "FoodDiscoveryCacheManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FoodDiscoveryCacheManager$cacheFoodResponse$1$3 extends SuspendLambda implements Function2<Response<com.swiggy.gandalf.widgets.v2.Response>, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f43076a;
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.configs.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f43077c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryCacheManager$cacheFoodResponse$1$3(in.swiggy.android.tejas.feature.home.model.configs.b bVar, d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = bVar;
        this.f43077c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FoodDiscoveryCacheManager$cacheFoodResponse$1$3 foodDiscoveryCacheManager$cacheFoodResponse$1$3 = new FoodDiscoveryCacheManager$cacheFoodResponse$1$3(this.b, this.f43077c, dVar);
        foodDiscoveryCacheManager$cacheFoodResponse$1$3.f43076a = obj;
        return foodDiscoveryCacheManager$cacheFoodResponse$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryCacheManager$cacheFoodResponse$1$3) create((Response) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Response response = (Response) this.f43076a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (response.isSuccessful()) {
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.i(response, this.b);
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.f(false);
        } else {
            this.f43077c.S3().b(false);
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.f(false);
        }
        return Unit.f87273a;
    }
}
