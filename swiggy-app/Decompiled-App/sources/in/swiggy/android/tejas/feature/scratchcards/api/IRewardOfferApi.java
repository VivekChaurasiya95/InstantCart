package in.swiggy.android.tejas.feature.scratchcards.api;

import com.swiggy.discountgateway.reward.v1.AssignRewardOffersResponse;
import com.swiggy.discountgateway.reward.v1.UnlockRewardOffersResponse;
import in.swiggy.android.tejas.feature.scratchcards.model.e0;
import in.swiggy.android.tejas.network.utils.k;
import in.swiggy.android.tejas.network.utils.l;
import kotlin.Metadata;
import kotlinx.coroutines.flow.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fJ/\u0010\b\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0006`\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\tJ/\u0010\n\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0006`\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\n\u0010\tJ/\u0010\f\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00050\u0004j\b\u0012\u0004\u0012\u00020\u000b`\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\f\u0010\tJ/\u0010\r\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00050\u0004j\b\u0012\u0004\u0012\u00020\u000b`\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\r\u0010\t¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/feature/scratchcards/api/IRewardOfferApi;", "", "Lin/swiggy/android/tejas/feature/scratchcards/model/e0;", "rewardOffersRequest", "Lkotlinx/coroutines/flow/g;", "Lretrofit2/Response;", "Lcom/swiggy/discountgateway/reward/v1/AssignRewardOffersResponse;", "Lin/swiggy/android/tejas/api/ProtoResponseFlow;", "assignRewardOffer", "(Lin/swiggy/android/tejas/feature/scratchcards/model/e0;)Lkotlinx/coroutines/flow/g;", "assignRewardOfferJson", "Lcom/swiggy/discountgateway/reward/v1/UnlockRewardOffersResponse;", "unlockRewardOffer", "unlockRewardOfferJson", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IRewardOfferApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.scratchcards.api.IRewardOfferApi$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final String ASSIGN_REWARD_PATH = "/api/v1/scratch-card/assign";

        @NotNull
        private static final String UNLOCK_REWARD_PATH = "/api/v1/scratch-card/unlock";

        private Companion() {
        }
    }

    @k
    @POST("/api/v1/scratch-card/assign")
    @NotNull
    g<Response<AssignRewardOffersResponse>> assignRewardOffer(@Body @NotNull e0 rewardOffersRequest);

    @POST("/api/v1/scratch-card/assign")
    @l
    @NotNull
    g<Response<AssignRewardOffersResponse>> assignRewardOfferJson(@Body @NotNull e0 rewardOffersRequest);

    @k
    @POST("/api/v1/scratch-card/unlock")
    @NotNull
    g<Response<UnlockRewardOffersResponse>> unlockRewardOffer(@Body @NotNull e0 rewardOffersRequest);

    @POST("/api/v1/scratch-card/unlock")
    @l
    @NotNull
    g<Response<UnlockRewardOffersResponse>> unlockRewardOfferJson(@Body @NotNull e0 rewardOffersRequest);
}
