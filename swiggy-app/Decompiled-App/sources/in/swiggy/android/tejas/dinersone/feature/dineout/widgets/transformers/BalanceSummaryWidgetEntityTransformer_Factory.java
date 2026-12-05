package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class BalanceSummaryWidgetEntityTransformer_Factory implements e {
    private final e balanceSummaryWidgetTransformerProvider;

    private BalanceSummaryWidgetEntityTransformer_Factory(e eVar) {
        this.balanceSummaryWidgetTransformerProvider = eVar;
    }

    public static BalanceSummaryWidgetEntityTransformer_Factory create(e eVar) {
        return new BalanceSummaryWidgetEntityTransformer_Factory(eVar);
    }

    public static BalanceSummaryWidgetEntityTransformer newInstance(c cVar) {
        return new BalanceSummaryWidgetEntityTransformer(cVar);
    }

    @Override // javax.inject.a
    public BalanceSummaryWidgetEntityTransformer get() {
        return newInstance((c) this.balanceSummaryWidgetTransformerProvider.get());
    }
}
