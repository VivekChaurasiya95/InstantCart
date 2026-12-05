package in.swiggy.android.tejas.feature.recommends;

import in.swiggy.koordinates.compass.reverseGeocode.api.data.j;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/recommends/IKmmRecommendsApi;", "", "", "latLng", "recommendsId", "", "enrichPoiComponents", "Lretrofit2/Response;", "Lin/swiggy/koordinates/compass/reverseGeocode/api/data/j;", "getRecommedsListFromLatlng", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/d;)Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IKmmRecommendsApi {
    static /* synthetic */ Object getRecommedsListFromLatlng$default(IKmmRecommendsApi iKmmRecommendsApi, String str, String str2, boolean z, kotlin.coroutines.d dVar, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getRecommedsListFromLatlng");
            return null;
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        return iKmmRecommendsApi.getRecommedsListFromLatlng(str, str2, z, dVar);
    }

    @GET("/address/recommend")
    Object getRecommedsListFromLatlng(@NotNull @Query("latlng") String str, @Header("Recommends-Id") String str2, @Query("enrich_poi_components") boolean z, @NotNull kotlin.coroutines.d<? super Response<j>> dVar);
}
