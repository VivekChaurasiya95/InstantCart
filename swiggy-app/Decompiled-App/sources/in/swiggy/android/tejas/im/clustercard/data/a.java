package in.swiggy.android.tejas.im.clustercard.data;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final AnalyticsData analytics;

    @NotNull
    private final List<h> cards;

    @NotNull
    private final String id;
    private final ItemStyle itemStyle;
    private final GridLayout layout;
    private final in.swiggy.android.tejas.feature.listing.pagination.model.a pageOffset;

    public a(String str, GridLayout gridLayout, ItemStyle itemStyle, in.swiggy.android.tejas.feature.listing.pagination.model.a aVar, ArrayList arrayList, AnalyticsData analyticsData) {
        str.getClass();
        this.id = str;
        this.layout = gridLayout;
        this.itemStyle = itemStyle;
        this.pageOffset = aVar;
        this.cards = arrayList;
        this.analytics = analyticsData;
    }

    public final AnalyticsData a() {
        return this.analytics;
    }

    public final List b() {
        return this.cards;
    }

    public final ItemStyle c() {
        return this.itemStyle;
    }

    public final GridLayout d() {
        return this.layout;
    }

    public final in.swiggy.android.tejas.feature.listing.pagination.model.a e() {
        return this.pageOffset;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.id, aVar.id) && Intrinsics.e(this.layout, aVar.layout) && Intrinsics.e(this.itemStyle, aVar.itemStyle) && Intrinsics.e(this.pageOffset, aVar.pageOffset) && Intrinsics.e(this.cards, aVar.cards) && Intrinsics.e(this.analytics, aVar.analytics);
    }

    public final int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        GridLayout gridLayout = this.layout;
        int iHashCode2 = (iHashCode + (gridLayout == null ? 0 : gridLayout.hashCode())) * 31;
        ItemStyle itemStyle = this.itemStyle;
        int iHashCode3 = (iHashCode2 + (itemStyle == null ? 0 : itemStyle.hashCode())) * 31;
        in.swiggy.android.tejas.feature.listing.pagination.model.a aVar = this.pageOffset;
        int iD = l.d((iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31, 31, this.cards);
        AnalyticsData analyticsData = this.analytics;
        return iD + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        return "ClusterCardContainer(id=" + this.id + ", layout=" + this.layout + ", itemStyle=" + this.itemStyle + ", pageOffset=" + this.pageOffset + ", cards=" + this.cards + ", analytics=" + this.analytics + ")";
    }
}
