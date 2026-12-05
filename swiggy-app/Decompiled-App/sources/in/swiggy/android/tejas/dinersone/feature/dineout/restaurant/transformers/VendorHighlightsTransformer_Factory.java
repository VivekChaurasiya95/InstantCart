package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class VendorHighlightsTransformer_Factory implements e {
    private final e fontTransformerProvider;

    private VendorHighlightsTransformer_Factory(e eVar) {
        this.fontTransformerProvider = eVar;
    }

    public static VendorHighlightsTransformer_Factory create(e eVar) {
        return new VendorHighlightsTransformer_Factory(eVar);
    }

    public static VendorHighlightsTransformer newInstance(c cVar) {
        return new VendorHighlightsTransformer(cVar);
    }

    @Override // javax.inject.a
    public VendorHighlightsTransformer get() {
        return newInstance((c) this.fontTransformerProvider.get());
    }
}
