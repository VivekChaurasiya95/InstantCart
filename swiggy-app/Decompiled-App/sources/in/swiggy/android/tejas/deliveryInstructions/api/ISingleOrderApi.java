package in.swiggy.android.tejas.deliveryInstructions.api;

import in.swiggy.android.tejas.commons.api.models.a;
import in.swiggy.android.tejas.oldapi.network.responses.h0;
import in.swiggy.android.tejas.utils.c;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\fJ5\u0010\t\u001a\u001e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0007`\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\n¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/deliveryInstructions/api/ISingleOrderApi;", "", "", "orderId", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/h0;", "Lin/swiggy/android/tejas/api/RetroResponseFlow;", "getOrderData", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/g;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ISingleOrderApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: in.swiggy.android.tejas.deliveryInstructions.api.ISingleOrderApi$a, reason: from kotlin metadata */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final String GET_SINGLE_ORDER_API = "api/v1/order/getSingleOrder";

        private Companion() {
        }
    }

    @GET(c.GET_SINGLE_ORDER_API)
    @NotNull
    g<Response<a<h0>>> getOrderData(@NotNull @Query("order_id") String orderId);
}
