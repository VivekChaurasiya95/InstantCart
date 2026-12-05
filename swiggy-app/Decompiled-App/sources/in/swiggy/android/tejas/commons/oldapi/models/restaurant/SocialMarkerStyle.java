package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/SocialMarkerStyle;", "Ljava/io/Serializable;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/SocialMarkerType;", "socialMarkerType", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/SocialMarkerType;", "a", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/SocialMarkerType;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "Lin/swiggy/android/tejas/commons/gradient/LinearGradientWithOrientation;", "gradient", "Lin/swiggy/android/tejas/commons/gradient/LinearGradientWithOrientation;", "getGradient", "()Lin/swiggy/android/tejas/commons/gradient/LinearGradientWithOrientation;", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "textStyle", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "c", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "textColor", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SocialMarkerStyle implements Serializable {

    @SerializedName("gradient")
    private final LinearGradientWithOrientation gradient = null;

    @SerializedName("social_marker_type")
    private final SocialMarkerType socialMarkerType;

    @SerializedName("text_color")
    private final String textColor;

    @SerializedName("text_style")
    private final LabelFont textStyle;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public SocialMarkerStyle(SocialMarkerType socialMarkerType, String str, LabelFont labelFont, String str2) {
        this.socialMarkerType = socialMarkerType;
        this.title = str;
        this.textStyle = labelFont;
        this.textColor = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SocialMarkerType getSocialMarkerType() {
        return this.socialMarkerType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final LabelFont getTextStyle() {
        return this.textStyle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SocialMarkerStyle)) {
            return false;
        }
        SocialMarkerStyle socialMarkerStyle = (SocialMarkerStyle) obj;
        return this.socialMarkerType == socialMarkerStyle.socialMarkerType && Intrinsics.e(this.title, socialMarkerStyle.title) && Intrinsics.e(this.gradient, socialMarkerStyle.gradient) && this.textStyle == socialMarkerStyle.textStyle && Intrinsics.e(this.textColor, socialMarkerStyle.textColor);
    }

    public final int hashCode() {
        SocialMarkerType socialMarkerType = this.socialMarkerType;
        int iHashCode = (socialMarkerType == null ? 0 : socialMarkerType.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LinearGradientWithOrientation linearGradientWithOrientation = this.gradient;
        int iHashCode3 = (iHashCode2 + (linearGradientWithOrientation == null ? 0 : linearGradientWithOrientation.hashCode())) * 31;
        LabelFont labelFont = this.textStyle;
        int iHashCode4 = (iHashCode3 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        String str2 = this.textColor;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        SocialMarkerType socialMarkerType = this.socialMarkerType;
        String str = this.title;
        LinearGradientWithOrientation linearGradientWithOrientation = this.gradient;
        LabelFont labelFont = this.textStyle;
        String str2 = this.textColor;
        StringBuilder sb = new StringBuilder("SocialMarkerStyle(socialMarkerType=");
        sb.append(socialMarkerType);
        sb.append(", title=");
        sb.append(str);
        sb.append(", gradient=");
        sb.append(linearGradientWithOrientation);
        sb.append(", textStyle=");
        sb.append(labelFont);
        sb.append(", textColor=");
        return androidx.camera.camera2.internal.l.v(sb, str2, ")");
    }
}
