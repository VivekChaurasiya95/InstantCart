package in.swiggy.android.tejas.feature.recommends;

import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J@\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\n\u0010\u000bJE\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\r2\b\b\u0001\u0010\f\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\u000e\u0010\u000fJ@\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\f\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\u0010\u0010\u000bJC\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\r2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0011\u001a\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H'¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/recommends/IRecommendsApi;", "", "", "latlng", "recommendsId", "clientId", "", "enrichPoiComponents", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/feature/recommends/i;", "getRecommedsListFromLatlng", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/d;)Ljava/lang/Object;", "placeId", "Lio/reactivex/d;", "getRecommedsListFromPlaceId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lio/reactivex/d;", "getRecommendsListFromPlaceIdV2", PaymentConstants.CLIENT_ID, "source", "getRecommendsListFromHomePageApi", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IRecommendsApi {
    static /* synthetic */ Object getRecommedsListFromLatlng$default(IRecommendsApi iRecommendsApi, String str, String str2, String str3, boolean z, kotlin.coroutines.d dVar, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getRecommedsListFromLatlng");
            return null;
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        return iRecommendsApi.getRecommedsListFromLatlng(str, str2, str3, z, dVar);
    }

    static /* synthetic */ io.reactivex.d getRecommedsListFromPlaceId$default(IRecommendsApi iRecommendsApi, String str, String str2, String str3, boolean z, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getRecommedsListFromPlaceId");
            return null;
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        return iRecommendsApi.getRecommedsListFromPlaceId(str, str2, str3, z);
    }

    static /* synthetic */ Object getRecommendsListFromPlaceIdV2$default(IRecommendsApi iRecommendsApi, String str, String str2, String str3, boolean z, kotlin.coroutines.d dVar, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getRecommendsListFromPlaceIdV2");
            return null;
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        return iRecommendsApi.getRecommendsListFromPlaceIdV2(str, str2, str3, z, dVar);
    }

    @GET("/address/recommend")
    Object getRecommedsListFromLatlng(@NotNull @Query("latlng") String str, @Header("Recommends-Id") String str2, @Header(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.CLIENT_ID) @NotNull String str3, @Query("enrich_poi_components") boolean z, @NotNull kotlin.coroutines.d<? super Response<i>> dVar);

    @GET("/address/recommend")
    @NotNull
    io.reactivex.d<Response<i>> getRecommedsListFromPlaceId(@NotNull @Query("place_id") String placeId, @Header("Recommends-Id") String recommendsId, @Header(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.CLIENT_ID) @NotNull String clientId, @Query("enrich_poi_components") boolean enrichPoiComponents);

    @GET("/address/homepage")
    @NotNull
    io.reactivex.d<Response<i>> getRecommendsListFromHomePageApi(@NotNull @Query("latlng") String latlng, @Header(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.CLIENT_ID) @NotNull String client_id, @Header("source") @NotNull String source, @Header("recommends-Id") @NotNull String recommendsId);

    @GET("/address/recommend")
    Object getRecommendsListFromPlaceIdV2(@NotNull @Query("place_id") String str, @Header("Recommends-Id") String str2, @Header(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.CLIENT_ID) @NotNull String str3, @Query("enrich_poi_components") boolean z, @NotNull kotlin.coroutines.d<? super Response<i>> dVar);
}
