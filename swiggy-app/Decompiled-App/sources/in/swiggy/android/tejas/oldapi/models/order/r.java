package in.swiggy.android.tejas.oldapi.models.order;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R$\u0010'\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R$\u0010*\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u000e\u001a\u0004\b+\u0010\u0010\"\u0004\b,\u0010\u0012R$\u0010-\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u000e\u001a\u0004\b.\u0010\u0010\"\u0004\b/\u0010\u0012R$\u00100\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0018\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001c¨\u00063"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/order/r;", "", "", "paddingTop", "I", "i", "()I", "setPaddingTop", "(I)V", "paddingBottom", "h", "setPaddingBottom", "", "backgroundColor", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setBackgroundColor", "(Ljava/lang/String;)V", "fontType", "c", "setFontType", "", "fullBleed", "Ljava/lang/Boolean;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/Boolean;", "setFullBleed", "(Ljava/lang/Boolean;)V", "Lin/swiggy/android/tejas/oldapi/models/order/s;", "value", "Lin/swiggy/android/tejas/oldapi/models/order/s;", "j", "()Lin/swiggy/android/tejas/oldapi/models/order/s;", "setValue", "(Lin/swiggy/android/tejas/oldapi/models/order/s;)V", "intermediateText", "e", "setIntermediateText", "displayText", "b", "setDisplayText", "valueTextColor", "k", "setValueTextColor", "intermediateTextColor", "f", "setIntermediateTextColor", "intermediateTextStriked", "g", "setIntermediateTextStriked", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class r {

    @SerializedName("paddingTop")
    private int paddingTop = 0;

    @SerializedName("paddingBottom")
    private int paddingBottom = 0;

    @SerializedName("backgroundColor")
    private String backgroundColor = null;

    @SerializedName(alternate = {"fontType"}, value = "font_type")
    private String fontType = null;

    @SerializedName("fullBleed")
    private Boolean fullBleed = null;

    @SerializedName("value")
    private s value = null;

    @SerializedName("intermediateText")
    private s intermediateText = null;

    @SerializedName(alternate = {"displayText"}, value = "display_text")
    private s displayText = null;

    @SerializedName("valueTextColor")
    private String valueTextColor = null;

    @SerializedName("intermediateTextColor")
    private String intermediateTextColor = null;

    @SerializedName("intermediateTextStriked")
    private Boolean intermediateTextStriked = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final s getDisplayText() {
        return this.displayText;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFontType() {
        return this.fontType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getFullBleed() {
        return this.fullBleed;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final s getIntermediateText() {
        return this.intermediateText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.paddingTop == rVar.paddingTop && this.paddingBottom == rVar.paddingBottom && Intrinsics.e(this.backgroundColor, rVar.backgroundColor) && Intrinsics.e(this.fontType, rVar.fontType) && Intrinsics.e(this.fullBleed, rVar.fullBleed) && Intrinsics.e(this.value, rVar.value) && Intrinsics.e(this.intermediateText, rVar.intermediateText) && Intrinsics.e(this.displayText, rVar.displayText) && Intrinsics.e(this.valueTextColor, rVar.valueTextColor) && Intrinsics.e(this.intermediateTextColor, rVar.intermediateTextColor) && Intrinsics.e(this.intermediateTextStriked, rVar.intermediateTextStriked);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getIntermediateTextColor() {
        return this.intermediateTextColor;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getIntermediateTextStriked() {
        return this.intermediateTextStriked;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getPaddingBottom() {
        return this.paddingBottom;
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.paddingBottom, Integer.hashCode(this.paddingTop) * 31, 31);
        String str = this.backgroundColor;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fontType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.fullBleed;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        s sVar = this.value;
        int iHashCode4 = (iHashCode3 + (sVar == null ? 0 : sVar.hashCode())) * 31;
        s sVar2 = this.intermediateText;
        int iHashCode5 = (iHashCode4 + (sVar2 == null ? 0 : sVar2.hashCode())) * 31;
        s sVar3 = this.displayText;
        int iHashCode6 = (iHashCode5 + (sVar3 == null ? 0 : sVar3.hashCode())) * 31;
        String str3 = this.valueTextColor;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.intermediateTextColor;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool2 = this.intermediateTextStriked;
        return iHashCode8 + (bool2 != null ? bool2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getPaddingTop() {
        return this.paddingTop;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final s getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getValueTextColor() {
        return this.valueTextColor;
    }

    public final String toString() {
        int i2 = this.paddingTop;
        int i3 = this.paddingBottom;
        String str = this.backgroundColor;
        String str2 = this.fontType;
        Boolean bool = this.fullBleed;
        s sVar = this.value;
        s sVar2 = this.intermediateText;
        s sVar3 = this.displayText;
        String str3 = this.valueTextColor;
        String str4 = this.intermediateTextColor;
        Boolean bool2 = this.intermediateTextStriked;
        StringBuilder sbU = w.u("RdMetaData(paddingTop=", ", paddingBottom=", i2, i3, ", backgroundColor=");
        androidx.compose.ui.unit.a.z(sbU, str, ", fontType=", str2, ", fullBleed=");
        sbU.append(bool);
        sbU.append(", value=");
        sbU.append(sVar);
        sbU.append(", intermediateText=");
        sbU.append(sVar2);
        sbU.append(", displayText=");
        sbU.append(sVar3);
        sbU.append(", valueTextColor=");
        androidx.compose.ui.unit.a.z(sbU, str3, ", intermediateTextColor=", str4, ", intermediateTextStriked=");
        return com.appsflyer.internal.k.j(sbU, bool2, ")");
    }
}
