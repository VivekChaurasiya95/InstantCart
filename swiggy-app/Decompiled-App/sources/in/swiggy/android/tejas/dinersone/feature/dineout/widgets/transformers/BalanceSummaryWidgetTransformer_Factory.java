package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.ContentBlockV2Transformer;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.g;

/* JADX INFO: loaded from: classes7.dex */
public final class BalanceSummaryWidgetTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e collapseConfigTransformerProvider;
    private final e contentBlockV2TransformerProvider;
    private final e textInfoV2TransformerProvider;

    private BalanceSummaryWidgetTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.textInfoV2TransformerProvider = eVar;
        this.contentBlockV2TransformerProvider = eVar2;
        this.collapseConfigTransformerProvider = eVar3;
        this.analyticsTransformerProvider = eVar4;
    }

    public static BalanceSummaryWidgetTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new BalanceSummaryWidgetTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static BalanceSummaryWidgetTransformer newInstance(c cVar, ContentBlockV2Transformer contentBlockV2Transformer, g gVar, c cVar2) {
        return new BalanceSummaryWidgetTransformer(cVar, contentBlockV2Transformer, gVar, cVar2);
    }

    @Override // javax.inject.a
    public BalanceSummaryWidgetTransformer get() {
        return newInstance((c) this.textInfoV2TransformerProvider.get(), (ContentBlockV2Transformer) this.contentBlockV2TransformerProvider.get(), (g) this.collapseConfigTransformerProvider.get(), (c) this.analyticsTransformerProvider.get());
    }
}
