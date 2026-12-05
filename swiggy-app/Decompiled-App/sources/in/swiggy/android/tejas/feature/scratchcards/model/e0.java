package in.swiggy.android.tejas.feature.scratchcards.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/feature/scratchcards/model/e0;", "", "", "", "rewardOfferIds", "Ljava/util/List;", "getRewardOfferIds", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e0 {

    @SerializedName("reward_offer_ids")
    @NotNull
    private final List<String> rewardOfferIds;

    public e0(List list) {
        list.getClass();
        this.rewardOfferIds = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e0) && Intrinsics.e(this.rewardOfferIds, ((e0) obj).rewardOfferIds);
    }

    public final int hashCode() {
        return this.rewardOfferIds.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("RewardOffersRequest(rewardOfferIds=", ")", this.rewardOfferIds);
    }
}
