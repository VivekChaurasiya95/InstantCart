package in.swiggy.android.tejas.commons.feature.listing.dish.model;

import androidx.compose.ui.unit.a;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003J]\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/dish/model/RatingsPresentationConfig;", "Ljava/io/Serializable;", "bgGradient", "Lin/swiggy/android/tejas/commons/gradient/LinearGradientWithOrientation;", "ratingIconColor", "", "ratingTextColor", "ratingCountTextColor", "ratingFontName", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "ratingCountFontName", "brandLabelPresentationConfig", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/BrandLabelPresentationConfig;", "<init>", "(Lin/swiggy/android/tejas/commons/gradient/LinearGradientWithOrientation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/model/LabelFont;Lin/swiggy/android/tejas/commons/feature/listing/dish/model/BrandLabelPresentationConfig;)V", "getBgGradient", "()Lin/swiggy/android/tejas/commons/gradient/LinearGradientWithOrientation;", "getRatingIconColor", "()Ljava/lang/String;", "getRatingTextColor", "getRatingCountTextColor", "getRatingFontName", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "getRatingCountFontName", "getBrandLabelPresentationConfig", "()Lin/swiggy/android/tejas/commons/feature/listing/dish/model/BrandLabelPresentationConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RatingsPresentationConfig implements Serializable {
    private final LinearGradientWithOrientation bgGradient;
    private final BrandLabelPresentationConfig brandLabelPresentationConfig;
    private final LabelFont ratingCountFontName;
    private final String ratingCountTextColor;
    private final LabelFont ratingFontName;
    private final String ratingIconColor;
    private final String ratingTextColor;

    public /* synthetic */ RatingsPresentationConfig(LinearGradientWithOrientation linearGradientWithOrientation, String str, String str2, String str3, LabelFont labelFont, LabelFont labelFont2, BrandLabelPresentationConfig brandLabelPresentationConfig, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(linearGradientWithOrientation, str, str2, str3, labelFont, labelFont2, (i2 & 64) != 0 ? null : brandLabelPresentationConfig);
    }

    public static /* synthetic */ RatingsPresentationConfig copy$default(RatingsPresentationConfig ratingsPresentationConfig, LinearGradientWithOrientation linearGradientWithOrientation, String str, String str2, String str3, LabelFont labelFont, LabelFont labelFont2, BrandLabelPresentationConfig brandLabelPresentationConfig, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            linearGradientWithOrientation = ratingsPresentationConfig.bgGradient;
        }
        if ((i2 & 2) != 0) {
            str = ratingsPresentationConfig.ratingIconColor;
        }
        if ((i2 & 4) != 0) {
            str2 = ratingsPresentationConfig.ratingTextColor;
        }
        if ((i2 & 8) != 0) {
            str3 = ratingsPresentationConfig.ratingCountTextColor;
        }
        if ((i2 & 16) != 0) {
            labelFont = ratingsPresentationConfig.ratingFontName;
        }
        if ((i2 & 32) != 0) {
            labelFont2 = ratingsPresentationConfig.ratingCountFontName;
        }
        if ((i2 & 64) != 0) {
            brandLabelPresentationConfig = ratingsPresentationConfig.brandLabelPresentationConfig;
        }
        LabelFont labelFont3 = labelFont2;
        BrandLabelPresentationConfig brandLabelPresentationConfig2 = brandLabelPresentationConfig;
        LabelFont labelFont4 = labelFont;
        String str4 = str2;
        return ratingsPresentationConfig.copy(linearGradientWithOrientation, str, str4, str3, labelFont4, labelFont3, brandLabelPresentationConfig2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LinearGradientWithOrientation getBgGradient() {
        return this.bgGradient;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRatingIconColor() {
        return this.ratingIconColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRatingTextColor() {
        return this.ratingTextColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRatingCountTextColor() {
        return this.ratingCountTextColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LabelFont getRatingFontName() {
        return this.ratingFontName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LabelFont getRatingCountFontName() {
        return this.ratingCountFontName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BrandLabelPresentationConfig getBrandLabelPresentationConfig() {
        return this.brandLabelPresentationConfig;
    }

    @NotNull
    public final RatingsPresentationConfig copy(LinearGradientWithOrientation bgGradient, String ratingIconColor, String ratingTextColor, String ratingCountTextColor, LabelFont ratingFontName, LabelFont ratingCountFontName, BrandLabelPresentationConfig brandLabelPresentationConfig) {
        return new RatingsPresentationConfig(bgGradient, ratingIconColor, ratingTextColor, ratingCountTextColor, ratingFontName, ratingCountFontName, brandLabelPresentationConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RatingsPresentationConfig)) {
            return false;
        }
        RatingsPresentationConfig ratingsPresentationConfig = (RatingsPresentationConfig) other;
        return Intrinsics.e(this.bgGradient, ratingsPresentationConfig.bgGradient) && Intrinsics.e(this.ratingIconColor, ratingsPresentationConfig.ratingIconColor) && Intrinsics.e(this.ratingTextColor, ratingsPresentationConfig.ratingTextColor) && Intrinsics.e(this.ratingCountTextColor, ratingsPresentationConfig.ratingCountTextColor) && this.ratingFontName == ratingsPresentationConfig.ratingFontName && this.ratingCountFontName == ratingsPresentationConfig.ratingCountFontName && Intrinsics.e(this.brandLabelPresentationConfig, ratingsPresentationConfig.brandLabelPresentationConfig);
    }

    public final LinearGradientWithOrientation getBgGradient() {
        return this.bgGradient;
    }

    public final BrandLabelPresentationConfig getBrandLabelPresentationConfig() {
        return this.brandLabelPresentationConfig;
    }

    public final LabelFont getRatingCountFontName() {
        return this.ratingCountFontName;
    }

    public final String getRatingCountTextColor() {
        return this.ratingCountTextColor;
    }

    public final LabelFont getRatingFontName() {
        return this.ratingFontName;
    }

    public final String getRatingIconColor() {
        return this.ratingIconColor;
    }

    public final String getRatingTextColor() {
        return this.ratingTextColor;
    }

    public int hashCode() {
        LinearGradientWithOrientation linearGradientWithOrientation = this.bgGradient;
        int iHashCode = (linearGradientWithOrientation == null ? 0 : linearGradientWithOrientation.hashCode()) * 31;
        String str = this.ratingIconColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ratingTextColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ratingCountTextColor;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LabelFont labelFont = this.ratingFontName;
        int iHashCode5 = (iHashCode4 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        LabelFont labelFont2 = this.ratingCountFontName;
        int iHashCode6 = (iHashCode5 + (labelFont2 == null ? 0 : labelFont2.hashCode())) * 31;
        BrandLabelPresentationConfig brandLabelPresentationConfig = this.brandLabelPresentationConfig;
        return iHashCode6 + (brandLabelPresentationConfig != null ? brandLabelPresentationConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        LinearGradientWithOrientation linearGradientWithOrientation = this.bgGradient;
        String str = this.ratingIconColor;
        String str2 = this.ratingTextColor;
        String str3 = this.ratingCountTextColor;
        LabelFont labelFont = this.ratingFontName;
        LabelFont labelFont2 = this.ratingCountFontName;
        BrandLabelPresentationConfig brandLabelPresentationConfig = this.brandLabelPresentationConfig;
        StringBuilder sb = new StringBuilder("RatingsPresentationConfig(bgGradient=");
        sb.append(linearGradientWithOrientation);
        sb.append(", ratingIconColor=");
        sb.append(str);
        sb.append(", ratingTextColor=");
        a.z(sb, str2, ", ratingCountTextColor=", str3, ", ratingFontName=");
        sb.append(labelFont);
        sb.append(", ratingCountFontName=");
        sb.append(labelFont2);
        sb.append(", brandLabelPresentationConfig=");
        sb.append(brandLabelPresentationConfig);
        sb.append(")");
        return sb.toString();
    }

    public RatingsPresentationConfig(LinearGradientWithOrientation linearGradientWithOrientation, String str, String str2, String str3, LabelFont labelFont, LabelFont labelFont2, BrandLabelPresentationConfig brandLabelPresentationConfig) {
        this.bgGradient = linearGradientWithOrientation;
        this.ratingIconColor = str;
        this.ratingTextColor = str2;
        this.ratingCountTextColor = str3;
        this.ratingFontName = labelFont;
        this.ratingCountFontName = labelFont2;
        this.brandLabelPresentationConfig = brandLabelPresentationConfig;
    }
}
