package in.swiggy.android.tejas.feature.menu.itemcategory.models;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ListingCardEntity {
    private final AnalyticsData analytics;

    @NotNull
    private final c data;

    @NotNull
    private final e oosTile;
    private final SeparatorStyle separatorStyle;
    private boolean showTopBackground;

    @NotNull
    private final String widgetId;

    @NotNull
    private final WidgetType widgetType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, SeparatorStyle separatorStyle, String str, WidgetType widgetType, boolean z, e eVar, AnalyticsData analyticsData) {
        super(null, null, false, null, 15, null);
        widgetType.getClass();
        this.data = cVar;
        this.separatorStyle = separatorStyle;
        this.widgetId = str;
        this.widgetType = widgetType;
        this.showTopBackground = z;
        this.oosTile = eVar;
        this.analytics = analyticsData;
    }

    public static d a(d dVar, c cVar, String str, WidgetType widgetType, int i2) {
        SeparatorStyle separatorStyle = dVar.separatorStyle;
        if ((i2 & 4) != 0) {
            str = dVar.widgetId;
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            widgetType = dVar.widgetType;
        }
        WidgetType widgetType2 = widgetType;
        boolean z = (i2 & 16) != 0 ? dVar.showTopBackground : false;
        e eVar = dVar.oosTile;
        AnalyticsData analyticsData = (i2 & 64) != 0 ? dVar.analytics : null;
        dVar.getClass();
        str2.getClass();
        widgetType2.getClass();
        eVar.getClass();
        return new d(cVar, separatorStyle, str2, widgetType2, z, eVar, analyticsData);
    }

    public final AnalyticsData b() {
        return this.analytics;
    }

    public final c c() {
        return this.data;
    }

    public final e d() {
        return this.oosTile;
    }

    public final SeparatorStyle e() {
        return this.separatorStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.data, dVar.data) && Intrinsics.e(this.separatorStyle, dVar.separatorStyle) && Intrinsics.e(this.widgetId, dVar.widgetId) && this.widgetType == dVar.widgetType && this.showTopBackground == dVar.showTopBackground && Intrinsics.e(this.oosTile, dVar.oosTile) && Intrinsics.e(this.analytics, dVar.analytics);
    }

    public final boolean f() {
        return this.showTopBackground;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    public final WidgetType getWidgetType() {
        return this.widgetType;
    }

    public final int hashCode() {
        int iHashCode = this.data.hashCode() * 31;
        SeparatorStyle separatorStyle = this.separatorStyle;
        int iHashCode2 = (this.oosTile.hashCode() + w.c((this.widgetType.hashCode() + w.b((iHashCode + (separatorStyle == null ? 0 : separatorStyle.hashCode())) * 31, 31, this.widgetId)) * 31, 31, this.showTopBackground)) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode2 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        c cVar = this.data;
        SeparatorStyle separatorStyle = this.separatorStyle;
        String str = this.widgetId;
        WidgetType widgetType = this.widgetType;
        boolean z = this.showTopBackground;
        e eVar = this.oosTile;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sb = new StringBuilder("MenuCategoryItemEntity(data=");
        sb.append(cVar);
        sb.append(", separatorStyle=");
        sb.append(separatorStyle);
        sb.append(", widgetId=");
        sb.append(str);
        sb.append(", widgetType=");
        sb.append(widgetType);
        sb.append(", showTopBackground=");
        sb.append(z);
        sb.append(", oosTile=");
        sb.append(eVar);
        sb.append(", analytics=");
        return x0.m(sb, analyticsData, ")");
    }
}
