package in.swiggy.android.instamart_base.obd;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.instamart_base.product.Analytics;
import in.swiggy.android.instamart_base.product.StylizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0003\u0010\u0011¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/instamart_base/obd/a;", "", "Lin/swiggy/android/instamart_base/product/StylizedText;", "a", "Lin/swiggy/android/instamart_base/product/StylizedText;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/instamart_base/product/StylizedText;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "endImageId", "backgroundColor", "Lin/swiggy/android/instamart_base/product/Analytics;", "Lin/swiggy/android/instamart_base/product/Analytics;", "()Lin/swiggy/android/instamart_base/product/Analytics;", "analytics", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final StylizedText text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("endImageId")
    @NotNull
    private final String endImageId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("backgroundColor")
    @NotNull
    private final String backgroundColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("analytics")
    private final Analytics analytics;

    public a(String str, String str2, StylizedText stylizedText, Analytics analytics) {
        str.getClass();
        str2.getClass();
        this.text = stylizedText;
        this.endImageId = str;
        this.backgroundColor = str2;
        this.analytics = analytics;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEndImageId() {
        return this.endImageId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final StylizedText getText() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.endImageId, aVar.endImageId) && Intrinsics.e(this.backgroundColor, aVar.backgroundColor) && Intrinsics.e(this.analytics, aVar.analytics);
    }

    public final int hashCode() {
        StylizedText stylizedText = this.text;
        int iB = w.b(w.b((stylizedText == null ? 0 : stylizedText.hashCode()) * 31, 31, this.endImageId), 31, this.backgroundColor);
        Analytics analytics = this.analytics;
        return iB + (analytics != null ? analytics.hashCode() : 0);
    }

    public final String toString() {
        return "LoudCalloutData(text=" + this.text + ", endImageId=" + this.endImageId + ", backgroundColor=" + this.backgroundColor + ", analytics=" + this.analytics + ")";
    }
}
