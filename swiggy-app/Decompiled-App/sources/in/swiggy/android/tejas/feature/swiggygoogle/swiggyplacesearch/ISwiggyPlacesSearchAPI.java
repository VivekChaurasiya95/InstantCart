package in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch;

import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.model.h;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001JW\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0018\b\u0001\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0006H'¢\u0006\u0004\b\u000b\u0010\fJR\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0018\b\u0001\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0006H§@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/swiggygoogle/swiggyplacesearch/ISwiggyPlacesSearchAPI;", "", "", "searchQuery", FirebaseAnalytics.Param.LOCATION, "radius", "", "headers", "Lio/reactivex/d;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/feature/swiggygoogle/swiggyplacesearch/model/h;", "getGooglePlacesFromSwiggyPlaceAutoCompleteApi", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lio/reactivex/d;", "getGooglePlacesFromSwiggyPlaceAutoCompleteApiV2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/d;)Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ISwiggyPlacesSearchAPI {
    @GET("/place/autocomplete")
    @NotNull
    io.reactivex.d<Response<h>> getGooglePlacesFromSwiggyPlaceAutoCompleteApi(@NotNull @Query("input") String searchQuery, @Query(FirebaseAnalytics.Param.LOCATION) String location, @Query("radius") String radius, @HeaderMap Map<String, String> headers);

    @GET("/place/autocomplete")
    Object getGooglePlacesFromSwiggyPlaceAutoCompleteApiV2(@NotNull @Query("input") String str, @Query(FirebaseAnalytics.Param.LOCATION) String str2, @Query("radius") String str3, @HeaderMap Map<String, String> map, @NotNull kotlin.coroutines.d<? super Response<h>> dVar);
}
