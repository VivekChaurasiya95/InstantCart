package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jc\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00061"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillInputData;", "", ComposeSessionReplayConstants.CSS.PLACEHOLDER, "", "validation", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/ValidationData;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "callout", "billToPay", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillToPayData;", "type", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillInputTypeUi;", "header", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillInputHeaderData;", "containerStyle", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/ValidationData;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillToPayData;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillInputTypeUi;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillInputHeaderData;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;)V", "getPlaceholder", "()Ljava/lang/String;", "getValidation", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/ValidationData;", "getDescription", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getCallout", "getBillToPay", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillToPayData;", "getType", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillInputTypeUi;", "getHeader", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillInputHeaderData;", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BillInputData {
    private final BillToPayData billToPay;
    private final TextInfoV2 callout;
    private final ContainerStyleV2 containerStyle;
    private final TextInfoV2 description;
    private final BillInputHeaderData header;

    @NotNull
    private final String placeholder;

    @NotNull
    private final BillInputTypeUi type;

    @NotNull
    private final ValidationData validation;

    public /* synthetic */ BillInputData(String str, ValidationData validationData, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, BillToPayData billToPayData, BillInputTypeUi billInputTypeUi, BillInputHeaderData billInputHeaderData, ContainerStyleV2 containerStyleV2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, validationData, textInfoV2, textInfoV3, billToPayData, (i2 & 32) != 0 ? BillInputTypeUi.V1 : billInputTypeUi, (i2 & 64) != 0 ? null : billInputHeaderData, (i2 & 128) != 0 ? null : containerStyleV2);
    }

    public static /* synthetic */ BillInputData copy$default(BillInputData billInputData, String str, ValidationData validationData, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, BillToPayData billToPayData, BillInputTypeUi billInputTypeUi, BillInputHeaderData billInputHeaderData, ContainerStyleV2 containerStyleV2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = billInputData.placeholder;
        }
        if ((i2 & 2) != 0) {
            validationData = billInputData.validation;
        }
        if ((i2 & 4) != 0) {
            textInfoV2 = billInputData.description;
        }
        if ((i2 & 8) != 0) {
            textInfoV3 = billInputData.callout;
        }
        if ((i2 & 16) != 0) {
            billToPayData = billInputData.billToPay;
        }
        if ((i2 & 32) != 0) {
            billInputTypeUi = billInputData.type;
        }
        if ((i2 & 64) != 0) {
            billInputHeaderData = billInputData.header;
        }
        if ((i2 & 128) != 0) {
            containerStyleV2 = billInputData.containerStyle;
        }
        BillInputHeaderData billInputHeaderData2 = billInputHeaderData;
        ContainerStyleV2 containerStyleV3 = containerStyleV2;
        BillToPayData billToPayData2 = billToPayData;
        BillInputTypeUi billInputTypeUi2 = billInputTypeUi;
        return billInputData.copy(str, validationData, textInfoV2, textInfoV3, billToPayData2, billInputTypeUi2, billInputHeaderData2, containerStyleV3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ValidationData getValidation() {
        return this.validation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextInfoV2 getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextInfoV2 getCallout() {
        return this.callout;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BillToPayData getBillToPay() {
        return this.billToPay;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BillInputTypeUi getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BillInputHeaderData getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    @NotNull
    public final BillInputData copy(@NotNull String placeholder, @NotNull ValidationData validation, TextInfoV2 description, TextInfoV2 callout, BillToPayData billToPay, @NotNull BillInputTypeUi type, BillInputHeaderData header, ContainerStyleV2 containerStyle) {
        placeholder.getClass();
        validation.getClass();
        type.getClass();
        return new BillInputData(placeholder, validation, description, callout, billToPay, type, header, containerStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillInputData)) {
            return false;
        }
        BillInputData billInputData = (BillInputData) other;
        return Intrinsics.e(this.placeholder, billInputData.placeholder) && Intrinsics.e(this.validation, billInputData.validation) && Intrinsics.e(this.description, billInputData.description) && Intrinsics.e(this.callout, billInputData.callout) && Intrinsics.e(this.billToPay, billInputData.billToPay) && this.type == billInputData.type && Intrinsics.e(this.header, billInputData.header) && Intrinsics.e(this.containerStyle, billInputData.containerStyle);
    }

    public final BillToPayData getBillToPay() {
        return this.billToPay;
    }

    public final TextInfoV2 getCallout() {
        return this.callout;
    }

    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    public final TextInfoV2 getDescription() {
        return this.description;
    }

    public final BillInputHeaderData getHeader() {
        return this.header;
    }

    @NotNull
    public final String getPlaceholder() {
        return this.placeholder;
    }

    @NotNull
    public final BillInputTypeUi getType() {
        return this.type;
    }

    @NotNull
    public final ValidationData getValidation() {
        return this.validation;
    }

    public int hashCode() {
        int iHashCode = (this.validation.hashCode() + (this.placeholder.hashCode() * 31)) * 31;
        TextInfoV2 textInfoV2 = this.description;
        int iHashCode2 = (iHashCode + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.callout;
        int iHashCode3 = (iHashCode2 + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        BillToPayData billToPayData = this.billToPay;
        int iHashCode4 = (this.type.hashCode() + ((iHashCode3 + (billToPayData == null ? 0 : billToPayData.hashCode())) * 31)) * 31;
        BillInputHeaderData billInputHeaderData = this.header;
        int iHashCode5 = (iHashCode4 + (billInputHeaderData == null ? 0 : billInputHeaderData.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        return iHashCode5 + (containerStyleV2 != null ? containerStyleV2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BillInputData(placeholder=" + this.placeholder + ", validation=" + this.validation + ", description=" + this.description + ", callout=" + this.callout + ", billToPay=" + this.billToPay + ", type=" + this.type + ", header=" + this.header + ", containerStyle=" + this.containerStyle + ")";
    }

    public BillInputData(@NotNull String str, @NotNull ValidationData validationData, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, BillToPayData billToPayData, @NotNull BillInputTypeUi billInputTypeUi, BillInputHeaderData billInputHeaderData, ContainerStyleV2 containerStyleV2) {
        str.getClass();
        validationData.getClass();
        billInputTypeUi.getClass();
        this.placeholder = str;
        this.validation = validationData;
        this.description = textInfoV2;
        this.callout = textInfoV3;
        this.billToPay = billToPayData;
        this.type = billInputTypeUi;
        this.header = billInputHeaderData;
        this.containerStyle = containerStyleV2;
    }
}
