package in.swiggy.android.tejas.feature.referee.api;

import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.oldapi.network.responses.y;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J5\u0010\t\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/referee/api/IGiftIntrigueApi;", "", "Lin/swiggy/android/tejas/feature/referee/models/a;", Constants.SessionReplay.OFFLINE_KEY_BODY, "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/y;", "Lin/swiggy/android/tejas/api/RetroResponseFlow;", "giftIntrigueApi", "(Lin/swiggy/android/tejas/feature/referee/models/a;)Lkotlinx/coroutines/flow/g;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IGiftIntrigueApi {
    @POST("api/v1/referral/intrigue")
    @NotNull
    g<Response<a<y>>> giftIntrigueApi(@Body @NotNull in.swiggy.android.tejas.feature.referee.models.a body);
}
