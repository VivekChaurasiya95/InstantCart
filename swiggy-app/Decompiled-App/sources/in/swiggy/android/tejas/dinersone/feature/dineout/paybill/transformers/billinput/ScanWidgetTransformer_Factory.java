package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class ScanWidgetTransformer_Factory implements e {
    private final e accessInfoTransformerProvider;
    private final e analyticsTransformerProvider;
    private final e scanBoxTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private ScanWidgetTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.textInfoV2TransformerProvider = eVar;
        this.scanBoxTransformerProvider = eVar2;
        this.accessInfoTransformerProvider = eVar3;
        this.analyticsTransformerProvider = eVar4;
    }

    public static ScanWidgetTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new ScanWidgetTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static ScanWidgetTransformer newInstance(g gVar, ScanBoxTransformer scanBoxTransformer, AccessInfoTransformer accessInfoTransformer, c cVar) {
        return new ScanWidgetTransformer(gVar, scanBoxTransformer, accessInfoTransformer, cVar);
    }

    @Override // javax.inject.a
    public ScanWidgetTransformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get(), (ScanBoxTransformer) this.scanBoxTransformerProvider.get(), (AccessInfoTransformer) this.accessInfoTransformerProvider.get(), (c) this.analyticsTransformerProvider.get());
    }
}
