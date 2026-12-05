package in.swiggy.android.tejas.oldapi.models.order;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\b\u0018\u0000 42\u00020\u0001:\u0001\rR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u0004\u001a\u0004\b-\u0010\u0006R\u001c\u0010.\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\u0004\u001a\u0004\b/\u0010\u0006R\u001c\u00100\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010\u0004\u001a\u0004\b1\u0010\u0006R\"\u00102\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0014\u001a\u0004\b2\u0010\u0016\"\u0004\b3\u0010\u0018¨\u00065"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/order/t;", "", "", "type", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", PayU3DS2Constants.KEY, "c", "setKey", "displayText", "a", "setDisplayText", "value", "f", "setValue", "", "hierarchy", "I", "getHierarchy", "()I", "setHierarchy", "(I)V", FirebaseAnalytics.Param.CURRENCY, "getCurrency", "setCurrency", "", "isNegative", "Z", "g", "()Z", "setNegative", "(Z)V", "intermediateText", "b", "Lin/swiggy/android/tejas/oldapi/models/order/r;", "meta", "Lin/swiggy/android/tejas/oldapi/models/order/r;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/oldapi/models/order/r;", "setMeta", "(Lin/swiggy/android/tejas/oldapi/models/order/r;)V", "infoText", "getInfoText", "icon", "getIcon", "discount_message", "getDiscount_message", "isCollapsible", "setCollapsible", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class t {

    @NotNull
    public static final String TYPE_BLOCK = "block";

    @NotNull
    public static final String TYPE_DISPLAY = "display";

    @NotNull
    public static final String TYPE_SEPARATOR = "separator";

    @NotNull
    public static final String TYPE_SEPARATOR_KEY = "line_separator";

    @NotNull
    public static final String TYPE_SUMMARY = "summary";

    @SerializedName("type")
    private String type = null;

    @SerializedName(PayU3DS2Constants.KEY)
    private String key = null;

    @SerializedName(alternate = {"displayText"}, value = "display_text")
    private String displayText = null;

    @SerializedName("value")
    private String value = null;

    @SerializedName("hierarchy")
    private int hierarchy = 0;

    @SerializedName(FirebaseAnalytics.Param.CURRENCY)
    private String currency = null;

    @SerializedName(alternate = {"isNegative"}, value = "is_negative")
    private boolean isNegative = false;

    @SerializedName("intermediateText")
    private final String intermediateText = null;

    @SerializedName("meta")
    private r meta = null;

    @SerializedName(alternate = {"infoText"}, value = "info_text")
    private final String infoText = null;

    @SerializedName("icon")
    private final String icon = null;

    @SerializedName(alternate = {"discountMessage"}, value = "discount_message")
    private final String discount_message = null;

    @SerializedName(alternate = {"isCollapsible"}, value = "is_collapsible")
    private int isCollapsible = 0;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDisplayText() {
        return this.displayText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getIntermediateText() {
        return this.intermediateText;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final r getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.e(this.type, tVar.type) && Intrinsics.e(this.key, tVar.key) && Intrinsics.e(this.displayText, tVar.displayText) && Intrinsics.e(this.value, tVar.value) && this.hierarchy == tVar.hierarchy && Intrinsics.e(this.currency, tVar.currency) && this.isNegative == tVar.isNegative && Intrinsics.e(this.intermediateText, tVar.intermediateText) && Intrinsics.e(this.meta, tVar.meta) && Intrinsics.e(this.infoText, tVar.infoText) && Intrinsics.e(this.icon, tVar.icon) && Intrinsics.e(this.discount_message, tVar.discount_message) && this.isCollapsible == tVar.isCollapsible;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsNegative() {
        return this.isNegative;
    }

    public final int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.key;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.displayText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.value;
        int iB = androidx.camera.camera2.internal.l.b(this.hierarchy, (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.currency;
        int iC = w.c((iB + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.isNegative);
        String str6 = this.intermediateText;
        int iHashCode4 = (iC + (str6 == null ? 0 : str6.hashCode())) * 31;
        r rVar = this.meta;
        int iHashCode5 = (iHashCode4 + (rVar == null ? 0 : rVar.hashCode())) * 31;
        String str7 = this.infoText;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.icon;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.discount_message;
        return Integer.hashCode(this.isCollapsible) + ((iHashCode7 + (str9 != null ? str9.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.type;
        String str2 = this.key;
        String str3 = this.displayText;
        String str4 = this.value;
        int i2 = this.hierarchy;
        String str5 = this.currency;
        boolean z = this.isNegative;
        String str6 = this.intermediateText;
        r rVar = this.meta;
        String str7 = this.infoText;
        String str8 = this.icon;
        String str9 = this.discount_message;
        int i3 = this.isCollapsible;
        StringBuilder sbW = w.w("RenderingDetails(type=", str, ", key=", str2, ", displayText=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", value=", str4, ", hierarchy=");
        androidx.compose.ui.unit.a.x(sbW, i2, ", currency=", str5, ", isNegative=");
        androidx.compose.ui.unit.a.B(sbW, z, ", intermediateText=", str6, ", meta=");
        sbW.append(rVar);
        sbW.append(", infoText=");
        sbW.append(str7);
        sbW.append(", icon=");
        androidx.compose.ui.unit.a.z(sbW, str8, ", discount_message=", str9, ", isCollapsible=");
        return androidx.camera.camera2.internal.l.r(sbW, i3, ")");
    }
}
