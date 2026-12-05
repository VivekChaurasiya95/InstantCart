package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final AnalyticsData analytics;

    @NotNull
    private final DynamicWidgetConfig badge;

    @NotNull
    private final String id;

    public e(String str, DynamicWidgetConfig dynamicWidgetConfig, AnalyticsData analyticsData) {
        str.getClass();
        this.id = str;
        this.badge = dynamicWidgetConfig;
        this.analytics = analyticsData;
    }

    public final AnalyticsData a() {
        return this.analytics;
    }

    public final DynamicWidgetConfig b() {
        return this.badge;
    }

    public final String c() {
        return this.id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.id, eVar.id) && Intrinsics.e(this.badge, eVar.badge) && Intrinsics.e(this.analytics, eVar.analytics);
    }

    public final int hashCode() {
        int iHashCode = (this.badge.hashCode() + (this.id.hashCode() * 31)) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode());
    }

    public final String toString() {
        String str = this.id;
        DynamicWidgetConfig dynamicWidgetConfig = this.badge;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sb = new StringBuilder("WidgetBadge(id=");
        sb.append(str);
        sb.append(", badge=");
        sb.append(dynamicWidgetConfig);
        sb.append(", analytics=");
        return x0.m(sb, analyticsData, ")");
    }
}
