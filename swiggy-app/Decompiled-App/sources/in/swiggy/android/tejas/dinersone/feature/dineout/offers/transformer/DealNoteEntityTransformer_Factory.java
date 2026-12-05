package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class DealNoteEntityTransformer_Factory implements e {
    private final e dealNoteInfoTransformerProvider;

    private DealNoteEntityTransformer_Factory(e eVar) {
        this.dealNoteInfoTransformerProvider = eVar;
    }

    public static DealNoteEntityTransformer_Factory create(e eVar) {
        return new DealNoteEntityTransformer_Factory(eVar);
    }

    public static DealNoteEntityTransformer newInstance(c cVar) {
        return new DealNoteEntityTransformer(cVar);
    }

    @Override // javax.inject.a
    public DealNoteEntityTransformer get() {
        return newInstance((c) this.dealNoteInfoTransformerProvider.get());
    }
}
