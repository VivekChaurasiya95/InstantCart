package in.swiggy.android.tejas.feature.menu.swiggydirect.api;

import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.feature.menu.swiggydirect.model.b;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JC\u0010\n\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00060\u0005j\b\u0012\u0004\u0012\u00020\b`\t2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/swiggydirect/api/IBrandApi;", "", "", "brandId", "sessionRef", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/menu/swiggydirect/model/b;", "Lin/swiggy/android/tejas/api/RetroResponseFlow;", "getRestaurantID", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IBrandApi {
    @GET("/api/v1/restaurant/brand/{brandId}")
    @NotNull
    g<Response<a<b>>> getRestaurantID(@Path("brandId") String brandId, @Query("session_ref") String sessionRef);
}
