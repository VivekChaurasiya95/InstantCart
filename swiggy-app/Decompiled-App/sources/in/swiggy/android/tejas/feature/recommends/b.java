package in.swiggy.android.tejas.feature.recommends;

import io.reactivex.internal.operators.flowable.c0;
import io.reactivex.internal.operators.flowable.k0;
import io.reactivex.internal.operators.flowable.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    @NotNull
    private final IKmmRecommendsApi kmmRecommendsApi;

    @NotNull
    private final IRecommendsApi recommendsApi;

    public b(IRecommendsApi iRecommendsApi, IKmmRecommendsApi iKmmRecommendsApi) {
        this.recommendsApi = iRecommendsApi;
        this.kmmRecommendsApi = iKmmRecommendsApi;
    }

    public final Object c(String str, String str2, ContinuationImpl continuationImpl) {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new RecommendsApiManager$getRecommedsListFromLatlng$2(this, str, str2, null), continuationImpl);
    }

    public final k0 d(String str) {
        str.getClass();
        io.reactivex.d recommedsListFromPlaceId$default = IRecommendsApi.getRecommedsListFromPlaceId$default(this.recommendsApi, str, null, "swiggy-consumer-android", false, 8, null);
        in.swiggy.android.tejas.feature.order.a aVar = new in.swiggy.android.tejas.feature.order.a(7, new in.swiggy.android.tejas.feature.dishfirst.b(27));
        recommedsListFromPlaceId$default.getClass();
        return new k0(new z(new z(new c0(recommedsListFromPlaceId$default, aVar, 2), new in.swiggy.android.tejas.feature.order.a(8, new in.swiggy.android.tejas.feature.dishfirst.b(28))), new in.swiggy.android.perfkit.perfprofiling.network.a(18, new in.swiggy.android.tejas.feature.dishfirst.b(29))));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(String str, String str2, ContinuationImpl continuationImpl) {
        RecommendsApiManager$getRecommendsListFromPlaceIdV2$1 recommendsApiManager$getRecommendsListFromPlaceIdV2$1;
        if (continuationImpl instanceof RecommendsApiManager$getRecommendsListFromPlaceIdV2$1) {
            recommendsApiManager$getRecommendsListFromPlaceIdV2$1 = (RecommendsApiManager$getRecommendsListFromPlaceIdV2$1) continuationImpl;
            int i2 = recommendsApiManager$getRecommendsListFromPlaceIdV2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                recommendsApiManager$getRecommendsListFromPlaceIdV2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                recommendsApiManager$getRecommendsListFromPlaceIdV2$1 = new RecommendsApiManager$getRecommendsListFromPlaceIdV2$1(this, continuationImpl);
            }
        } else {
            recommendsApiManager$getRecommendsListFromPlaceIdV2$1 = new RecommendsApiManager$getRecommendsListFromPlaceIdV2$1(this, continuationImpl);
        }
        RecommendsApiManager$getRecommendsListFromPlaceIdV2$1 recommendsApiManager$getRecommendsListFromPlaceIdV2$2 = recommendsApiManager$getRecommendsListFromPlaceIdV2$1;
        Object recommendsListFromPlaceIdV2$default = recommendsApiManager$getRecommendsListFromPlaceIdV2$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = recommendsApiManager$getRecommendsListFromPlaceIdV2$2.label;
        if (i3 == 0) {
            l.b(recommendsListFromPlaceIdV2$default);
            IRecommendsApi iRecommendsApi = this.recommendsApi;
            recommendsApiManager$getRecommendsListFromPlaceIdV2$2.L$0 = null;
            recommendsApiManager$getRecommendsListFromPlaceIdV2$2.L$1 = null;
            recommendsApiManager$getRecommendsListFromPlaceIdV2$2.label = 1;
            recommendsListFromPlaceIdV2$default = IRecommendsApi.getRecommendsListFromPlaceIdV2$default(iRecommendsApi, str, str2, "swiggy-consumer-android", false, recommendsApiManager$getRecommendsListFromPlaceIdV2$2, 8, null);
            if (recommendsListFromPlaceIdV2$default == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(recommendsListFromPlaceIdV2$default);
        }
        Response response = (Response) recommendsListFromPlaceIdV2$default;
        if (!response.isSuccessful()) {
            return new i(0);
        }
        i iVar = (i) response.body();
        return iVar == null ? new i(0) : iVar;
    }

    public final Object f(String str, String str2, kotlin.coroutines.d dVar) {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new RecommendsApiManager$kmmReverseGeocodeApi$2(this, str, str2, null), dVar);
    }
}
