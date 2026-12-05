package in.swiggy.android.launchApi.aggregated;

import com.swiggy.sf.foundation.gateway.v1.LaunchResponse;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.HeaderMap;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/launchApi/aggregated/e;", "", "", "", "headers", "Lin/swiggy/android/tejas/oldapi/network/requests/e;", "postableLaunchRequest", "Lretrofit2/Response;", "Lcom/swiggy/sf/foundation/gateway/v1/LaunchResponse;", "a", "(Ljava/util/Map;Lin/swiggy/android/tejas/oldapi/network/requests/e;Lkotlin/coroutines/d;)Ljava/lang/Object;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface e {
    @l
    @k
    @Headers({"Content-Encoding:gzip"})
    @POST("api/v2/launch")
    Object a(@HeaderMap @NotNull Map<String, String> map, @Body @NotNull in.swiggy.android.tejas.oldapi.network.requests.e eVar, @NotNull kotlin.coroutines.d<? super Response<LaunchResponse>> dVar);
}
