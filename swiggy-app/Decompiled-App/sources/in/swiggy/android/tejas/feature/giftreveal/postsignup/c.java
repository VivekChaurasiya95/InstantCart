package in.swiggy.android.tejas.feature.giftreveal.postsignup;

import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d {

    @NotNull
    private final IGiftRevealPostSignupApi iGiftRevealPostSignupApi;

    public c(IGiftRevealPostSignupApi iGiftRevealPostSignupApi) {
        this.iGiftRevealPostSignupApi = iGiftRevealPostSignupApi;
    }

    public final n a(double d2, double d3) {
        return r.d(r.INSTANCE, this.iGiftRevealPostSignupApi.giftPostSignUp(d2, d3), null, null, null, null, null, 126);
    }
}
