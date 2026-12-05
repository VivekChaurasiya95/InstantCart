package in.swiggy.android.tejas.im.infoWidget.data;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.home.model.multicreative.LeftToRightLinearGradient;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/im/infoWidget/data/a;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "e", "()Ljava/lang/String;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "c", "footerTitle", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "a", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "backgroundImageUrl", "b", "Lin/swiggy/android/tejas/commons/home/model/multicreative/LeftToRightLinearGradient;", "titleGradient", "Lin/swiggy/android/tejas/commons/home/model/multicreative/LeftToRightLinearGradient;", "f", "()Lin/swiggy/android/tejas/commons/home/model/multicreative/LeftToRightLinearGradient;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("analytics")
    private final AnalyticsData analytics;

    @SerializedName("backgroundImageUrl")
    private final String backgroundImageUrl;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private final String description;

    @SerializedName("footerTitle")
    private final String footerTitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("titleGradient")
    private final LeftToRightLinearGradient titleGradient;

    public a(String str, String str2, String str3, AnalyticsData analyticsData, String str4, LeftToRightLinearGradient leftToRightLinearGradient) {
        this.title = str;
        this.description = str2;
        this.footerTitle = str3;
        this.analytics = analyticsData;
        this.backgroundImageUrl = str4;
        this.titleGradient = leftToRightLinearGradient;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getFooterTitle() {
        return this.footerTitle;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.description, aVar.description) && Intrinsics.e(this.footerTitle, aVar.footerTitle) && Intrinsics.e(this.analytics, aVar.analytics) && Intrinsics.e(this.backgroundImageUrl, aVar.backgroundImageUrl) && Intrinsics.e(this.titleGradient, aVar.titleGradient);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final LeftToRightLinearGradient getTitleGradient() {
        return this.titleGradient;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.footerTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode4 = (iHashCode3 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str4 = this.backgroundImageUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        LeftToRightLinearGradient leftToRightLinearGradient = this.titleGradient;
        return iHashCode5 + (leftToRightLinearGradient != null ? leftToRightLinearGradient.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.description;
        String str3 = this.footerTitle;
        AnalyticsData analyticsData = this.analytics;
        String str4 = this.backgroundImageUrl;
        LeftToRightLinearGradient leftToRightLinearGradient = this.titleGradient;
        StringBuilder sbW = w.w("InfoWidget(title=", str, ", description=", str2, ", footerTitle=");
        sbW.append(str3);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", backgroundImageUrl=");
        sbW.append(str4);
        sbW.append(", titleGradient=");
        sbW.append(leftToRightLinearGradient);
        sbW.append(")");
        return sbW.toString();
    }

    public a() {
        this(null, null, null, null, null, null);
    }
}
