package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class NBAV2WidgetsTransformer_Factory implements e {
    private final e nbaWidgetV2ItemTransformerProvider;

    private NBAV2WidgetsTransformer_Factory(e eVar) {
        this.nbaWidgetV2ItemTransformerProvider = eVar;
    }

    public static NBAV2WidgetsTransformer_Factory create(e eVar) {
        return new NBAV2WidgetsTransformer_Factory(eVar);
    }

    public static NBAV2WidgetsTransformer newInstance(c cVar) {
        return new NBAV2WidgetsTransformer(cVar);
    }

    @Override // javax.inject.a
    public NBAV2WidgetsTransformer get() {
        return newInstance((c) this.nbaWidgetV2ItemTransformerProvider.get());
    }
}
