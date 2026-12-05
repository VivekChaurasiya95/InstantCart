package in.swiggy.android.tejas.feature.cancellation;

import kotlin.Metadata;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.PUT;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\fJ0\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\t\u0010\n¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/cancellation/ICancelOnlyApi;", "", "", "orderId", "Lin/swiggy/android/tejas/feature/cancellation/b;", "cancelOnlyRequest", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/cancellation/c;", "cancelOnly", "(Ljava/lang/String;Lin/swiggy/android/tejas/feature/cancellation/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ICancelOnlyApi {

    @NotNull
    public static final String CANCEL_ONLY = "v1/cancel-only/order/{orderId}";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String ORDER_ID = "orderId";

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.cancellation.ICancelOnlyApi$a, reason: from kotlin metadata */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String CANCEL_ONLY = "v1/cancel-only/order/{orderId}";

        @NotNull
        public static final String ORDER_ID = "orderId";

        private Companion() {
        }
    }

    static /* synthetic */ Object cancelOnly$default(ICancelOnlyApi iCancelOnlyApi, String str, b bVar, d dVar, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: cancelOnly");
            return null;
        }
        if ((i2 & 2) != 0) {
            bVar = new b(0);
        }
        return iCancelOnlyApi.cancelOnly(str, bVar, dVar);
    }

    @PUT("v1/cancel-only/order/{orderId}")
    Object cancelOnly(@Path("orderId") @NotNull String str, @Body @NotNull b bVar, @NotNull d<? super Response<in.swiggy.android.tejas.commons.api.models.a<c>>> dVar);
}
