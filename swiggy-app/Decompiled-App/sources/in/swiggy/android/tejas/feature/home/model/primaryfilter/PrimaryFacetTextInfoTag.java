package in.swiggy.android.tejas.feature.home.model.primaryfilter;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/primaryfilter/PrimaryFacetTextInfoTag;", "Ljava/io/Serializable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "font", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "c", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "textColor", "e", "backgroundColor", "a", "borderColor", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PrimaryFacetTextInfoTag implements Serializable {
    private final String backgroundColor;
    private final String borderColor;
    private final LabelFont font;
    private final String text;
    private final String textColor;

    public PrimaryFacetTextInfoTag(String str, String str2, String str3, String str4, LabelFont labelFont) {
        this.text = str;
        this.font = labelFont;
        this.textColor = str2;
        this.backgroundColor = str3;
        this.borderColor = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBorderColor() {
        return this.borderColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final LabelFont getFont() {
        return this.font;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrimaryFacetTextInfoTag)) {
            return false;
        }
        PrimaryFacetTextInfoTag primaryFacetTextInfoTag = (PrimaryFacetTextInfoTag) obj;
        return Intrinsics.e(this.text, primaryFacetTextInfoTag.text) && this.font == primaryFacetTextInfoTag.font && Intrinsics.e(this.textColor, primaryFacetTextInfoTag.textColor) && Intrinsics.e(this.backgroundColor, primaryFacetTextInfoTag.backgroundColor) && Intrinsics.e(this.borderColor, primaryFacetTextInfoTag.borderColor);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LabelFont labelFont = this.font;
        int iHashCode2 = (iHashCode + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        String str2 = this.textColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundColor;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.borderColor;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        LabelFont labelFont = this.font;
        String str2 = this.textColor;
        String str3 = this.backgroundColor;
        String str4 = this.borderColor;
        StringBuilder sb = new StringBuilder("PrimaryFacetTextInfoTag(text=");
        sb.append(str);
        sb.append(", font=");
        sb.append(labelFont);
        sb.append(", textColor=");
        androidx.compose.ui.unit.a.z(sb, str2, ", backgroundColor=", str3, ", borderColor=");
        return l.v(sb, str4, ")");
    }
}
