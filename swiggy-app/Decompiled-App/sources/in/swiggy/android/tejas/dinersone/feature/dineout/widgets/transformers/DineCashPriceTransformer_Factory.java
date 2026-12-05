package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class DineCashPriceTransformer_Factory implements e {
    private final e textInfoV2TransformerProvider;

    private DineCashPriceTransformer_Factory(e eVar) {
        this.textInfoV2TransformerProvider = eVar;
    }

    public static DineCashPriceTransformer_Factory create(e eVar) {
        return new DineCashPriceTransformer_Factory(eVar);
    }

    public static DineCashPriceTransformer newInstance(g gVar) {
        return new DineCashPriceTransformer(gVar);
    }

    @Override // javax.inject.a
    public DineCashPriceTransformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get());
    }
}
