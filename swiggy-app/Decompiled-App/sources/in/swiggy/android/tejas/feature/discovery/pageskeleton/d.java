package in.swiggy.android.tejas.feature.discovery.pageskeleton;

import in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.i;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final IPageSkeletonResultAPI api;

    @NotNull
    private final i exceptionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.a pageSkeletonTransformer;

    public d(c cVar, in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.a aVar, i iVar) {
        this.api = cVar;
        this.pageSkeletonTransformer = aVar;
        this.exceptionTransformer = iVar;
    }

    public final n a(in.swiggy.android.tejas.feature.discovery.pageskeleton.model.b bVar) {
        bVar.getClass();
        return r.d(r.INSTANCE, this.api.getUnifiedPageSkeletonData(bVar), null, this.pageSkeletonTransformer, null, this.exceptionTransformer, null, 86);
    }
}
