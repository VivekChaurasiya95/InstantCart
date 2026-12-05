package in.swiggy.android.widgetitem.menufooter.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/widgetitem/menufooter/model/a;", "", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "webViewURL", "", "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "showReportIssue", "reportIssueText", "widget-item-menu-footer"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("webViewURL")
    private final String webViewURL = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("showReportIssue")
    private final Boolean showReportIssue = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("reportIssueText")
    private final String reportIssueText = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getReportIssueText() {
        return this.reportIssueText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getShowReportIssue() {
        return this.showReportIssue;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getWebViewURL() {
        return this.webViewURL;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.webViewURL, aVar.webViewURL) && Intrinsics.e(this.showReportIssue, aVar.showReportIssue) && Intrinsics.e(this.reportIssueText, aVar.reportIssueText);
    }

    public final int hashCode() {
        String str = this.webViewURL;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.showReportIssue;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.reportIssueText;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.webViewURL;
        Boolean bool = this.showReportIssue;
        String str2 = this.reportIssueText;
        StringBuilder sb = new StringBuilder("MenuReportIssueDetails(webViewURL=");
        sb.append(str);
        sb.append(", showReportIssue=");
        sb.append(bool);
        sb.append(", reportIssueText=");
        return l.v(sb, str2, ")");
    }
}
