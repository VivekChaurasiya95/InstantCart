package in.swiggy.android.tejas.feature.referee.repository;

import in.swiggy.android.tejas.feature.referee.api.IGiftRevealApi;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d {

    @NotNull
    private final IGiftRevealApi iGiftRevealApi;

    public c(IGiftRevealApi iGiftRevealApi) {
        this.iGiftRevealApi = iGiftRevealApi;
    }

    public final n a(in.swiggy.android.tejas.feature.referee.models.a aVar) {
        aVar.getClass();
        return r.d(r.INSTANCE, this.iGiftRevealApi.revealOffer(aVar), null, null, null, null, null, 126);
    }
}
