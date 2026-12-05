package in.swiggy.android.compass.reverseGeocode;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J>\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\n\u0010\u000bJ@\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\f\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\r\u0010\u000b¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/compass/reverseGeocode/d;", "", "", "latlng", "recommendsId", "clientId", "", "enrichPoiComponents", "Lretrofit2/Response;", "Lin/swiggy/android/compass/reverseGeocode/t;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/d;)Ljava/lang/Object;", "placeId", "a", "compass"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface d {
    @GET("/address/recommend")
    Object a(@NotNull @Query("place_id") String str, @Header("Recommends-Id") String str2, @Header(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.CLIENT_ID) @NotNull String str3, @Query("enrich_poi_components") boolean z, @NotNull kotlin.coroutines.d<? super Response<t>> dVar);

    @GET("/address/recommend")
    Object b(@NotNull @Query("latlng") String str, @Header("Recommends-Id") @NotNull String str2, @Header(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.CLIENT_ID) @NotNull String str3, @Query("enrich_poi_components") boolean z, @NotNull kotlin.coroutines.d<? super Response<t>> dVar);
}
