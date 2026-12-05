package in.swiggy.android.feature.scratchCards.ui;

import com.swiggy.discountgateway.reward.v1.RewardOffer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public static final String a(RewardOffer.State state) {
        state.getClass();
        return state instanceof RewardOffer.State.Unrecognized ? "UNRECOGNIZED" : state.toString();
    }
}
