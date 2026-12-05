package in.swiggy.android.tejas.im.itemscard.data;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.im.shoppingList.ItemWidgetEntity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final AnalyticsData analyticsData;
    private final CTA cta;
    private final String id;

    @NotNull
    private final List<ItemWidgetEntity> items;

    @NotNull
    private final c tabUiData;

    public b(c cVar, List list, CTA cta, AnalyticsData analyticsData, String str) {
        list.getClass();
        this.tabUiData = cVar;
        this.items = list;
        this.cta = cta;
        this.analyticsData = analyticsData;
        this.id = str;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final CTA b() {
        return this.cta;
    }

    public final String c() {
        return this.id;
    }

    public final List d() {
        return this.items;
    }

    public final c e() {
        return this.tabUiData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.tabUiData, bVar.tabUiData) && Intrinsics.e(this.items, bVar.items) && Intrinsics.e(this.cta, bVar.cta) && Intrinsics.e(this.analyticsData, bVar.analyticsData) && Intrinsics.e(this.id, bVar.id);
    }

    public final int hashCode() {
        int iD = l.d(this.tabUiData.hashCode() * 31, 31, this.items);
        CTA cta = this.cta;
        int iHashCode = (iD + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str = this.id;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        c cVar = this.tabUiData;
        List<ItemWidgetEntity> list = this.items;
        CTA cta = this.cta;
        AnalyticsData analyticsData = this.analyticsData;
        String str = this.id;
        StringBuilder sb = new StringBuilder("ItemsCollectionTabData(tabUiData=");
        sb.append(cVar);
        sb.append(", items=");
        sb.append(list);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", analyticsData=");
        sb.append(analyticsData);
        sb.append(", id=");
        return l.v(sb, str, ")");
    }
}
