package in.swiggy.android.tejas.feature.listing.aisuggestions.model;

import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final AnalyticsData analyticsData;
    private final LabelEntity label;

    public a(LabelEntity labelEntity, AnalyticsData analyticsData) {
        this.label = labelEntity;
        this.analyticsData = analyticsData;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final LabelEntity b() {
        return this.label;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.label, aVar.label) && Intrinsics.e(this.analyticsData, aVar.analyticsData);
    }

    public final int hashCode() {
        LabelEntity labelEntity = this.label;
        int iHashCode = (labelEntity == null ? 0 : labelEntity.hashCode()) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        return "AiSuggestionItemData(label=" + this.label + ", analyticsData=" + this.analyticsData + ")";
    }
}
