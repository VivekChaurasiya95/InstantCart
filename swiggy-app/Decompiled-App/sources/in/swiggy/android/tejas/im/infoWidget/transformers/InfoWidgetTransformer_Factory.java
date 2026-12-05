package in.swiggy.android.tejas.im.infoWidget.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class InfoWidgetTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e gradientTransformerProvider;

    private InfoWidgetTransformer_Factory(e eVar, e eVar2) {
        this.analyticsTransformerProvider = eVar;
        this.gradientTransformerProvider = eVar2;
    }

    public static InfoWidgetTransformer_Factory create(e eVar, e eVar2) {
        return new InfoWidgetTransformer_Factory(eVar, eVar2);
    }

    public static InfoWidgetTransformer newInstance(c cVar, c cVar2) {
        return new InfoWidgetTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public InfoWidgetTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get(), (c) this.gradientTransformerProvider.get());
    }
}
