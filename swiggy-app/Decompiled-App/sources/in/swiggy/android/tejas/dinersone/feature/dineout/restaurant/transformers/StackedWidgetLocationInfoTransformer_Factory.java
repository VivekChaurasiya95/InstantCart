package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class StackedWidgetLocationInfoTransformer_Factory implements e {
    private final e cityTransformerProvider;

    private StackedWidgetLocationInfoTransformer_Factory(e eVar) {
        this.cityTransformerProvider = eVar;
    }

    public static StackedWidgetLocationInfoTransformer_Factory create(e eVar) {
        return new StackedWidgetLocationInfoTransformer_Factory(eVar);
    }

    public static StackedWidgetLocationInfoTransformer newInstance(c cVar) {
        return new StackedWidgetLocationInfoTransformer(cVar);
    }

    @Override // javax.inject.a
    public StackedWidgetLocationInfoTransformer get() {
        return newInstance((c) this.cityTransformerProvider.get());
    }
}
