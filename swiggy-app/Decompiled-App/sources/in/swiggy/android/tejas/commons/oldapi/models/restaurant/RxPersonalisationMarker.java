package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\b¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RxPersonalisationMarker;", "Ljava/io/Serializable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "g", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RxPersonalisationMarkerType;", "markerType", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RxPersonalisationMarkerType;", "f", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RxPersonalisationMarkerType;", "setMarkerType", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RxPersonalisationMarkerType;)V", "deeplink", "b", "setDeeplink", "leftIconId", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setLeftIconId", "infoIconId", "c", "setInfoIconId", "backgroundColor", "a", "setBackgroundColor", "lottieUrl", "e", "setLottieUrl", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RxPersonalisationMarker implements Serializable {

    @SerializedName("background_color")
    private String backgroundColor;

    @SerializedName("deeplink")
    private String deeplink;

    @SerializedName("info_icon_id")
    private String infoIconId;

    @SerializedName("left_icon_id")
    private String leftIconId;

    @SerializedName("lottie_url")
    private String lottieUrl;

    @SerializedName("marker_type")
    @NotNull
    private RxPersonalisationMarkerType markerType;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    @NotNull
    private String text;

    public RxPersonalisationMarker(String str, RxPersonalisationMarkerType rxPersonalisationMarkerType, String str2, String str3, String str4, String str5, String str6) {
        str.getClass();
        rxPersonalisationMarkerType.getClass();
        this.text = str;
        this.markerType = rxPersonalisationMarkerType;
        this.deeplink = str2;
        this.leftIconId = str3;
        this.infoIconId = str4;
        this.backgroundColor = str5;
        this.lottieUrl = str6;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getInfoIconId() {
        return this.infoIconId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLeftIconId() {
        return this.leftIconId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RxPersonalisationMarker)) {
            return false;
        }
        RxPersonalisationMarker rxPersonalisationMarker = (RxPersonalisationMarker) obj;
        return Intrinsics.e(this.text, rxPersonalisationMarker.text) && this.markerType == rxPersonalisationMarker.markerType && Intrinsics.e(this.deeplink, rxPersonalisationMarker.deeplink) && Intrinsics.e(this.leftIconId, rxPersonalisationMarker.leftIconId) && Intrinsics.e(this.infoIconId, rxPersonalisationMarker.infoIconId) && Intrinsics.e(this.backgroundColor, rxPersonalisationMarker.backgroundColor) && Intrinsics.e(this.lottieUrl, rxPersonalisationMarker.lottieUrl);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final RxPersonalisationMarkerType getMarkerType() {
        return this.markerType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        int iHashCode = (this.markerType.hashCode() + (this.text.hashCode() * 31)) * 31;
        String str = this.deeplink;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.leftIconId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.infoIconId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backgroundColor;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lottieUrl;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        RxPersonalisationMarkerType rxPersonalisationMarkerType = this.markerType;
        String str2 = this.deeplink;
        String str3 = this.leftIconId;
        String str4 = this.infoIconId;
        String str5 = this.backgroundColor;
        String str6 = this.lottieUrl;
        StringBuilder sb = new StringBuilder("RxPersonalisationMarker(text=");
        sb.append(str);
        sb.append(", markerType=");
        sb.append(rxPersonalisationMarkerType);
        sb.append(", deeplink=");
        androidx.compose.ui.unit.a.z(sb, str2, ", leftIconId=", str3, ", infoIconId=");
        androidx.compose.ui.unit.a.z(sb, str4, ", backgroundColor=", str5, ", lottieUrl=");
        return androidx.camera.camera2.internal.l.v(sb, str6, ")");
    }
}
