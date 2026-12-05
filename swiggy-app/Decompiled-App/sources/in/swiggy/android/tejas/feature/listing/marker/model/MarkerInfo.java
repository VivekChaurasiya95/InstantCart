package in.swiggy.android.tejas.feature.listing.marker.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/marker/model/MarkerInfo;", "Ljava/io/Serializable;", "", "selectedIcon", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "unSelectedIcon", "e", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "subText", "c", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MarkerInfo implements Serializable {

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    @NotNull
    private final String description;

    @SerializedName("selected_icon")
    @NotNull
    private final String selectedIcon;

    @SerializedName("subtext")
    @NotNull
    private final String subText;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    @NotNull
    private final String text;

    @SerializedName("unselected_icon")
    @NotNull
    private final String unSelectedIcon;

    public MarkerInfo(String str, String str2, String str3, String str4, String str5) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.selectedIcon = str;
        this.unSelectedIcon = str2;
        this.text = str3;
        this.subText = str4;
        this.description = str5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSelectedIcon() {
        return this.selectedIcon;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getUnSelectedIcon() {
        return this.unSelectedIcon;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarkerInfo)) {
            return false;
        }
        MarkerInfo markerInfo = (MarkerInfo) obj;
        return Intrinsics.e(this.selectedIcon, markerInfo.selectedIcon) && Intrinsics.e(this.unSelectedIcon, markerInfo.unSelectedIcon) && Intrinsics.e(this.text, markerInfo.text) && Intrinsics.e(this.subText, markerInfo.subText) && Intrinsics.e(this.description, markerInfo.description);
    }

    public final int hashCode() {
        return this.description.hashCode() + w.b(w.b(w.b(this.selectedIcon.hashCode() * 31, 31, this.unSelectedIcon), 31, this.text), 31, this.subText);
    }

    public final String toString() {
        String str = this.selectedIcon;
        String str2 = this.unSelectedIcon;
        String str3 = this.text;
        String str4 = this.subText;
        String str5 = this.description;
        StringBuilder sbW = w.w("MarkerInfo(selectedIcon=", str, ", unSelectedIcon=", str2, ", text=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", subText=", str4, ", description=");
        return l.v(sbW, str5, ")");
    }
}
