package in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.home.transformers.pageconfig.floatywidget.FloatyWidgetPositionTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class MediaTransformer_Factory implements e {
    private final e dimensionTransformerProvider;
    private final e floatyWidgetPositionTransformerProvider;
    private final e videoCardTransformerProvider;

    private MediaTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.videoCardTransformerProvider = eVar;
        this.floatyWidgetPositionTransformerProvider = eVar2;
        this.dimensionTransformerProvider = eVar3;
    }

    public static MediaTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new MediaTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static MediaTransformer newInstance(c cVar, FloatyWidgetPositionTransformer floatyWidgetPositionTransformer, DimensionTransformer dimensionTransformer) {
        return new MediaTransformer(cVar, floatyWidgetPositionTransformer, dimensionTransformer);
    }

    @Override // javax.inject.a
    public MediaTransformer get() {
        return newInstance((c) this.videoCardTransformerProvider.get(), (FloatyWidgetPositionTransformer) this.floatyWidgetPositionTransformerProvider.get(), (DimensionTransformer) this.dimensionTransformerProvider.get());
    }
}
