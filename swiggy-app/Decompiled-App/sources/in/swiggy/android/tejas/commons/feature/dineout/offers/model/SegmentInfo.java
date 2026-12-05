package in.swiggy.android.tejas.commons.feature.dineout.offers.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/SegmentInfo;", "", "id", "", EntityTileTextContainer.TITLE, "isSelected", "", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getId", "()Ljava/lang/String;", "getTitle", "()Z", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SegmentInfo {
    private final AnalyticsData analytics;

    @NotNull
    private final String id;
    private final boolean isSelected;

    @NotNull
    private final String title;

    public SegmentInfo(@NotNull String str, @NotNull String str2, boolean z, AnalyticsData analyticsData) {
        str.getClass();
        str2.getClass();
        this.id = str;
        this.title = str2;
        this.isSelected = z;
        this.analytics = analyticsData;
    }

    public static /* synthetic */ SegmentInfo copy$default(SegmentInfo segmentInfo, String str, String str2, boolean z, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = segmentInfo.id;
        }
        if ((i2 & 2) != 0) {
            str2 = segmentInfo.title;
        }
        if ((i2 & 4) != 0) {
            z = segmentInfo.isSelected;
        }
        if ((i2 & 8) != 0) {
            analyticsData = segmentInfo.analytics;
        }
        return segmentInfo.copy(str, str2, z, analyticsData);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final SegmentInfo copy(@NotNull String id, @NotNull String title, boolean isSelected, AnalyticsData analytics) {
        id.getClass();
        title.getClass();
        return new SegmentInfo(id, title, isSelected, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SegmentInfo)) {
            return false;
        }
        SegmentInfo segmentInfo = (SegmentInfo) other;
        return Intrinsics.e(this.id, segmentInfo.id) && Intrinsics.e(this.title, segmentInfo.title) && this.isSelected == segmentInfo.isSelected && Intrinsics.e(this.analytics, segmentInfo.analytics);
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iC = w.c(w.b(this.id.hashCode() * 31, 31, this.title), 31, this.isSelected);
        AnalyticsData analyticsData = this.analytics;
        return iC + (analyticsData == null ? 0 : analyticsData.hashCode());
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.title;
        boolean z = this.isSelected;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sbW = w.w("SegmentInfo(id=", str, ", title=", str2, ", isSelected=");
        sbW.append(z);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(")");
        return sbW.toString();
    }
}
