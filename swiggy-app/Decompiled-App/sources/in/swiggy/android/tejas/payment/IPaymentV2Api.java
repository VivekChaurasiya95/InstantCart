package in.swiggy.android.tejas.payment;

import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.payment.model.juspaywallet.JuspayAuthTokenV3Response;
import io.reactivex.d;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000 \f2\u00020\u0001:\u0001\rJ+\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\tJ&\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/payment/IPaymentV2Api;", "", "", "tenants", "Lio/reactivex/d;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/payment/model/juspaywallet/JuspayAuthTokenV3Response;", "getAuthTokenForJuspayV3", "(Ljava/lang/String;)Lio/reactivex/d;", "getAuthTokenForJuspayV3Suspend", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IPaymentV2Api {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String JUSPAY_AUTH_TOKEN_V3_PATH = "/api/v3/juspay/get-customer-auth-token";

    /* JADX INFO: renamed from: in.swiggy.android.tejas.payment.IPaymentV2Api$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String JUSPAY_AUTH_TOKEN_V3_PATH = "/api/v3/juspay/get-customer-auth-token";

        private Companion() {
        }
    }

    @Headers({"x-source: home"})
    @GET("/api/v3/juspay/get-customer-auth-token")
    @NotNull
    d<Response<a<JuspayAuthTokenV3Response>>> getAuthTokenForJuspayV3(@Header("tenants") @NotNull String tenants);

    @Headers({"x-source: home"})
    @GET("/api/v3/juspay/get-customer-auth-token")
    Object getAuthTokenForJuspayV3Suspend(@Header("tenants") @NotNull String str, @NotNull kotlin.coroutines.d<? super Response<a<JuspayAuthTokenV3Response>>> dVar);
}
