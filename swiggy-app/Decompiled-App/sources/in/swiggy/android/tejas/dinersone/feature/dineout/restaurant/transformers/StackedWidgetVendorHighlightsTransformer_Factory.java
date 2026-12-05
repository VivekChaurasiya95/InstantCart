package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class StackedWidgetVendorHighlightsTransformer_Factory implements e {
    private final e fontTransformerProvider;

    private StackedWidgetVendorHighlightsTransformer_Factory(e eVar) {
        this.fontTransformerProvider = eVar;
    }

    public static StackedWidgetVendorHighlightsTransformer_Factory create(e eVar) {
        return new StackedWidgetVendorHighlightsTransformer_Factory(eVar);
    }

    public static StackedWidgetVendorHighlightsTransformer newInstance(c cVar) {
        return new StackedWidgetVendorHighlightsTransformer(cVar);
    }

    @Override // javax.inject.a
    public StackedWidgetVendorHighlightsTransformer get() {
        return newInstance((c) this.fontTransformerProvider.get());
    }
}
