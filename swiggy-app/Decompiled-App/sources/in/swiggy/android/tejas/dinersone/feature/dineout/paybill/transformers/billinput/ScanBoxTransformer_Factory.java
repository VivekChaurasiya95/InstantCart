package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class ScanBoxTransformer_Factory implements e {
    private final e accessInfoTransformerProvider;
    private final e containerStyleV2TransformerProvider;

    private ScanBoxTransformer_Factory(e eVar, e eVar2) {
        this.containerStyleV2TransformerProvider = eVar;
        this.accessInfoTransformerProvider = eVar2;
    }

    public static ScanBoxTransformer_Factory create(e eVar, e eVar2) {
        return new ScanBoxTransformer_Factory(eVar, eVar2);
    }

    public static ScanBoxTransformer newInstance(c cVar, AccessInfoTransformer accessInfoTransformer) {
        return new ScanBoxTransformer(cVar, accessInfoTransformer);
    }

    @Override // javax.inject.a
    public ScanBoxTransformer get() {
        return newInstance((c) this.containerStyleV2TransformerProvider.get(), (AccessInfoTransformer) this.accessInfoTransformerProvider.get());
    }
}
