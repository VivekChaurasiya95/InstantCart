package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.feature.home.transformers.config.splash.TextInfoTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridThemeTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class DealNoteInfoTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e gridThemeTransformerProvider;
    private final e textInfoTransformerProvider;

    private DealNoteInfoTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.gridThemeTransformerProvider = eVar;
        this.textInfoTransformerProvider = eVar2;
        this.analyticsTransformerProvider = eVar3;
    }

    public static DealNoteInfoTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new DealNoteInfoTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static DealNoteInfoTransformer newInstance(GridThemeTransformer gridThemeTransformer, TextInfoTransformer textInfoTransformer, c cVar) {
        return new DealNoteInfoTransformer(gridThemeTransformer, textInfoTransformer, cVar);
    }

    @Override // javax.inject.a
    public DealNoteInfoTransformer get() {
        return newInstance((GridThemeTransformer) this.gridThemeTransformerProvider.get(), (TextInfoTransformer) this.textInfoTransformerProvider.get(), (c) this.analyticsTransformerProvider.get());
    }
}
