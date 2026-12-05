package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class NBALiteMediaDataTransformer_Factory implements e {
    private final e dimensionTransformerProvider;

    private NBALiteMediaDataTransformer_Factory(e eVar) {
        this.dimensionTransformerProvider = eVar;
    }

    public static NBALiteMediaDataTransformer_Factory create(e eVar) {
        return new NBALiteMediaDataTransformer_Factory(eVar);
    }

    public static NBALiteMediaDataTransformer newInstance(DimensionTransformer dimensionTransformer) {
        return new NBALiteMediaDataTransformer(dimensionTransformer);
    }

    @Override // javax.inject.a
    public NBALiteMediaDataTransformer get() {
        return newInstance((DimensionTransformer) this.dimensionTransformerProvider.get());
    }
}
