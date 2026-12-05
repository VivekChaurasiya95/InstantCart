package in.swiggy.android.tejas.feature.launch.prelaunch;

import in.swiggy.android.tejas.oldapi.network.requests.s;
import in.swiggy.android.tejas.oldapi.network.responses.w;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J5\u0010\t\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/launch/prelaunch/IPreLaunchAPI;", "", "Lin/swiggy/android/tejas/oldapi/network/requests/s;", "postablePreLaunchRequest", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/w;", "Lin/swiggy/android/tejas/api/RetroResponseFlow;", "getPreLaunchData", "(Lin/swiggy/android/tejas/oldapi/network/requests/s;)Lkotlinx/coroutines/flow/g;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IPreLaunchAPI {
    @POST("api/v1/config/preLaunch")
    @NotNull
    g<Response<in.swiggy.android.tejas.commons.api.models.a<w>>> getPreLaunchData(@Body @NotNull s postablePreLaunchRequest);
}
