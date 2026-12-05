package in.swiggy.android.tejas.feature.settings.api;

import com.swiggy.sf.foundation.gateway.v1.SettingsResponse;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import in.swiggy.android.tejas.oldapi.network.requests.u;
import io.reactivex.d;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J=\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006H'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/settings/api/ISettingsApi;", "", "Lin/swiggy/android/tejas/oldapi/network/requests/u;", "postableSettingMessageRequest", "", "silentSession", "", "pageType", "Lio/reactivex/d;", "Lretrofit2/Response;", "Lcom/swiggy/sf/foundation/gateway/v1/SettingsResponse;", "getSettingsResponse", "(Lin/swiggy/android/tejas/oldapi/network/requests/u;ZLjava/lang/String;)Lio/reactivex/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ISettingsApi {
    @l
    @NotNull
    @k
    @POST("api/v1/config/settings")
    d<Response<SettingsResponse>> getSettingsResponse(@Body u postableSettingMessageRequest, @Query("silentSession") boolean silentSession, @Header("page-type") String pageType);
}
