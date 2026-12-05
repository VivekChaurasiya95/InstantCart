package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButton;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "cornerRadius", "", "meta", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonMeta;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/Integer;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonMeta;)V", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getCornerRadius", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMeta", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonMeta;", "component1", "component2", "component3", "copy", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/Integer;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonMeta;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButton;", "equals", "", "other", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GenerateBillFloatingButton {
    private final Integer cornerRadius;
    private final GenerateBillFloatingButtonMeta meta;
    private final TextInfoV2 text;

    public GenerateBillFloatingButton(TextInfoV2 textInfoV2, Integer num, GenerateBillFloatingButtonMeta generateBillFloatingButtonMeta) {
        this.text = textInfoV2;
        this.cornerRadius = num;
        this.meta = generateBillFloatingButtonMeta;
    }

    public static /* synthetic */ GenerateBillFloatingButton copy$default(GenerateBillFloatingButton generateBillFloatingButton, TextInfoV2 textInfoV2, Integer num, GenerateBillFloatingButtonMeta generateBillFloatingButtonMeta, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = generateBillFloatingButton.text;
        }
        if ((i2 & 2) != 0) {
            num = generateBillFloatingButton.cornerRadius;
        }
        if ((i2 & 4) != 0) {
            generateBillFloatingButtonMeta = generateBillFloatingButton.meta;
        }
        return generateBillFloatingButton.copy(textInfoV2, num, generateBillFloatingButtonMeta);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GenerateBillFloatingButtonMeta getMeta() {
        return this.meta;
    }

    @NotNull
    public final GenerateBillFloatingButton copy(TextInfoV2 text, Integer cornerRadius, GenerateBillFloatingButtonMeta meta) {
        return new GenerateBillFloatingButton(text, cornerRadius, meta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenerateBillFloatingButton)) {
            return false;
        }
        GenerateBillFloatingButton generateBillFloatingButton = (GenerateBillFloatingButton) other;
        return Intrinsics.e(this.text, generateBillFloatingButton.text) && Intrinsics.e(this.cornerRadius, generateBillFloatingButton.cornerRadius) && Intrinsics.e(this.meta, generateBillFloatingButton.meta);
    }

    public final Integer getCornerRadius() {
        return this.cornerRadius;
    }

    public final GenerateBillFloatingButtonMeta getMeta() {
        return this.meta;
    }

    public final TextInfoV2 getText() {
        return this.text;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.text;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        Integer num = this.cornerRadius;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        GenerateBillFloatingButtonMeta generateBillFloatingButtonMeta = this.meta;
        return iHashCode2 + (generateBillFloatingButtonMeta != null ? generateBillFloatingButtonMeta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GenerateBillFloatingButton(text=" + this.text + ", cornerRadius=" + this.cornerRadius + ", meta=" + this.meta + ")";
    }
}
