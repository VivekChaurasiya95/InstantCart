package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class NBAWidgetV2Transformer_Factory implements e {
    private final e nbaWidgetV2ItemTransformerProvider;

    private NBAWidgetV2Transformer_Factory(e eVar) {
        this.nbaWidgetV2ItemTransformerProvider = eVar;
    }

    public static NBAWidgetV2Transformer_Factory create(e eVar) {
        return new NBAWidgetV2Transformer_Factory(eVar);
    }

    public static NBAWidgetV2Transformer newInstance(c cVar) {
        return new NBAWidgetV2Transformer(cVar);
    }

    @Override // javax.inject.a
    public NBAWidgetV2Transformer get() {
        return newInstance((c) this.nbaWidgetV2ItemTransformerProvider.get());
    }
}
