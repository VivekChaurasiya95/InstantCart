package in.swiggy.android.tejas.feature.discovery.food;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.e;
import in.swiggy.android.tejas.feature.home.IDiscoveryAPI;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.g;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.feature.discovery.food.FoodDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1", f = "FoodDiscoveryStoreManager.kt", l = {170}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/configs/b;", PayU3DS2Constants.KEY, "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "<anonymous>", "(Lin/swiggy/android/tejas/feature/home/model/configs/b;)Lkotlinx/coroutines/flow/g;"}, k = 3, mv = {2, 2, 0})
final class FoodDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1 extends SuspendLambda implements Function2<in.swiggy.android.tejas.feature.home.model.configs.b, kotlin.coroutines.d<? super g<? extends Response<com.swiggy.gandalf.widgets.v2.Response>>>, Object> {
    final /* synthetic */ IDiscoveryAPI $api;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1(d dVar, IDiscoveryAPI iDiscoveryAPI, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.this$0 = dVar;
        this.$api = iDiscoveryAPI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FoodDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1 foodDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1 = new FoodDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1(this.this$0, this.$api, dVar);
        foodDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1.L$0 = obj;
        return foodDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryStoreManager$getStoreWithoutSourceOfTruth$1) create((in.swiggy.android.tejas.feature.home.model.configs.b) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.feature.home.model.configs.b bVar = (in.swiggy.android.tejas.feature.home.model.configs.b) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        d dVar = this.this$0;
        IDiscoveryAPI iDiscoveryAPI = this.$api;
        this.L$0 = null;
        this.label = 1;
        Object objD = dVar.d(iDiscoveryAPI, bVar, this);
        return objD == coroutineSingletons ? coroutineSingletons : objD;
    }
}
