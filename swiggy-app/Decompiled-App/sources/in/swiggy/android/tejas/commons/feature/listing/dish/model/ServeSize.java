package in.swiggy.android.tejas.commons.feature.listing.dish.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ServeSize;", "Ljava/io/Serializable;", "variantId", "", "variantGroupId", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "textStyle", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "textColor", "backgroundColor", "tailImageId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVariantId", "()Ljava/lang/String;", "getVariantGroupId", "getText", "getTextStyle", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "getTextColor", "getBackgroundColor", "getTailImageId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ServeSize implements Serializable {
    private final String backgroundColor;
    private final String tailImageId;
    private final String text;
    private final String textColor;
    private final LabelFont textStyle;
    private final String variantGroupId;
    private final String variantId;

    public ServeSize(String str, String str2, String str3, LabelFont labelFont, String str4, String str5, String str6) {
        this.variantId = str;
        this.variantGroupId = str2;
        this.text = str3;
        this.textStyle = labelFont;
        this.textColor = str4;
        this.backgroundColor = str5;
        this.tailImageId = str6;
    }

    public static /* synthetic */ ServeSize copy$default(ServeSize serveSize, String str, String str2, String str3, LabelFont labelFont, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = serveSize.variantId;
        }
        if ((i2 & 2) != 0) {
            str2 = serveSize.variantGroupId;
        }
        if ((i2 & 4) != 0) {
            str3 = serveSize.text;
        }
        if ((i2 & 8) != 0) {
            labelFont = serveSize.textStyle;
        }
        if ((i2 & 16) != 0) {
            str4 = serveSize.textColor;
        }
        if ((i2 & 32) != 0) {
            str5 = serveSize.backgroundColor;
        }
        if ((i2 & 64) != 0) {
            str6 = serveSize.tailImageId;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str3;
        return serveSize.copy(str, str2, str10, labelFont, str9, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVariantId() {
        return this.variantId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVariantGroupId() {
        return this.variantGroupId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LabelFont getTextStyle() {
        return this.textStyle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTailImageId() {
        return this.tailImageId;
    }

    @NotNull
    public final ServeSize copy(String variantId, String variantGroupId, String text, LabelFont textStyle, String textColor, String backgroundColor, String tailImageId) {
        return new ServeSize(variantId, variantGroupId, text, textStyle, textColor, backgroundColor, tailImageId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServeSize)) {
            return false;
        }
        ServeSize serveSize = (ServeSize) other;
        return Intrinsics.e(this.variantId, serveSize.variantId) && Intrinsics.e(this.variantGroupId, serveSize.variantGroupId) && Intrinsics.e(this.text, serveSize.text) && this.textStyle == serveSize.textStyle && Intrinsics.e(this.textColor, serveSize.textColor) && Intrinsics.e(this.backgroundColor, serveSize.backgroundColor) && Intrinsics.e(this.tailImageId, serveSize.tailImageId);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getTailImageId() {
        return this.tailImageId;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final LabelFont getTextStyle() {
        return this.textStyle;
    }

    public final String getVariantGroupId() {
        return this.variantGroupId;
    }

    public final String getVariantId() {
        return this.variantId;
    }

    public int hashCode() {
        String str = this.variantId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.variantGroupId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LabelFont labelFont = this.textStyle;
        int iHashCode4 = (iHashCode3 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        String str4 = this.textColor;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.backgroundColor;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.tailImageId;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.variantId;
        String str2 = this.variantGroupId;
        String str3 = this.text;
        LabelFont labelFont = this.textStyle;
        String str4 = this.textColor;
        String str5 = this.backgroundColor;
        String str6 = this.tailImageId;
        StringBuilder sbW = w.w("ServeSize(variantId=", str, ", variantGroupId=", str2, ", text=");
        sbW.append(str3);
        sbW.append(", textStyle=");
        sbW.append(labelFont);
        sbW.append(", textColor=");
        a.z(sbW, str4, ", backgroundColor=", str5, ", tailImageId=");
        return l.v(sbW, str6, ")");
    }

    public /* synthetic */ ServeSize(String str, String str2, String str3, LabelFont labelFont, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? null : labelFont, str4, str5, str6);
    }
}
