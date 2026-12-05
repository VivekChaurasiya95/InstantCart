package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class TextInfoWidgetEntityTransformer_Factory implements e {
    private final e scrollAnchorTransformerProvider;
    private final e textInfoWidgetTransformerProvider;

    private TextInfoWidgetEntityTransformer_Factory(e eVar, e eVar2) {
        this.textInfoWidgetTransformerProvider = eVar;
        this.scrollAnchorTransformerProvider = eVar2;
    }

    public static TextInfoWidgetEntityTransformer_Factory create(e eVar, e eVar2) {
        return new TextInfoWidgetEntityTransformer_Factory(eVar, eVar2);
    }

    public static TextInfoWidgetEntityTransformer newInstance(c cVar, ScrollAnchorTransformer scrollAnchorTransformer) {
        return new TextInfoWidgetEntityTransformer(cVar, scrollAnchorTransformer);
    }

    @Override // javax.inject.a
    public TextInfoWidgetEntityTransformer get() {
        return newInstance((c) this.textInfoWidgetTransformerProvider.get(), (ScrollAnchorTransformer) this.scrollAnchorTransformerProvider.get());
    }
}
