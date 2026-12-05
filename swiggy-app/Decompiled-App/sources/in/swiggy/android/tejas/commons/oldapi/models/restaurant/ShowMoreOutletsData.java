package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/ShowMoreOutletsData;", "Ljava/io/Serializable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "a", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "setAnalytics", "(Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ShowMoreOutletsData implements Serializable {

    @SerializedName("analytics")
    private AnalyticsData analytics;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private String title;

    public ShowMoreOutletsData(String str, AnalyticsData analyticsData) {
        str.getClass();
        this.title = str;
        this.analytics = analyticsData;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowMoreOutletsData)) {
            return false;
        }
        ShowMoreOutletsData showMoreOutletsData = (ShowMoreOutletsData) obj;
        return Intrinsics.e(this.title, showMoreOutletsData.title) && Intrinsics.e(this.analytics, showMoreOutletsData.analytics);
    }

    public final int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode());
    }

    public final String toString() {
        return "ShowMoreOutletsData(title=" + this.title + ", analytics=" + this.analytics + ")";
    }
}
