package in.swiggy.android.tejas.feature.referee.repository;

import in.swiggy.android.tejas.feature.referee.api.IGiftIntrigueApi;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements b {

    @NotNull
    private final IGiftIntrigueApi iGiftIntrigueApi;

    public a(IGiftIntrigueApi iGiftIntrigueApi) {
        this.iGiftIntrigueApi = iGiftIntrigueApi;
    }

    public final n a(in.swiggy.android.tejas.feature.referee.models.a aVar) {
        aVar.getClass();
        return r.d(r.INSTANCE, this.iGiftIntrigueApi.giftIntrigueApi(aVar), null, null, null, null, null, 126);
    }
}
