package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.model.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class TextBannerEntityTransformer_Factory implements e {
    private final e textBannerTransformerProvider;

    private TextBannerEntityTransformer_Factory(e eVar) {
        this.textBannerTransformerProvider = eVar;
    }

    public static TextBannerEntityTransformer_Factory create(e eVar) {
        return new TextBannerEntityTransformer_Factory(eVar);
    }

    public static TextBannerEntityTransformer newInstance(c cVar) {
        return new TextBannerEntityTransformer(cVar);
    }

    @Override // javax.inject.a
    public TextBannerEntityTransformer get() {
        return newInstance((c) this.textBannerTransformerProvider.get());
    }
}
