package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class BadgeDataTransformer_Factory implements e {
    private final e textInfoV2TransformerProvider;
    private final e timerTransformerProvider;

    private BadgeDataTransformer_Factory(e eVar, e eVar2) {
        this.textInfoV2TransformerProvider = eVar;
        this.timerTransformerProvider = eVar2;
    }

    public static BadgeDataTransformer_Factory create(e eVar, e eVar2) {
        return new BadgeDataTransformer_Factory(eVar, eVar2);
    }

    public static BadgeDataTransformer newInstance(g gVar, c cVar) {
        return new BadgeDataTransformer(gVar, cVar);
    }

    @Override // javax.inject.a
    public BadgeDataTransformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get(), (c) this.timerTransformerProvider.get());
    }
}
