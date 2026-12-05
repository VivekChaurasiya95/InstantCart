package in.swiggy.android.tejas.feature.search.api.suggestion;

import in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b;
import in.swiggy.android.tejas.network.utils.l;
import io.reactivex.t;
import kotlin.Metadata;
import kotlinx.io.a;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JQ\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/search/api/suggestion/ISearchInlineAdsJsonApi;", "", "", "pageID", b.LATITUDE, b.LONGITUDE, "collectionId", "requestBody", "Lio/reactivex/t;", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "evaluatePageJson", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lio/reactivex/t;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ISearchInlineAdsJsonApi {
    static /* synthetic */ t evaluatePageJson$default(ISearchInlineAdsJsonApi iSearchInlineAdsJsonApi, String str, String str2, String str3, String str4, Object obj, int i2, Object obj2) {
        if (obj2 != null) {
            a.y("Super calls with default arguments not supported in this target, function: evaluatePageJson");
            return null;
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        if ((i2 & 16) != 0) {
            obj = null;
        }
        return iSearchInlineAdsJsonApi.evaluatePageJson(str, str2, str3, str4, obj);
    }

    @POST("/api/v1/json/{pageID}")
    @l
    @NotNull
    t<Response<com.swiggy.gandalf.widgets.v2.Response>> evaluatePageJson(@Path("pageID") @NotNull String pageID, @NotNull @Query("lat") String latitude, @NotNull @Query("lng") String longitude, @Query("collection_identifier") String collectionId, @Body Object requestBody);
}
