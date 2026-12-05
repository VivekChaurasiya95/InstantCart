package in.swiggy.android.tejas.feature.launch.model.network;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.gandalf.widgets.v2.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/feature/launch/model/network/c;", "", "", "orderJobId", "Ljava/lang/Long;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/Long;", "setOrderJobId", "(Ljava/lang/Long;)V", "", "feedbackTitle", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setFeedbackTitle", "(Ljava/lang/String;)V", "feedbackSubtitle", "b", "setFeedbackSubtitle", "", "Lin/swiggy/android/tejas/feature/launch/model/network/b;", "feedbackItems", "Ljava/util/List;", "a", "()Ljava/util/List;", "setFeedbackItems", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("rating_dispositions")
    private List<b> feedbackItems;

    @SerializedName("feedbackSubTitle")
    private String feedbackSubtitle;

    @SerializedName("feedbackTitle")
    private String feedbackTitle;

    @SerializedName("order_job_id")
    private Long orderJobId;

    public c(Long l2, String str, String str2, ArrayList arrayList) {
        this.orderJobId = l2;
        this.feedbackTitle = str;
        this.feedbackSubtitle = str2;
        this.feedbackItems = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getFeedbackItems() {
        return this.feedbackItems;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFeedbackSubtitle() {
        return this.feedbackSubtitle;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFeedbackTitle() {
        return this.feedbackTitle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getOrderJobId() {
        return this.orderJobId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.orderJobId, cVar.orderJobId) && Intrinsics.e(this.feedbackTitle, cVar.feedbackTitle) && Intrinsics.e(this.feedbackSubtitle, cVar.feedbackSubtitle) && Intrinsics.e(this.feedbackItems, cVar.feedbackItems);
    }

    public final int hashCode() {
        Long l2 = this.orderJobId;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        String str = this.feedbackTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.feedbackSubtitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<b> list = this.feedbackItems;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        Long l2 = this.orderJobId;
        String str = this.feedbackTitle;
        String str2 = this.feedbackSubtitle;
        List<b> list = this.feedbackItems;
        StringBuilder sb = new StringBuilder("FeedbackResponse(orderJobId=");
        sb.append(l2);
        sb.append(", feedbackTitle=");
        sb.append(str);
        sb.append(", feedbackSubtitle=");
        return h.q(sb, str2, ", feedbackItems=", list, ")");
    }

    public c() {
        this(null, null, null, null);
    }
}
