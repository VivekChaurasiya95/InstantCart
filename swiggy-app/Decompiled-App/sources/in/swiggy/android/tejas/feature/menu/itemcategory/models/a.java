package in.swiggy.android.tejas.feature.menu.itemcategory.models;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final AnalyticsData analyticsData;

    @NotNull
    private final ScrollAnchorData anchorData;
    private final String description;
    private final GridScrollDotIndicator dotIndicator;
    private final MastheadV2Item mastheadV2Item;
    private final TitleFontItem titleFontItem;
    private final String titleForHeader;

    public a(MastheadV2Item mastheadV2Item, TitleFontItem titleFontItem, String str, GridScrollDotIndicator gridScrollDotIndicator, ScrollAnchorData scrollAnchorData, String str2, AnalyticsData analyticsData) {
        scrollAnchorData.getClass();
        this.mastheadV2Item = mastheadV2Item;
        this.titleFontItem = titleFontItem;
        this.titleForHeader = str;
        this.dotIndicator = gridScrollDotIndicator;
        this.anchorData = scrollAnchorData;
        this.description = str2;
        this.analyticsData = analyticsData;
    }

    public final AnalyticsData a() {
        return this.analyticsData;
    }

    public final ScrollAnchorData b() {
        return this.anchorData;
    }

    public final String c() {
        return this.description;
    }

    public final GridScrollDotIndicator d() {
        return this.dotIndicator;
    }

    public final MastheadV2Item e() {
        return this.mastheadV2Item;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.mastheadV2Item, aVar.mastheadV2Item) && Intrinsics.e(this.titleFontItem, aVar.titleFontItem) && Intrinsics.e(this.titleForHeader, aVar.titleForHeader) && Intrinsics.e(this.dotIndicator, aVar.dotIndicator) && Intrinsics.e(this.anchorData, aVar.anchorData) && Intrinsics.e(this.description, aVar.description) && Intrinsics.e(this.analyticsData, aVar.analyticsData);
    }

    public final TitleFontItem f() {
        return this.titleFontItem;
    }

    public final String g() {
        return this.titleForHeader;
    }

    public final int hashCode() {
        MastheadV2Item mastheadV2Item = this.mastheadV2Item;
        int iHashCode = (mastheadV2Item == null ? 0 : mastheadV2Item.hashCode()) * 31;
        TitleFontItem titleFontItem = this.titleFontItem;
        int iHashCode2 = (iHashCode + (titleFontItem == null ? 0 : titleFontItem.hashCode())) * 31;
        String str = this.titleForHeader;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        GridScrollDotIndicator gridScrollDotIndicator = this.dotIndicator;
        int iHashCode4 = (this.anchorData.hashCode() + ((iHashCode3 + (gridScrollDotIndicator == null ? 0 : gridScrollDotIndicator.hashCode())) * 31)) * 31;
        String str2 = this.description;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode5 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final String toString() {
        MastheadV2Item mastheadV2Item = this.mastheadV2Item;
        TitleFontItem titleFontItem = this.titleFontItem;
        String str = this.titleForHeader;
        GridScrollDotIndicator gridScrollDotIndicator = this.dotIndicator;
        ScrollAnchorData scrollAnchorData = this.anchorData;
        String str2 = this.description;
        AnalyticsData analyticsData = this.analyticsData;
        StringBuilder sb = new StringBuilder("DigitalMenuItem(mastheadV2Item=");
        sb.append(mastheadV2Item);
        sb.append(", titleFontItem=");
        sb.append(titleFontItem);
        sb.append(", titleForHeader=");
        sb.append(str);
        sb.append(", dotIndicator=");
        sb.append(gridScrollDotIndicator);
        sb.append(", anchorData=");
        sb.append(scrollAnchorData);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", analyticsData=");
        return x0.m(sb, analyticsData, ")");
    }
}
