package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetStateDescription;", "", "leadingIcon", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;)V", "getLeadingIcon", "()Ljava/lang/String;", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GenerateBillWidgetStateDescription {
    private final String leadingIcon;
    private final TextInfoV2 text;

    public GenerateBillWidgetStateDescription(String str, TextInfoV2 textInfoV2) {
        this.leadingIcon = str;
        this.text = textInfoV2;
    }

    public static /* synthetic */ GenerateBillWidgetStateDescription copy$default(GenerateBillWidgetStateDescription generateBillWidgetStateDescription, String str, TextInfoV2 textInfoV2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = generateBillWidgetStateDescription.leadingIcon;
        }
        if ((i2 & 2) != 0) {
            textInfoV2 = generateBillWidgetStateDescription.text;
        }
        return generateBillWidgetStateDescription.copy(str, textInfoV2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLeadingIcon() {
        return this.leadingIcon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getText() {
        return this.text;
    }

    @NotNull
    public final GenerateBillWidgetStateDescription copy(String leadingIcon, TextInfoV2 text) {
        return new GenerateBillWidgetStateDescription(leadingIcon, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenerateBillWidgetStateDescription)) {
            return false;
        }
        GenerateBillWidgetStateDescription generateBillWidgetStateDescription = (GenerateBillWidgetStateDescription) other;
        return Intrinsics.e(this.leadingIcon, generateBillWidgetStateDescription.leadingIcon) && Intrinsics.e(this.text, generateBillWidgetStateDescription.text);
    }

    public final String getLeadingIcon() {
        return this.leadingIcon;
    }

    public final TextInfoV2 getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.leadingIcon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextInfoV2 textInfoV2 = this.text;
        return iHashCode + (textInfoV2 != null ? textInfoV2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GenerateBillWidgetStateDescription(leadingIcon=" + this.leadingIcon + ", text=" + this.text + ")";
    }
}
