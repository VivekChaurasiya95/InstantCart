package in.swiggy.android.tejas.commons.instamart.grid.models;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.product.InstaUpAnchorTag;
import in.swiggy.android.tejas.commons.feature.c;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.FestiveItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends GridWidgetItem {
    private final CTA actionCta;
    private final ClusterThemeType clusterThemeType;
    private final FestiveItemStyle festiveItemStyle;
    private final InstaUpAnchorTag instaUpAnchorTag;
    private final b itemPlaceholderStyle;
    private Integer itemVerticalPosition;

    @NotNull
    private final List<IMProductWithAnalytics> items;
    private final c multivariant;
    private final in.swiggy.android.tejas.commons.feature.healthhub.b nutrientMacro;
    private final ItemCollectionRefreshConfig refreshConfig;
    private final ItemStyle style;

    @NotNull
    private final ItemWidgetType widgetType;

    public /* synthetic */ a(ItemWidgetType itemWidgetType, List list, ItemStyle itemStyle, ClusterThemeType clusterThemeType, FestiveItemStyle festiveItemStyle, b bVar, ItemCollectionRefreshConfig itemCollectionRefreshConfig, int i2) {
        this(itemWidgetType, list, itemStyle, (i2 & 8) != 0 ? ClusterThemeType.THEME_TYPE_INVALID : clusterThemeType, festiveItemStyle, null, null, null, (i2 & 256) != 0 ? null : bVar, null, (i2 & 1024) != 0 ? null : itemCollectionRefreshConfig);
    }

    public static a a(a aVar, ItemStyle itemStyle) {
        ItemWidgetType itemWidgetType = aVar.widgetType;
        List<IMProductWithAnalytics> list = aVar.items;
        ClusterThemeType clusterThemeType = aVar.clusterThemeType;
        FestiveItemStyle festiveItemStyle = aVar.festiveItemStyle;
        c cVar = aVar.multivariant;
        in.swiggy.android.tejas.commons.feature.healthhub.b bVar = aVar.nutrientMacro;
        InstaUpAnchorTag instaUpAnchorTag = aVar.instaUpAnchorTag;
        b bVar2 = aVar.itemPlaceholderStyle;
        CTA cta = aVar.actionCta;
        ItemCollectionRefreshConfig itemCollectionRefreshConfig = aVar.refreshConfig;
        aVar.getClass();
        itemWidgetType.getClass();
        list.getClass();
        return new a(itemWidgetType, list, itemStyle, clusterThemeType, festiveItemStyle, cVar, bVar, instaUpAnchorTag, bVar2, cta, itemCollectionRefreshConfig);
    }

    public final CTA b() {
        return this.actionCta;
    }

    public final ClusterThemeType c() {
        return this.clusterThemeType;
    }

    public final FestiveItemStyle d() {
        return this.festiveItemStyle;
    }

    public final InstaUpAnchorTag e() {
        return this.instaUpAnchorTag;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.widgetType == aVar.widgetType && Intrinsics.e(this.items, aVar.items) && Intrinsics.e(this.style, aVar.style) && this.clusterThemeType == aVar.clusterThemeType && Intrinsics.e(this.festiveItemStyle, aVar.festiveItemStyle) && Intrinsics.e(this.multivariant, aVar.multivariant) && Intrinsics.e(this.nutrientMacro, aVar.nutrientMacro) && Intrinsics.e(this.instaUpAnchorTag, aVar.instaUpAnchorTag) && Intrinsics.e(this.itemPlaceholderStyle, aVar.itemPlaceholderStyle) && Intrinsics.e(this.actionCta, aVar.actionCta) && Intrinsics.e(this.refreshConfig, aVar.refreshConfig);
    }

    public final b f() {
        return this.itemPlaceholderStyle;
    }

    public final Integer g() {
        return this.itemVerticalPosition;
    }

    public final List getItems() {
        return this.items;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.items.size();
    }

    public final ItemStyle getStyle() {
        return this.style;
    }

    public final c h() {
        return this.multivariant;
    }

    public final int hashCode() {
        int iD = l.d(this.widgetType.hashCode() * 31, 31, this.items);
        ItemStyle itemStyle = this.style;
        int iHashCode = (iD + (itemStyle == null ? 0 : itemStyle.hashCode())) * 31;
        ClusterThemeType clusterThemeType = this.clusterThemeType;
        int iHashCode2 = (iHashCode + (clusterThemeType == null ? 0 : clusterThemeType.hashCode())) * 31;
        FestiveItemStyle festiveItemStyle = this.festiveItemStyle;
        int iHashCode3 = (iHashCode2 + (festiveItemStyle == null ? 0 : festiveItemStyle.hashCode())) * 31;
        c cVar = this.multivariant;
        int iHashCode4 = (iHashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        in.swiggy.android.tejas.commons.feature.healthhub.b bVar = this.nutrientMacro;
        int iHashCode5 = (iHashCode4 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        InstaUpAnchorTag instaUpAnchorTag = this.instaUpAnchorTag;
        int iHashCode6 = (iHashCode5 + (instaUpAnchorTag == null ? 0 : instaUpAnchorTag.hashCode())) * 31;
        b bVar2 = this.itemPlaceholderStyle;
        int iHashCode7 = (iHashCode6 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        CTA cta = this.actionCta;
        int iHashCode8 = (iHashCode7 + (cta == null ? 0 : cta.hashCode())) * 31;
        ItemCollectionRefreshConfig itemCollectionRefreshConfig = this.refreshConfig;
        return iHashCode8 + (itemCollectionRefreshConfig != null ? itemCollectionRefreshConfig.hashCode() : 0);
    }

    public final in.swiggy.android.tejas.commons.feature.healthhub.b i() {
        return this.nutrientMacro;
    }

    public final ItemCollectionRefreshConfig j() {
        return this.refreshConfig;
    }

    public final ItemWidgetType k() {
        return this.widgetType;
    }

    public final void l(Integer num) {
        this.itemVerticalPosition = num;
    }

    public final String toString() {
        return "GridInstamartItemCollectionSection(widgetType=" + this.widgetType + ", items=" + this.items + ", style=" + this.style + ", clusterThemeType=" + this.clusterThemeType + ", festiveItemStyle=" + this.festiveItemStyle + ", multivariant=" + this.multivariant + ", nutrientMacro=" + this.nutrientMacro + ", instaUpAnchorTag=" + this.instaUpAnchorTag + ", itemPlaceholderStyle=" + this.itemPlaceholderStyle + ", actionCta=" + this.actionCta + ", refreshConfig=" + this.refreshConfig + ")";
    }

    public a(ItemWidgetType itemWidgetType, List list, ItemStyle itemStyle, ClusterThemeType clusterThemeType, FestiveItemStyle festiveItemStyle, c cVar, in.swiggy.android.tejas.commons.feature.healthhub.b bVar, InstaUpAnchorTag instaUpAnchorTag, b bVar2, CTA cta, ItemCollectionRefreshConfig itemCollectionRefreshConfig) {
        itemWidgetType.getClass();
        list.getClass();
        this.widgetType = itemWidgetType;
        this.items = list;
        this.style = itemStyle;
        this.clusterThemeType = clusterThemeType;
        this.festiveItemStyle = festiveItemStyle;
        this.multivariant = cVar;
        this.nutrientMacro = bVar;
        this.instaUpAnchorTag = instaUpAnchorTag;
        this.itemPlaceholderStyle = bVar2;
        this.actionCta = cta;
        this.refreshConfig = itemCollectionRefreshConfig;
    }
}
