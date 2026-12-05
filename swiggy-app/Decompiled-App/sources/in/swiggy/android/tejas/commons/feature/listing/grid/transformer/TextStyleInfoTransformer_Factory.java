package in.swiggy.android.tejas.commons.feature.listing.grid.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class TextStyleInfoTransformer_Factory implements e {
    private final e fontTransformerProvider;

    private TextStyleInfoTransformer_Factory(e eVar) {
        this.fontTransformerProvider = eVar;
    }

    public static TextStyleInfoTransformer_Factory create(e eVar) {
        return new TextStyleInfoTransformer_Factory(eVar);
    }

    public static TextStyleInfoTransformer newInstance(c cVar) {
        return new TextStyleInfoTransformer(cVar);
    }

    @Override // javax.inject.a
    public TextStyleInfoTransformer get() {
        return newInstance((c) this.fontTransformerProvider.get());
    }
}
