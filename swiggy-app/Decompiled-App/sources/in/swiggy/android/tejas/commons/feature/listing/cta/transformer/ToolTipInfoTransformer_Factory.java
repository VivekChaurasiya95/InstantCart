package in.swiggy.android.tejas.commons.feature.listing.cta.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class ToolTipInfoTransformer_Factory implements e {
    private final e fontTransformerProvider;

    private ToolTipInfoTransformer_Factory(e eVar) {
        this.fontTransformerProvider = eVar;
    }

    public static ToolTipInfoTransformer_Factory create(e eVar) {
        return new ToolTipInfoTransformer_Factory(eVar);
    }

    public static ToolTipInfoTransformer newInstance(FontTransformer fontTransformer) {
        return new ToolTipInfoTransformer(fontTransformer);
    }

    @Override // javax.inject.a
    public ToolTipInfoTransformer get() {
        return newInstance((FontTransformer) this.fontTransformerProvider.get());
    }
}
