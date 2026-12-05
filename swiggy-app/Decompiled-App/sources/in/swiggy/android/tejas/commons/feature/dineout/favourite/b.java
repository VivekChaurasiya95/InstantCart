package in.swiggy.android.tejas.commons.feature.dineout.favourite;

import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final IDineoutFavouriteApi favRepositoryApi;

    public b(IDineoutFavouriteApi iDineoutFavouriteApi) {
        this.favRepositoryApi = iDineoutFavouriteApi;
    }

    public final Object a(a aVar, d dVar) {
        return this.favRepositoryApi.callFavApi(aVar, dVar);
    }
}
