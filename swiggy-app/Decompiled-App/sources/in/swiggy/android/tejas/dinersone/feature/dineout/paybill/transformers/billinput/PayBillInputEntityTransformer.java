package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput;

import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.BillInput;
import com.swiggy.presentation.dinersone.v1.BillInputType;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput.BillInputData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput.BillInputEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput.BillInputHeaderData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput.BillInputTypeUi;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput.BillToPayData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput.ValidationData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B=\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u0012*\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001c¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/PayBillInputEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/BillInput;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillInputEntity;", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/PayBillInputValidationTransformer;", "payBillInputValidationTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/BillToPayTransformer;", "billToPayTransformer", "Lin/swiggy/android/tejas/commons/events/grid/transformers/ContainerStyleV2Transformer;", "containerStyleV2Transformer", "Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;", "headerStylingTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/PayBillInputValidationTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/BillToPayTransformer;Lin/swiggy/android/tejas/commons/events/grid/transformers/ContainerStyleV2Transformer;Lin/swiggy/android/tejas/commons/transformers/c;)V", "Lcom/swiggy/presentation/dinersone/v1/BillInputType;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillInputTypeUi;", "toUi", "(Lcom/swiggy/presentation/dinersone/v1/BillInputType;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillInputTypeUi;", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/BillInput;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillInputEntity;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/PayBillInputValidationTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/BillToPayTransformer;", "Lin/swiggy/android/tejas/commons/events/grid/transformers/ContainerStyleV2Transformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PayBillInputEntityTransformer implements c {

    @NotNull
    private final BillToPayTransformer billToPayTransformer;

    @NotNull
    private final ContainerStyleV2Transformer containerStyleV2Transformer;

    @NotNull
    private final c headerStylingTransformer;

    @NotNull
    private final PayBillInputValidationTransformer payBillInputValidationTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public PayBillInputEntityTransformer(@NotNull g gVar, @NotNull PayBillInputValidationTransformer payBillInputValidationTransformer, @NotNull BillToPayTransformer billToPayTransformer, @NotNull ContainerStyleV2Transformer containerStyleV2Transformer, @NotNull c cVar) {
        gVar.getClass();
        payBillInputValidationTransformer.getClass();
        billToPayTransformer.getClass();
        containerStyleV2Transformer.getClass();
        cVar.getClass();
        this.textInfoV2Transformer = gVar;
        this.payBillInputValidationTransformer = payBillInputValidationTransformer;
        this.billToPayTransformer = billToPayTransformer;
        this.containerStyleV2Transformer = containerStyleV2Transformer;
        this.headerStylingTransformer = cVar;
    }

    private final BillInputTypeUi toUi(BillInputType billInputType) {
        if (Intrinsics.e(billInputType, BillInputType.BILL_INPUT_TYPE_V2.INSTANCE)) {
            return BillInputTypeUi.V2;
        }
        return Intrinsics.e(billInputType, BillInputType.BILL_INPUT_TYPE_V1.INSTANCE) ? BillInputTypeUi.V1 : BillInputTypeUi.Invalid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public BillInputEntity transform(@NotNull BillInput t) {
        BillInputHeaderData billInputHeaderData;
        t.getClass();
        if (Intrinsics.e(t, new BillInput(null, 0 == true ? 1 : 0, null, null, null, null, null, null, null, 511, null))) {
            return null;
        }
        String placeholder = t.getPlaceholder();
        PayBillInputValidationTransformer payBillInputValidationTransformer = this.payBillInputValidationTransformer;
        BillInput.Validation validation = t.getValidation();
        if (validation == null) {
            validation = new BillInput.Validation(0, 0, null, null, null, 31, null);
        }
        ValidationData validationDataTransform = payBillInputValidationTransformer.transform(validation);
        g gVar = this.textInfoV2Transformer;
        TextInfo description = t.getDescription();
        if (description == null) {
            description = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(description);
        g gVar2 = this.textInfoV2Transformer;
        TextInfo callout = t.getCallout();
        if (callout == null) {
            callout = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform2 = gVar2.transform(callout);
        BillToPayTransformer billToPayTransformer = this.billToPayTransformer;
        BillInput.Bill bill = t.getBill();
        if (bill == null) {
            bill = new BillInput.Bill(0, false, null, 7, null);
        }
        BillToPayData billToPayDataTransform = billToPayTransformer.transform(bill);
        BillInputTypeUi ui = toUi(t.getType());
        Header header_ = t.getHeader_();
        if (header_ != null) {
            String title = header_.getTitle();
            if (StringsKt.T(title)) {
                title = null;
            }
            String subtitle = header_.getSubtitle();
            if (StringsKt.T(subtitle)) {
                subtitle = null;
            }
            c cVar = this.headerStylingTransformer;
            Header.HeaderStyle header_styling = header_.getHeader_styling();
            if (header_styling == null) {
                header_styling = new Header.HeaderStyle(null, 0, 0, null, null, null, 0, null, false, null, null, null, null, null, 16383, null);
            }
            billInputHeaderData = new BillInputHeaderData(title, subtitle, (HeaderStyling) cVar.transform(header_styling));
        } else {
            billInputHeaderData = null;
        }
        ContainerStyle container_style = t.getContainer_style();
        return new BillInputEntity(new BillInputData(placeholder, validationDataTransform, textInfoV2Transform, textInfoV2Transform2, billToPayDataTransform, ui, billInputHeaderData, container_style != null ? this.containerStyleV2Transformer.transform(container_style) : null));
    }
}
