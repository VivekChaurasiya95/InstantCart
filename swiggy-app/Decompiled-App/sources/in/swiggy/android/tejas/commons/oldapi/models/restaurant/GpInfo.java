package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/GpInfo;", "Ljava/io/Serializable;", "", "imageId", "Ljava/lang/String;", "getImageId", "()Ljava/lang/String;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "getText", "fontColor", "getFontColor", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/CtaData;", "cta", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/CtaData;", "getCta", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/CtaData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GpInfo implements Serializable {

    @SerializedName("cta")
    private final CtaData cta;

    @SerializedName("fontColor")
    @NotNull
    private final String fontColor;

    @SerializedName("imageId")
    private final String imageId;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text;

    public GpInfo(String str, String str2, String str3, CtaData ctaData) {
        str3.getClass();
        this.imageId = str;
        this.text = str2;
        this.fontColor = str3;
        this.cta = ctaData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GpInfo)) {
            return false;
        }
        GpInfo gpInfo = (GpInfo) obj;
        return Intrinsics.e(this.imageId, gpInfo.imageId) && Intrinsics.e(this.text, gpInfo.text) && Intrinsics.e(this.fontColor, gpInfo.fontColor) && Intrinsics.e(this.cta, gpInfo.cta);
    }

    public final int hashCode() {
        String str = this.imageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iB = w.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.fontColor);
        CtaData ctaData = this.cta;
        return iB + (ctaData != null ? ctaData.hashCode() : 0);
    }

    public final String toString() {
        String str = this.imageId;
        String str2 = this.text;
        String str3 = this.fontColor;
        CtaData ctaData = this.cta;
        StringBuilder sbW = w.w("GpInfo(imageId=", str, ", text=", str2, ", fontColor=");
        sbW.append(str3);
        sbW.append(", cta=");
        sbW.append(ctaData);
        sbW.append(")");
        return sbW.toString();
    }
}
