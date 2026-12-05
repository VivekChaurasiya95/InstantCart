package in.swiggy.android.tejas.commons.feature.home.transformers.config.splash;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class TextInfoTransformer_Factory implements e {
    private final e fontTransformerProvider;

    private TextInfoTransformer_Factory(e eVar) {
        this.fontTransformerProvider = eVar;
    }

    public static TextInfoTransformer_Factory create(e eVar) {
        return new TextInfoTransformer_Factory(eVar);
    }

    public static TextInfoTransformer newInstance(c cVar) {
        return new TextInfoTransformer(cVar);
    }

    @Override // javax.inject.a
    public TextInfoTransformer get() {
        return newInstance((c) this.fontTransformerProvider.get());
    }
}
