package in.swiggy.android.tejas.feature.discovery.food;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.feature.discovery.food.FoodDiscoveryManager$getFoodListing$2", f = "FoodDiscoveryManager.kt", l = {43, 43}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FoodDiscoveryManager$getFoodListing$2 extends SuspendLambda implements Function1<kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>>, Object> {
    final /* synthetic */ in.swiggy.android.tejas.feature.home.model.configs.b $discoveryRequestParams;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryManager$getFoodListing$2(b bVar, in.swiggy.android.tejas.feature.home.model.configs.b bVar2, kotlin.coroutines.d dVar) {
        super(1, dVar);
        this.this$0 = bVar;
        this.$discoveryRequestParams = bVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d dVar) {
        return new FoodDiscoveryManager$getFoodListing$2(this.this$0, this.$discoveryRequestParams, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((FoodDiscoveryManager$getFoodListing$2) create((kotlin.coroutines.d) obj)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            l.b(obj);
            d dVar = this.this$0.foodDiscoveryStoreManager;
            if (dVar == null) {
                Intrinsics.l("foodDiscoveryStoreManager");
                throw null;
            }
            in.swiggy.android.tejas.feature.home.model.configs.b bVar = this.$discoveryRequestParams;
            this.label = 1;
            obj = dVar.c(bVar, this);
            if (obj != coroutineSingletons) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        this.label = 2;
        Object objK = i.k((g) obj, this);
        return objK == coroutineSingletons ? coroutineSingletons : objK;
    }
}
