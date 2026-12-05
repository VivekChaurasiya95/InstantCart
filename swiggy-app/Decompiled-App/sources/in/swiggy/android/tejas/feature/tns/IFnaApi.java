package in.swiggy.android.tejas.feature.tns;

import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.commons.api.models.b;
import kotlin.Metadata;
import kotlin.coroutines.d;
import okhttp3.RequestBody;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/tns/IFnaApi;", "", "Lin/swiggy/android/tejas/feature/tns/model/b;", "tnsApiRequest", "Lio/reactivex/d;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/b;", "sendTnsSignals", "(Lin/swiggy/android/tejas/feature/tns/model/b;)Lio/reactivex/d;", "Lokhttp3/RequestBody;", Constants.SessionReplay.OFFLINE_KEY_BODY, "sendDeviceIdSignals", "(Lokhttp3/RequestBody;Lkotlin/coroutines/d;)Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IFnaApi {
    @POST("api/fraudnabuse/v1/fact/device-session/fingerprint")
    Object sendDeviceIdSignals(@Body @NotNull RequestBody requestBody, @NotNull d<? super Response<b>> dVar);

    @POST("api/fraudnabuse/v1/entity")
    @NotNull
    io.reactivex.d<Response<b>> sendTnsSignals(@Body @NotNull in.swiggy.android.tejas.feature.tns.model.b tnsApiRequest);
}
