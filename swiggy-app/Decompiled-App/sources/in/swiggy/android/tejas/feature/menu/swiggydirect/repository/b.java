package in.swiggy.android.tejas.feature.menu.swiggydirect.repository;

import in.swiggy.android.tejas.feature.menu.swiggydirect.api.IBrandApi;
import in.swiggy.android.tejas.feature.menu.swiggydirect.error.c;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements a {

    @NotNull
    private final IBrandApi brandAPI;

    @NotNull
    private final in.swiggy.android.tejas.feature.menu.swiggydirect.error.a errorChecker;

    @NotNull
    private final in.swiggy.android.tejas.feature.menu.swiggydirect.error.b errorTransformer;

    @NotNull
    private final c exceptionTransformer;

    public b(IBrandApi iBrandApi, in.swiggy.android.tejas.feature.menu.swiggydirect.error.a aVar, in.swiggy.android.tejas.feature.menu.swiggydirect.error.b bVar, c cVar) {
        this.brandAPI = iBrandApi;
        this.errorChecker = aVar;
        this.errorTransformer = bVar;
        this.exceptionTransformer = cVar;
    }

    public final n a(String str, String str2) {
        return r.d(r.INSTANCE, this.brandAPI.getRestaurantID(str, str2), this.errorChecker, null, this.errorTransformer, this.exceptionTransformer, null, 74);
    }
}
