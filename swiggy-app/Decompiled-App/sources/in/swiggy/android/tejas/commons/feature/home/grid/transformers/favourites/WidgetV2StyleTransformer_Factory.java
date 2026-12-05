package in.swiggy.android.tejas.commons.feature.home.grid.transformers.favourites;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class WidgetV2StyleTransformer_Factory implements e {
    private final e dimensionTransformerProvider;

    private WidgetV2StyleTransformer_Factory(e eVar) {
        this.dimensionTransformerProvider = eVar;
    }

    public static WidgetV2StyleTransformer_Factory create(e eVar) {
        return new WidgetV2StyleTransformer_Factory(eVar);
    }

    public static WidgetV2StyleTransformer newInstance(c cVar) {
        return new WidgetV2StyleTransformer(cVar);
    }

    @Override // javax.inject.a
    public WidgetV2StyleTransformer get() {
        return newInstance((c) this.dimensionTransformerProvider.get());
    }
}
