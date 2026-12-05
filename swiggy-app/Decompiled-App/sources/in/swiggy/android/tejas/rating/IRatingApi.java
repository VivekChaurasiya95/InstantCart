package in.swiggy.android.tejas.rating;

import com.swiggy.sf.foundation.gateway.v1.RatingsMetaInfoResponseV2;
import in.swiggy.android.tejas.network.utils.k;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \n2\u00020\u0001:\u0001\u000bJ/\u0010\b\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0006`\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\t¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/rating/IRatingApi;", "", "Lin/swiggy/android/tejas/rating/g;", "requestBody", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/sf/foundation/gateway/v1/RatingsMetaInfoResponseV2;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "getReviewsMeta", "(Lin/swiggy/android/tejas/rating/g;)Lkotlinx/coroutines/flow/g;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IRatingApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: in.swiggy.android.tejas.rating.IRatingApi$a, reason: from kotlin metadata */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final String REVIEWS_META = "/api/v1/review/meta";

        private Companion() {
        }
    }

    @k
    @POST("/api/v1/review/meta")
    @NotNull
    kotlinx.coroutines.flow.g<Response<RatingsMetaInfoResponseV2>> getReviewsMeta(@Body @NotNull g requestBody);
}
