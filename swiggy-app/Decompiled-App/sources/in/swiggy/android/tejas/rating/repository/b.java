package in.swiggy.android.tejas.rating.repository;

import in.swiggy.android.tejas.r;
import in.swiggy.android.tejas.rating.IRatingApi;
import in.swiggy.android.tejas.rating.f;
import in.swiggy.android.tejas.rating.g;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements a {

    @NotNull
    private final IRatingApi ratingApi;

    @NotNull
    private final f ratingMetaTransformer;

    public b(IRatingApi iRatingApi, f fVar) {
        this.ratingApi = iRatingApi;
        this.ratingMetaTransformer = fVar;
    }

    public final n a(g gVar) {
        gVar.getClass();
        return r.d(r.INSTANCE, this.ratingApi.getReviewsMeta(gVar), null, this.ratingMetaTransformer, null, null, null, 118);
    }
}
