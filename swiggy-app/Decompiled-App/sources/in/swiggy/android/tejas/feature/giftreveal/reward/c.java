package in.swiggy.android.tejas.feature.giftreveal.reward;

import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d {

    @NotNull
    private final IGiftRevealRewardApi iGiftRevealRewardApi;

    public c(IGiftRevealRewardApi iGiftRevealRewardApi) {
        this.iGiftRevealRewardApi = iGiftRevealRewardApi;
    }

    public final n a() {
        return r.d(r.INSTANCE, this.iGiftRevealRewardApi.giftReward(), null, null, null, null, null, 126);
    }
}
