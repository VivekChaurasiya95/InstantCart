package in.swiggy.android.tejas.feature.scratchcards;

import com.swiggy.discountgateway.reward.v1.RewardOffer;
import com.swiggy.discountgateway.reward.v1.UnlockRewardOffersResponse;
import in.swiggy.android.tejas.feature.scratchcards.model.y;
import in.swiggy.android.tejas.feature.scratchcards.model.z;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final c rewardOfferInfoTransformer;

    public d(c cVar) {
        this.rewardOfferInfoTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        y yVarA;
        UnlockRewardOffersResponse unlockRewardOffersResponse = (UnlockRewardOffersResponse) obj;
        unlockRewardOffersResponse.getClass();
        UnlockRewardOffersResponse.UnlockRewardOfferResponse unlockRewardOfferResponse = (UnlockRewardOffersResponse.UnlockRewardOfferResponse) CollectionsKt.W(0, unlockRewardOffersResponse.getResponses());
        if ((unlockRewardOfferResponse != null ? unlockRewardOfferResponse.getReward_offer() : null) != null) {
            c cVar = this.rewardOfferInfoTransformer;
            RewardOffer reward_offer = unlockRewardOfferResponse.getReward_offer();
            reward_offer.getClass();
            cVar.getClass();
            yVarA = c.a(reward_offer);
        } else {
            yVarA = null;
        }
        return new z(yVarA, null);
    }
}
