package in.swiggy.android.tejas.feature.menu;

import in.swiggy.android.tejas.oldapi.network.requests.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final IFavouriteAPI favouriteApi;

    public b(IFavouriteAPI iFavouriteAPI) {
        this.favouriteApi = iFavouriteAPI;
    }

    public final Object a(o oVar, kotlin.coroutines.d dVar) {
        return this.favouriteApi.markFavourite(oVar, dVar);
    }
}
