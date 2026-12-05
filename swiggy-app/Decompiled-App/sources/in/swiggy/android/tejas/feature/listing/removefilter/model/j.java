package in.swiggy.android.tejas.feature.listing.removefilter.model;

import com.swiggy.gandalf.widgets.v2.Cta;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j {
    private final AnalyticsData analytics;
    private final Cta cta;

    @NotNull
    private final RemoveFilterType filterType;

    @NotNull
    private final List<h> title;

    public j(ArrayList arrayList, Cta cta, RemoveFilterType removeFilterType, AnalyticsData analyticsData) {
        removeFilterType.getClass();
        this.title = arrayList;
        this.cta = cta;
        this.filterType = removeFilterType;
        this.analytics = analyticsData;
    }

    public final AnalyticsData a() {
        return this.analytics;
    }

    public final Cta b() {
        return this.cta;
    }

    public final RemoveFilterType c() {
        return this.filterType;
    }

    public final List d() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.title, jVar.title) && Intrinsics.e(this.cta, jVar.cta) && this.filterType == jVar.filterType && Intrinsics.e(this.analytics, jVar.analytics);
    }

    public final int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        Cta cta = this.cta;
        int iHashCode2 = (this.filterType.hashCode() + ((iHashCode + (cta == null ? 0 : cta.hashCode())) * 31)) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode2 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        return "RemoveFilterItem(title=" + this.title + ", cta=" + this.cta + ", filterType=" + this.filterType + ", analytics=" + this.analytics + ")";
    }
}
