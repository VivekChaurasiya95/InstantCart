package in.swiggy.android.tejas.commons.feature.listing.dish.model;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/dish/model/BrandLabelPresentationConfig;", "Ljava/io/Serializable;", "textColor", "", "strokeGradient", "Lin/swiggy/android/tejas/commons/gradient/LinearGradientWithOrientation;", "brandLabelText", "bgGradient", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/gradient/LinearGradientWithOrientation;Ljava/lang/String;Lin/swiggy/android/tejas/commons/gradient/LinearGradientWithOrientation;)V", "getTextColor", "()Ljava/lang/String;", "getStrokeGradient", "()Lin/swiggy/android/tejas/commons/gradient/LinearGradientWithOrientation;", "getBrandLabelText", "getBgGradient", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BrandLabelPresentationConfig implements Serializable {

    @SerializedName("bgGradient")
    private final LinearGradientWithOrientation bgGradient;

    @SerializedName("brandLabelText")
    private final String brandLabelText;

    @SerializedName("strokeGradient")
    private final LinearGradientWithOrientation strokeGradient;

    @SerializedName("textColor")
    private final String textColor;

    public BrandLabelPresentationConfig(String str, LinearGradientWithOrientation linearGradientWithOrientation, String str2, LinearGradientWithOrientation linearGradientWithOrientation2) {
        this.textColor = str;
        this.strokeGradient = linearGradientWithOrientation;
        this.brandLabelText = str2;
        this.bgGradient = linearGradientWithOrientation2;
    }

    public static /* synthetic */ BrandLabelPresentationConfig copy$default(BrandLabelPresentationConfig brandLabelPresentationConfig, String str, LinearGradientWithOrientation linearGradientWithOrientation, String str2, LinearGradientWithOrientation linearGradientWithOrientation2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = brandLabelPresentationConfig.textColor;
        }
        if ((i2 & 2) != 0) {
            linearGradientWithOrientation = brandLabelPresentationConfig.strokeGradient;
        }
        if ((i2 & 4) != 0) {
            str2 = brandLabelPresentationConfig.brandLabelText;
        }
        if ((i2 & 8) != 0) {
            linearGradientWithOrientation2 = brandLabelPresentationConfig.bgGradient;
        }
        return brandLabelPresentationConfig.copy(str, linearGradientWithOrientation, str2, linearGradientWithOrientation2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LinearGradientWithOrientation getStrokeGradient() {
        return this.strokeGradient;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBrandLabelText() {
        return this.brandLabelText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LinearGradientWithOrientation getBgGradient() {
        return this.bgGradient;
    }

    @NotNull
    public final BrandLabelPresentationConfig copy(String textColor, LinearGradientWithOrientation strokeGradient, String brandLabelText, LinearGradientWithOrientation bgGradient) {
        return new BrandLabelPresentationConfig(textColor, strokeGradient, brandLabelText, bgGradient);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrandLabelPresentationConfig)) {
            return false;
        }
        BrandLabelPresentationConfig brandLabelPresentationConfig = (BrandLabelPresentationConfig) other;
        return Intrinsics.e(this.textColor, brandLabelPresentationConfig.textColor) && Intrinsics.e(this.strokeGradient, brandLabelPresentationConfig.strokeGradient) && Intrinsics.e(this.brandLabelText, brandLabelPresentationConfig.brandLabelText) && Intrinsics.e(this.bgGradient, brandLabelPresentationConfig.bgGradient);
    }

    public final LinearGradientWithOrientation getBgGradient() {
        return this.bgGradient;
    }

    public final String getBrandLabelText() {
        return this.brandLabelText;
    }

    public final LinearGradientWithOrientation getStrokeGradient() {
        return this.strokeGradient;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        String str = this.textColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LinearGradientWithOrientation linearGradientWithOrientation = this.strokeGradient;
        int iHashCode2 = (iHashCode + (linearGradientWithOrientation == null ? 0 : linearGradientWithOrientation.hashCode())) * 31;
        String str2 = this.brandLabelText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LinearGradientWithOrientation linearGradientWithOrientation2 = this.bgGradient;
        return iHashCode3 + (linearGradientWithOrientation2 != null ? linearGradientWithOrientation2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BrandLabelPresentationConfig(textColor=" + this.textColor + ", strokeGradient=" + this.strokeGradient + ", brandLabelText=" + this.brandLabelText + ", bgGradient=" + this.bgGradient + ")";
    }
}
