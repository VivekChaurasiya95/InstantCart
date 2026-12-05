package in.swiggy.android.tejas.feature.discovery.pageskeleton;

import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements IPageSkeletonResultAPI {

    @NotNull
    private final IPageSkeletonAPI api;

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    public c(IPageSkeletonAPI iPageSkeletonAPI, in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        this.api = iPageSkeletonAPI;
        this.appBuildDetails = aVar;
    }

    @Override // in.swiggy.android.tejas.feature.discovery.pageskeleton.IPageSkeletonResultAPI
    public final g getUnifiedPageSkeletonData(in.swiggy.android.tejas.feature.discovery.pageskeleton.model.b bVar) {
        bVar.getClass();
        boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
        IPageSkeletonAPI iPageSkeletonAPI = this.api;
        return zG ? iPageSkeletonAPI.getAggregatedPageSkeletonData(bVar.a(), bVar.b(), bVar.g(), bVar.e(), bVar.f(), bVar.c(), bVar.d()) : iPageSkeletonAPI.getAggregatedPageSkeletonDataJSON(bVar.a(), bVar.b(), bVar.g(), bVar.e(), bVar.f(), bVar.c(), bVar.d());
    }
}
