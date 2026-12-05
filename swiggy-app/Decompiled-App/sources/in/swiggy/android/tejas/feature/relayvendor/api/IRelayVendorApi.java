package in.swiggy.android.tejas.feature.relayvendor.api;

import in.swiggy.android.tejas.feature.relayvendor.RelayVendorRequest;
import in.swiggy.android.tejas.feature.relayvendor.RelayVerificationOrderRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \f2\u00020\u0001:\u0001\rJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/relayvendor/api/IRelayVendorApi;", "", "Lin/swiggy/android/tejas/feature/relayvendor/RelayVendorRequest;", "relayVendorRequest", "Lretrofit2/Response;", "", "callRelayVendorApi", "(Lin/swiggy/android/tejas/feature/relayvendor/RelayVendorRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lin/swiggy/android/tejas/feature/relayvendor/RelayVerificationOrderRequest;", "relayVerificationOrderRequest", "callRelayVerificationOrderApi", "(Lin/swiggy/android/tejas/feature/relayvendor/RelayVerificationOrderRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IRelayVendorApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String RELAY_VENDOR_API_ENDPOINT = "/api/v1/instamart/relay-vendor-order";

    @NotNull
    public static final String RELAY_VERIFICATION_ORDER_API_ENDPOINT = "/api/v1/instamart/relay-verification-order";

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.relayvendor.api.IRelayVendorApi$a, reason: from kotlin metadata */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String RELAY_VENDOR_API_ENDPOINT = "/api/v1/instamart/relay-vendor-order";

        @NotNull
        public static final String RELAY_VERIFICATION_ORDER_API_ENDPOINT = "/api/v1/instamart/relay-verification-order";

        private Companion() {
        }
    }

    @Headers({"Content-Type:application/json"})
    @POST("/api/v1/instamart/relay-vendor-order")
    Object callRelayVendorApi(@Body @NotNull RelayVendorRequest relayVendorRequest, @NotNull d<? super Response<Unit>> dVar);

    @Headers({"Content-Type:application/json"})
    @POST("/api/v1/instamart/relay-verification-order")
    Object callRelayVerificationOrderApi(@Body @NotNull RelayVerificationOrderRequest relayVerificationOrderRequest, @NotNull d<? super Response<Unit>> dVar);
}
