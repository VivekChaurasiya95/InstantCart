package in.swiggy.android.tejas.im.pdp.data;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/im/pdp/data/c;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "e", "()Ljava/lang/String;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "b", "", "expand", "Ljava/lang/Boolean;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/Boolean;", "Lin/swiggy/android/tejas/im/pdp/data/ViewType;", "viewType", "Lin/swiggy/android/tejas/im/pdp/data/ViewType;", "g", "()Lin/swiggy/android/tejas/im/pdp/data/ViewType;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "a", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "titleStyle", "f", "descriptionStyle", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("analytics")
    private final AnalyticsData analytics;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private final String description;

    @SerializedName("descriptionStyle")
    private final String descriptionStyle;

    @SerializedName("expand")
    private final Boolean expand;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("titleStyle")
    private final String titleStyle;

    @SerializedName("viewType")
    private final ViewType viewType;

    public c(String str, String str2, Boolean bool, ViewType viewType, AnalyticsData analyticsData, String str3, String str4) {
        this.title = str;
        this.description = str2;
        this.expand = bool;
        this.viewType = viewType;
        this.analytics = analyticsData;
        this.titleStyle = str3;
        this.descriptionStyle = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDescriptionStyle() {
        return this.descriptionStyle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getExpand() {
        return this.expand;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.title, cVar.title) && Intrinsics.e(this.description, cVar.description) && Intrinsics.e(this.expand, cVar.expand) && this.viewType == cVar.viewType && Intrinsics.e(this.analytics, cVar.analytics) && Intrinsics.e(this.titleStyle, cVar.titleStyle) && Intrinsics.e(this.descriptionStyle, cVar.descriptionStyle);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitleStyle() {
        return this.titleStyle;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ViewType getViewType() {
        return this.viewType;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.expand;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        ViewType viewType = this.viewType;
        int iHashCode4 = (iHashCode3 + (viewType == null ? 0 : viewType.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode5 = (iHashCode4 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str3 = this.titleStyle;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.descriptionStyle;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.description;
        Boolean bool = this.expand;
        ViewType viewType = this.viewType;
        AnalyticsData analyticsData = this.analytics;
        String str3 = this.titleStyle;
        String str4 = this.descriptionStyle;
        StringBuilder sbW = w.w("InfoCard(title=", str, ", description=", str2, ", expand=");
        sbW.append(bool);
        sbW.append(", viewType=");
        sbW.append(viewType);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", titleStyle=");
        sbW.append(str3);
        sbW.append(", descriptionStyle=");
        return l.v(sbW, str4, ")");
    }

    public c() {
        this(null, null, null, ViewType.VIEW_TYPE_INVALID, null, null, null);
    }
}
