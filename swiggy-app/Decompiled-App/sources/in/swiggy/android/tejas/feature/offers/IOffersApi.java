package in.swiggy.android.tejas.feature.offers;

import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J:\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H§@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/offers/IOffersApi;", "", "Lin/swiggy/android/tejas/feature/offers/PostableOfferRequest;", "offerRequest", "", "lat", "lng", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/commons/oldapi/models/offers/a;", "getOfferDetail", "(Lin/swiggy/android/tejas/feature/offers/PostableOfferRequest;DDLkotlin/coroutines/d;)Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IOffersApi {
    @POST("/api/v1/offer")
    Object getOfferDetail(@Body @NotNull PostableOfferRequest postableOfferRequest, @Query("lat") double d2, @Query("lng") double d3, @NotNull d<? super Response<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.commons.oldapi.models.offers.a>>> dVar);
}
