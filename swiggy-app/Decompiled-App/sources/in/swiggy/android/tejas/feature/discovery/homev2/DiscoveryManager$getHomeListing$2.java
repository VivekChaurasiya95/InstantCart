package in.swiggy.android.tejas.feature.discovery.homev2;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.l;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.tejas.feature.discovery.homev2.DiscoveryManager$getHomeListing$2", f = "DiscoveryManager.kt", l = {32, 32}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DiscoveryManager$getHomeListing$2 extends SuspendLambda implements Function1<kotlin.coroutines.d<? super Response<com.swiggy.gandalf.widgets.v2.Response>>, Object> {
    final /* synthetic */ in.swiggy.android.tejas.feature.home.model.configs.a $discoveryRequestParams;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryManager$getHomeListing$2(b bVar, in.swiggy.android.tejas.feature.home.model.configs.a aVar, kotlin.coroutines.d dVar) {
        super(1, dVar);
        this.this$0 = bVar;
        this.$discoveryRequestParams = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d dVar) {
        return new DiscoveryManager$getHomeListing$2(this.this$0, this.$discoveryRequestParams, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((DiscoveryManager$getHomeListing$2) create((kotlin.coroutines.d) obj)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            l.b(obj);
            d dVar = this.this$0.discoveryStoreManager;
            in.swiggy.android.tejas.feature.home.model.configs.a aVar = this.$discoveryRequestParams;
            this.label = 1;
            obj = dVar.d(aVar, this);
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
