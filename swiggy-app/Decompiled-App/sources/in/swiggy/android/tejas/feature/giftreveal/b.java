package in.swiggy.android.tejas.feature.giftreveal;

import in.swiggy.android.tejas.coroutineUtils.e;
import in.swiggy.android.tejas.feature.giftreveal.reward.c;
import in.swiggy.android.tejas.feature.giftreveal.reward.d;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e {

    @NotNull
    private final d giftRevealRewardRespository;

    public b(c cVar) {
        super(0);
        this.giftRevealRewardRespository = cVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        return ((c) this.giftRevealRewardRespository).a();
    }
}
