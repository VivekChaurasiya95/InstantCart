package in.swiggy.android.tejas.ozone.api;

import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.commons.api.models.b;
import in.swiggy.android.tejas.payment.model.juspaywallet.JuspayAuthTokenV2Response;
import kotlin.Metadata;
import kotlin.coroutines.d;
import okhttp3.RequestBody;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010J*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\tJ&\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00062\b\b\u0001\u0010\n\u001a\u00020\u0002H§@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/ozone/api/IInAppUPIApi;", "", "", "inAppUPIAccountsHash", "Lokhttp3/RequestBody;", "requestBody", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/b;", "saveGstResponse", "(Ljava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/d;)Ljava/lang/Object;", "tenant", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/payment/model/juspaywallet/JuspayAuthTokenV2Response;", "clientAuthTokenV2", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IInAppUPIApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: in.swiggy.android.tejas.ozone.api.IInAppUPIApi$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final String GET_CLIENT_AUTH_TOKEN_V2 = "/payment/presentation/api/juspaywallets/v2/getCustomerAuthToken";

        @NotNull
        private static final String SAVE_GST_RESPONSE = "/payment/presentation/v1/inappupi/update";

        private Companion() {
        }
    }

    @GET("/payment/presentation/api/juspaywallets/v2/getCustomerAuthToken")
    Object clientAuthTokenV2(@Header("tenant") @NotNull String str, @NotNull d<? super Response<a<JuspayAuthTokenV2Response>>> dVar);

    @POST("/payment/presentation/v1/inappupi/update")
    Object saveGstResponse(@Header("inapp_upi_accounts_hash") @NotNull String str, @Body @NotNull RequestBody requestBody, @NotNull d<? super Response<b>> dVar);
}
