package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class OfferTimerTransformer_Factory implements e {
    private final e offerTimerContentTransformerProvider;

    private OfferTimerTransformer_Factory(e eVar) {
        this.offerTimerContentTransformerProvider = eVar;
    }

    public static OfferTimerTransformer_Factory create(e eVar) {
        return new OfferTimerTransformer_Factory(eVar);
    }

    public static OfferTimerTransformer newInstance(c cVar) {
        return new OfferTimerTransformer(cVar);
    }

    @Override // javax.inject.a
    public OfferTimerTransformer get() {
        return newInstance((c) this.offerTimerContentTransformerProvider.get());
    }
}
