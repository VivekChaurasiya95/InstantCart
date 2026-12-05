package in.swiggy.android.tejas.feature.locationbased;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c featureDashAvailabilityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c featureSelectCollectionTransformer;

    public e(in.swiggy.android.tejas.feature.locationbased.dash.c cVar, in.swiggy.android.tejas.feature.locationbased.select.network.f fVar) {
        this.featureDashAvailabilityTransformer = cVar;
        this.featureSelectCollectionTransformer = fVar;
    }

    public final b a(in.swiggy.android.tejas.feature.locationbased.dash.b bVar) {
        return (b) this.featureDashAvailabilityTransformer.transform(bVar);
    }
}
