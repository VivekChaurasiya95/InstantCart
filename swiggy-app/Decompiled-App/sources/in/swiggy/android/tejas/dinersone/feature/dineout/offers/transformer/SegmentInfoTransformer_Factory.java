package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class SegmentInfoTransformer_Factory implements e {
    private final e analyticsTransformerProvider;

    private SegmentInfoTransformer_Factory(e eVar) {
        this.analyticsTransformerProvider = eVar;
    }

    public static SegmentInfoTransformer_Factory create(e eVar) {
        return new SegmentInfoTransformer_Factory(eVar);
    }

    public static SegmentInfoTransformer newInstance(c cVar) {
        return new SegmentInfoTransformer(cVar);
    }

    @Override // javax.inject.a
    public SegmentInfoTransformer get() {
        return newInstance((c) this.analyticsTransformerProvider.get());
    }
}
