package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestaurantBackgroundOverlay;", "Ljava/io/Serializable;", "", "showOverlay", "Z", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Z", "", "overlayColor", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "", "opacity", "F", "b", "()F", "Lin/swiggy/android/tejas/commons/gradient/LinearGradientWithOrientation;", "linearGradient", "Lin/swiggy/android/tejas/commons/gradient/LinearGradientWithOrientation;", "a", "()Lin/swiggy/android/tejas/commons/gradient/LinearGradientWithOrientation;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantBackgroundOverlay implements Serializable {

    @SerializedName("gradient")
    @NotNull
    private final LinearGradientWithOrientation linearGradient;

    @SerializedName("translucent_percentage")
    private final float opacity;

    @SerializedName("hex_colour")
    @NotNull
    private final String overlayColor;

    @SerializedName("add_overlay")
    private final boolean showOverlay;

    public RestaurantBackgroundOverlay(boolean z, String str, float f2, LinearGradientWithOrientation linearGradientWithOrientation) {
        str.getClass();
        this.showOverlay = z;
        this.overlayColor = str;
        this.opacity = f2;
        this.linearGradient = linearGradientWithOrientation;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final LinearGradientWithOrientation getLinearGradient() {
        return this.linearGradient;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getOpacity() {
        return this.opacity;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getOverlayColor() {
        return this.overlayColor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getShowOverlay() {
        return this.showOverlay;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RestaurantBackgroundOverlay)) {
            return false;
        }
        RestaurantBackgroundOverlay restaurantBackgroundOverlay = (RestaurantBackgroundOverlay) obj;
        return this.showOverlay == restaurantBackgroundOverlay.showOverlay && Intrinsics.e(this.overlayColor, restaurantBackgroundOverlay.overlayColor) && Float.compare(this.opacity, restaurantBackgroundOverlay.opacity) == 0 && Intrinsics.e(this.linearGradient, restaurantBackgroundOverlay.linearGradient);
    }

    public final int hashCode() {
        return this.linearGradient.hashCode() + a1.c(this.opacity, w.b(Boolean.hashCode(this.showOverlay) * 31, 31, this.overlayColor), 31);
    }

    public final String toString() {
        boolean z = this.showOverlay;
        String str = this.overlayColor;
        float f2 = this.opacity;
        LinearGradientWithOrientation linearGradientWithOrientation = this.linearGradient;
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("RestaurantBackgroundOverlay(showOverlay=", ", overlayColor=", str, z, ", opacity=");
        sbH.append(f2);
        sbH.append(", linearGradient=");
        sbH.append(linearGradientWithOrientation);
        sbH.append(")");
        return sbH.toString();
    }
}
