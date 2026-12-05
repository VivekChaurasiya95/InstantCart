package in.swiggy.android.tejas.feature.relevance;

import in.swiggy.android.dependencyconfig.d;
import io.reactivex.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements IRelevanceResultsAPI {

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    @NotNull
    private final IRelevanceAPI relevanceAPI;

    public c(IRelevanceAPI iRelevanceAPI, in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        this.relevanceAPI = iRelevanceAPI;
        this.appBuildDetails = aVar;
    }

    @Override // in.swiggy.android.tejas.feature.relevance.IRelevanceResultsAPI
    public final t getRelevantItems(String str, double d2, double d3, Object obj) {
        str.getClass();
        boolean zG = ((d) this.appBuildDetails).g();
        IRelevanceAPI iRelevanceAPI = this.relevanceAPI;
        return zG ? iRelevanceAPI.getRelevantItems(str, d2, d3, obj) : iRelevanceAPI.getRelevantJsonItems(str, d2, d3, obj);
    }
}
