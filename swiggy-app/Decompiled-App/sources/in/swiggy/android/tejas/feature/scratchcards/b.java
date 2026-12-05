package in.swiggy.android.tejas.feature.scratchcards;

import com.swiggy.discountgateway.reward.v1.AssignRewardOffersResponse;
import com.swiggy.discountgateway.reward.v1.RewardOffer;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.scratchcards.model.d0;
import in.swiggy.android.tejas.feature.scratchcards.model.y;
import in.swiggy.android.tejas.feature.scratchcards.model.z;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private static final String TAG = "AssignRewardOfferTransformer";

    @NotNull
    private final c rewardOfferInfoTransformer;

    public b(c cVar) {
        this.rewardOfferInfoTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        y yVarA;
        String str;
        AssignRewardOffersResponse assignRewardOffersResponse = (AssignRewardOffersResponse) obj;
        assignRewardOffersResponse.getClass();
        AssignRewardOffersResponse.AssignRewardOfferResponse assignRewardOfferResponse = (AssignRewardOffersResponse.AssignRewardOfferResponse) CollectionsKt.W(0, assignRewardOffersResponse.getResponses());
        String strB = null;
        if ((assignRewardOfferResponse != null ? assignRewardOfferResponse.getReward_offer() : null) != null) {
            c cVar = this.rewardOfferInfoTransformer;
            RewardOffer reward_offer = assignRewardOfferResponse.getReward_offer();
            reward_offer.getClass();
            cVar.getClass();
            yVarA = c.a(reward_offer);
        } else {
            yVarA = null;
        }
        if (assignRewardOfferResponse != null) {
            try {
                RewardOffer reward_offer2 = assignRewardOfferResponse.getReward_offer();
                if (reward_offer2 != null) {
                    strB = d0.b(d0.a(reward_offer2));
                }
            } catch (Exception e2) {
                w.l(TAG, e2);
                str = "";
            }
        }
        str = strB;
        return new z(yVarA, str);
    }
}
