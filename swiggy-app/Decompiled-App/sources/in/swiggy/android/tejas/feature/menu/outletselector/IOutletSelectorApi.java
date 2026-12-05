package in.swiggy.android.tejas.feature.menu.outletselector;

import in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b;
import in.swiggy.android.tejas.network.utils.k;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JB\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\n\u0010\u000bJB\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\f\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/outletselector/IOutletSelectorApi;", "", "", "sectionId", "", b.LATITUDE, b.LONGITUDE, "requestBody", "Lretrofit2/Response;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "getOutletSelectorsList", "(Ljava/lang/String;DDLjava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getOutletSelectorsJsonList", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IOutletSelectorApi {
    static /* synthetic */ Object getOutletSelectorsJsonList$default(IOutletSelectorApi iOutletSelectorApi, String str, double d2, double d3, Object obj, d dVar, int i2, Object obj2) {
        if (obj2 != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getOutletSelectorsJsonList");
            return null;
        }
        if ((i2 & 8) != 0) {
            obj = null;
        }
        return iOutletSelectorApi.getOutletSelectorsJsonList(str, d2, d3, obj, dVar);
    }

    static /* synthetic */ Object getOutletSelectorsList$default(IOutletSelectorApi iOutletSelectorApi, String str, double d2, double d3, Object obj, d dVar, int i2, Object obj2) {
        if (obj2 != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: getOutletSelectorsList");
            return null;
        }
        if ((i2 & 8) != 0) {
            obj = null;
        }
        return iOutletSelectorApi.getOutletSelectorsList(str, d2, d3, obj, dVar);
    }

    @k
    @POST("/api/v1/json/layout-section/{sectionId}")
    Object getOutletSelectorsJsonList(@Path("sectionId") String str, @Query("lat") double d2, @Query("lng") double d3, @Body Object obj, @NotNull d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);

    @k
    @POST("/api/v1/layout-section/{sectionId}")
    Object getOutletSelectorsList(@Path("sectionId") String str, @Query("lat") double d2, @Query("lng") double d3, @Body Object obj, @NotNull d<? super Response<com.swiggy.gandalf.widgets.v2.Response>> dVar);
}
