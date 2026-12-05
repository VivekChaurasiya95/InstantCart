package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class PayBillInputEntityTransformer_Factory implements e {
    private final e billToPayTransformerProvider;
    private final e containerStyleV2TransformerProvider;
    private final e headerStylingTransformerProvider;
    private final e payBillInputValidationTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private PayBillInputEntityTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        this.textInfoV2TransformerProvider = eVar;
        this.payBillInputValidationTransformerProvider = eVar2;
        this.billToPayTransformerProvider = eVar3;
        this.containerStyleV2TransformerProvider = eVar4;
        this.headerStylingTransformerProvider = eVar5;
    }

    public static PayBillInputEntityTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        return new PayBillInputEntityTransformer_Factory(eVar, eVar2, eVar3, eVar4, eVar5);
    }

    public static PayBillInputEntityTransformer newInstance(g gVar, PayBillInputValidationTransformer payBillInputValidationTransformer, BillToPayTransformer billToPayTransformer, ContainerStyleV2Transformer containerStyleV2Transformer, c cVar) {
        return new PayBillInputEntityTransformer(gVar, payBillInputValidationTransformer, billToPayTransformer, containerStyleV2Transformer, cVar);
    }

    @Override // javax.inject.a
    public PayBillInputEntityTransformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get(), (PayBillInputValidationTransformer) this.payBillInputValidationTransformerProvider.get(), (BillToPayTransformer) this.billToPayTransformerProvider.get(), (ContainerStyleV2Transformer) this.containerStyleV2TransformerProvider.get(), (c) this.headerStylingTransformerProvider.get());
    }
}
