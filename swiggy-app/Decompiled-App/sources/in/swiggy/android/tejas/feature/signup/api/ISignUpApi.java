package in.swiggy.android.tejas.feature.signup.api;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.feature.signup.models.c;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JI\u0010\f\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b0\u0007j\b\u0012\u0004\u0012\u00020\n`\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/signup/api/ISignUpApi;", "", "", AnalyticsAttribute.DEVICE_MANUFACTURER_ATTRIBUTE, "deviceModelName", "Lin/swiggy/android/tejas/feature/signup/models/c;", Constants.SessionReplay.OFFLINE_KEY_BODY, "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/m0;", "Lin/swiggy/android/tejas/api/RetroResponseFlow;", "signUpUser", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/feature/signup/models/c;)Lkotlinx/coroutines/flow/g;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ISignUpApi {
    @POST("api/v3/app/signup")
    @NotNull
    g<Response<a<m0>>> signUpUser(@Header("manufacturer") @NotNull String deviceManufacturer, @Header("model-name") @NotNull String deviceModelName, @Body @NotNull c body);
}
