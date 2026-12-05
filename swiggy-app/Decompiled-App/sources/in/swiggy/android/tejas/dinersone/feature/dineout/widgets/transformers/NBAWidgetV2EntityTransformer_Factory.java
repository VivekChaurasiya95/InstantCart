package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class NBAWidgetV2EntityTransformer_Factory implements e {
    private final e nbaWidgetV2TransformerProvider;

    private NBAWidgetV2EntityTransformer_Factory(e eVar) {
        this.nbaWidgetV2TransformerProvider = eVar;
    }

    public static NBAWidgetV2EntityTransformer_Factory create(e eVar) {
        return new NBAWidgetV2EntityTransformer_Factory(eVar);
    }

    public static NBAWidgetV2EntityTransformer newInstance(c cVar) {
        return new NBAWidgetV2EntityTransformer(cVar);
    }

    @Override // javax.inject.a
    public NBAWidgetV2EntityTransformer get() {
        return newInstance((c) this.nbaWidgetV2TransformerProvider.get());
    }
}
