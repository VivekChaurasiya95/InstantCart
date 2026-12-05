package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/OfferDetails;", "", "offerLogo", "", "gradientStyle", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GradientStyle;", "offerText", "oneExclusiveLogo", "offerTextColor", "offerRightText", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GradientStyle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/TextInfoV2;)V", "getOfferLogo", "()Ljava/lang/String;", "getGradientStyle", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GradientStyle;", "getOfferText", "getOneExclusiveLogo", "getOfferTextColor", "getOfferRightText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OfferDetails {

    @NotNull
    private final GradientStyle gradientStyle;

    @NotNull
    private final String offerLogo;
    private final TextInfoV2 offerRightText;

    @NotNull
    private final String offerText;

    @NotNull
    private final String offerTextColor;
    private final String oneExclusiveLogo;

    public OfferDetails(@NotNull String str, @NotNull GradientStyle gradientStyle, @NotNull String str2, String str3, @NotNull String str4, TextInfoV2 textInfoV2) {
        str.getClass();
        gradientStyle.getClass();
        str2.getClass();
        str4.getClass();
        this.offerLogo = str;
        this.gradientStyle = gradientStyle;
        this.offerText = str2;
        this.oneExclusiveLogo = str3;
        this.offerTextColor = str4;
        this.offerRightText = textInfoV2;
    }

    public static /* synthetic */ OfferDetails copy$default(OfferDetails offerDetails, String str, GradientStyle gradientStyle, String str2, String str3, String str4, TextInfoV2 textInfoV2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = offerDetails.offerLogo;
        }
        if ((i2 & 2) != 0) {
            gradientStyle = offerDetails.gradientStyle;
        }
        if ((i2 & 4) != 0) {
            str2 = offerDetails.offerText;
        }
        if ((i2 & 8) != 0) {
            str3 = offerDetails.oneExclusiveLogo;
        }
        if ((i2 & 16) != 0) {
            str4 = offerDetails.offerTextColor;
        }
        if ((i2 & 32) != 0) {
            textInfoV2 = offerDetails.offerRightText;
        }
        String str5 = str4;
        TextInfoV2 textInfoV3 = textInfoV2;
        return offerDetails.copy(str, gradientStyle, str2, str3, str5, textInfoV3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOfferLogo() {
        return this.offerLogo;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GradientStyle getGradientStyle() {
        return this.gradientStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOfferText() {
        return this.offerText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOneExclusiveLogo() {
        return this.oneExclusiveLogo;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOfferTextColor() {
        return this.offerTextColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextInfoV2 getOfferRightText() {
        return this.offerRightText;
    }

    @NotNull
    public final OfferDetails copy(@NotNull String offerLogo, @NotNull GradientStyle gradientStyle, @NotNull String offerText, String oneExclusiveLogo, @NotNull String offerTextColor, TextInfoV2 offerRightText) {
        offerLogo.getClass();
        gradientStyle.getClass();
        offerText.getClass();
        offerTextColor.getClass();
        return new OfferDetails(offerLogo, gradientStyle, offerText, oneExclusiveLogo, offerTextColor, offerRightText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferDetails)) {
            return false;
        }
        OfferDetails offerDetails = (OfferDetails) other;
        return Intrinsics.e(this.offerLogo, offerDetails.offerLogo) && Intrinsics.e(this.gradientStyle, offerDetails.gradientStyle) && Intrinsics.e(this.offerText, offerDetails.offerText) && Intrinsics.e(this.oneExclusiveLogo, offerDetails.oneExclusiveLogo) && Intrinsics.e(this.offerTextColor, offerDetails.offerTextColor) && Intrinsics.e(this.offerRightText, offerDetails.offerRightText);
    }

    @NotNull
    public final GradientStyle getGradientStyle() {
        return this.gradientStyle;
    }

    @NotNull
    public final String getOfferLogo() {
        return this.offerLogo;
    }

    public final TextInfoV2 getOfferRightText() {
        return this.offerRightText;
    }

    @NotNull
    public final String getOfferText() {
        return this.offerText;
    }

    @NotNull
    public final String getOfferTextColor() {
        return this.offerTextColor;
    }

    public final String getOneExclusiveLogo() {
        return this.oneExclusiveLogo;
    }

    public int hashCode() {
        int iB = w.b((this.gradientStyle.hashCode() + (this.offerLogo.hashCode() * 31)) * 31, 31, this.offerText);
        String str = this.oneExclusiveLogo;
        int iB2 = w.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.offerTextColor);
        TextInfoV2 textInfoV2 = this.offerRightText;
        return iB2 + (textInfoV2 != null ? textInfoV2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.offerLogo;
        GradientStyle gradientStyle = this.gradientStyle;
        String str2 = this.offerText;
        String str3 = this.oneExclusiveLogo;
        String str4 = this.offerTextColor;
        TextInfoV2 textInfoV2 = this.offerRightText;
        StringBuilder sb = new StringBuilder("OfferDetails(offerLogo=");
        sb.append(str);
        sb.append(", gradientStyle=");
        sb.append(gradientStyle);
        sb.append(", offerText=");
        a.z(sb, str2, ", oneExclusiveLogo=", str3, ", offerTextColor=");
        sb.append(str4);
        sb.append(", offerRightText=");
        sb.append(textInfoV2);
        sb.append(")");
        return sb.toString();
    }
}
