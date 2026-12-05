package in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.CardListStyle;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final String accountIcon;
    private final float aspectRatio;
    private final String backgroundColor;
    private in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b backgroundConfig;
    private final int backgroundWidgetSize;

    @NotNull
    private final List<ListingCardEntity<?>> cardList;
    private final CardListStyle cardListStyle;

    @NotNull
    private final CardListType cardListType;

    @NotNull
    private final CardListViewType cardListViewType;
    private final int childWidgetsDirection;
    private final String entityId;
    private final String entityType;
    private final FrequencyCapping frequencyCapping;
    private final boolean isDefaultBackground;
    private final boolean isPathwayAvailable;
    private final boolean showBottomRoundedCorners;
    private final boolean showShimmerAsLoader;
    private final BottomBarItemThemeConfig themeConfig;

    @NotNull
    private final ThemeType themeType;
    private final List<ListingCardEntity<?>> toggledCardList;

    @NotNull
    private final String widgetId;

    @NotNull
    private final WidgetMargin widgetMargin;

    public d(List list, CardListType cardListType, ThemeType themeType, float f2, boolean z, String str, WidgetMargin widgetMargin, String str2, in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar, int i2, String str3, String str4, FrequencyCapping frequencyCapping, CardListViewType cardListViewType, CardListStyle cardListStyle, String str5, List list2, boolean z2, boolean z3, boolean z4, int i3, BottomBarItemThemeConfig bottomBarItemThemeConfig) {
        cardListType.getClass();
        themeType.getClass();
        widgetMargin.getClass();
        cardListViewType.getClass();
        this.cardList = list;
        this.cardListType = cardListType;
        this.themeType = themeType;
        this.aspectRatio = f2;
        this.showBottomRoundedCorners = z;
        this.accountIcon = str;
        this.widgetMargin = widgetMargin;
        this.widgetId = str2;
        this.backgroundConfig = bVar;
        this.childWidgetsDirection = i2;
        this.entityId = str3;
        this.entityType = str4;
        this.frequencyCapping = frequencyCapping;
        this.cardListViewType = cardListViewType;
        this.cardListStyle = cardListStyle;
        this.backgroundColor = str5;
        this.toggledCardList = list2;
        this.isPathwayAvailable = z2;
        this.isDefaultBackground = z3;
        this.showShimmerAsLoader = z4;
        this.backgroundWidgetSize = i3;
        this.themeConfig = bottomBarItemThemeConfig;
    }

    public static d a(d dVar, ArrayList arrayList, ArrayList arrayList2) {
        CardListType cardListType = dVar.cardListType;
        ThemeType themeType = dVar.themeType;
        float f2 = dVar.aspectRatio;
        boolean z = dVar.showBottomRoundedCorners;
        String str = dVar.accountIcon;
        WidgetMargin widgetMargin = dVar.widgetMargin;
        String str2 = dVar.widgetId;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar = dVar.backgroundConfig;
        int i2 = dVar.childWidgetsDirection;
        String str3 = dVar.entityId;
        String str4 = dVar.entityType;
        FrequencyCapping frequencyCapping = dVar.frequencyCapping;
        CardListViewType cardListViewType = dVar.cardListViewType;
        CardListStyle cardListStyle = dVar.cardListStyle;
        String str5 = dVar.backgroundColor;
        boolean z2 = dVar.isPathwayAvailable;
        boolean z3 = dVar.isDefaultBackground;
        boolean z4 = dVar.showShimmerAsLoader;
        int i3 = dVar.backgroundWidgetSize;
        BottomBarItemThemeConfig bottomBarItemThemeConfig = dVar.themeConfig;
        cardListType.getClass();
        themeType.getClass();
        str.getClass();
        widgetMargin.getClass();
        str2.getClass();
        cardListViewType.getClass();
        return new d(arrayList, cardListType, themeType, f2, z, str, widgetMargin, str2, bVar, i2, str3, str4, frequencyCapping, cardListViewType, cardListStyle, str5, arrayList2, z2, z3, z4, i3, bottomBarItemThemeConfig);
    }

    public final String b() {
        return this.accountIcon;
    }

    public final float c() {
        return this.aspectRatio;
    }

    public final String d() {
        return this.backgroundColor;
    }

    public final in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b e() {
        return this.backgroundConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.cardList, dVar.cardList) && this.cardListType == dVar.cardListType && this.themeType == dVar.themeType && Float.compare(this.aspectRatio, dVar.aspectRatio) == 0 && this.showBottomRoundedCorners == dVar.showBottomRoundedCorners && Intrinsics.e(this.accountIcon, dVar.accountIcon) && Intrinsics.e(this.widgetMargin, dVar.widgetMargin) && Intrinsics.e(this.widgetId, dVar.widgetId) && Intrinsics.e(this.backgroundConfig, dVar.backgroundConfig) && this.childWidgetsDirection == dVar.childWidgetsDirection && Intrinsics.e(this.entityId, dVar.entityId) && Intrinsics.e(this.entityType, dVar.entityType) && Intrinsics.e(this.frequencyCapping, dVar.frequencyCapping) && this.cardListViewType == dVar.cardListViewType && Intrinsics.e(this.cardListStyle, dVar.cardListStyle) && Intrinsics.e(this.backgroundColor, dVar.backgroundColor) && Intrinsics.e(this.toggledCardList, dVar.toggledCardList) && this.isPathwayAvailable == dVar.isPathwayAvailable && this.isDefaultBackground == dVar.isDefaultBackground && this.showShimmerAsLoader == dVar.showShimmerAsLoader && this.backgroundWidgetSize == dVar.backgroundWidgetSize && Intrinsics.e(this.themeConfig, dVar.themeConfig);
    }

    public final int f() {
        return this.backgroundWidgetSize;
    }

    public final List g() {
        return this.cardList;
    }

    public final CardListStyle h() {
        return this.cardListStyle;
    }

    public final int hashCode() {
        int iB = w.b((this.widgetMargin.hashCode() + w.b(w.c(a1.c(this.aspectRatio, (this.themeType.hashCode() + ((this.cardListType.hashCode() + (this.cardList.hashCode() * 31)) * 31)) * 31, 31), 31, this.showBottomRoundedCorners), 31, this.accountIcon)) * 31, 31, this.widgetId);
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar = this.backgroundConfig;
        int iB2 = l.b(this.childWidgetsDirection, (iB + (bVar == null ? 0 : bVar.hashCode())) * 31, 31);
        String str = this.entityId;
        int iHashCode = (iB2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.entityType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        int iHashCode3 = (this.cardListViewType.hashCode() + ((iHashCode2 + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31)) * 31;
        CardListStyle cardListStyle = this.cardListStyle;
        int iHashCode4 = (iHashCode3 + (cardListStyle == null ? 0 : cardListStyle.hashCode())) * 31;
        String str3 = this.backgroundColor;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<ListingCardEntity<?>> list = this.toggledCardList;
        int iB3 = l.b(this.backgroundWidgetSize, w.c(w.c(w.c((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31, 31, this.isPathwayAvailable), 31, this.isDefaultBackground), 31, this.showShimmerAsLoader), 31);
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.themeConfig;
        return iB3 + (bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.hashCode() : 0);
    }

    public final CardListType i() {
        return this.cardListType;
    }

    public final CardListViewType j() {
        return this.cardListViewType;
    }

    public final int k() {
        return this.childWidgetsDirection;
    }

    public final String l() {
        return this.entityId;
    }

    public final String m() {
        return this.entityType;
    }

    public final FrequencyCapping n() {
        return this.frequencyCapping;
    }

    public final boolean o() {
        return this.showBottomRoundedCorners;
    }

    public final boolean p() {
        return this.showShimmerAsLoader;
    }

    public final BottomBarItemThemeConfig q() {
        return this.themeConfig;
    }

    public final ThemeType r() {
        return this.themeType;
    }

    public final List s() {
        return this.toggledCardList;
    }

    public final String t() {
        return this.widgetId;
    }

    public final String toString() {
        List<ListingCardEntity<?>> list = this.cardList;
        CardListType cardListType = this.cardListType;
        ThemeType themeType = this.themeType;
        float f2 = this.aspectRatio;
        boolean z = this.showBottomRoundedCorners;
        String str = this.accountIcon;
        WidgetMargin widgetMargin = this.widgetMargin;
        String str2 = this.widgetId;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar = this.backgroundConfig;
        int i2 = this.childWidgetsDirection;
        String str3 = this.entityId;
        String str4 = this.entityType;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        CardListViewType cardListViewType = this.cardListViewType;
        CardListStyle cardListStyle = this.cardListStyle;
        String str5 = this.backgroundColor;
        List<ListingCardEntity<?>> list2 = this.toggledCardList;
        boolean z2 = this.isPathwayAvailable;
        boolean z3 = this.isDefaultBackground;
        boolean z4 = this.showShimmerAsLoader;
        int i3 = this.backgroundWidgetSize;
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.themeConfig;
        StringBuilder sb = new StringBuilder("ClusterWidgetInfo(cardList=");
        sb.append(list);
        sb.append(", cardListType=");
        sb.append(cardListType);
        sb.append(", themeType=");
        sb.append(themeType);
        sb.append(", aspectRatio=");
        sb.append(f2);
        sb.append(", showBottomRoundedCorners=");
        androidx.compose.ui.unit.a.B(sb, z, ", accountIcon=", str, ", widgetMargin=");
        sb.append(widgetMargin);
        sb.append(", widgetId=");
        sb.append(str2);
        sb.append(", backgroundConfig=");
        sb.append(bVar);
        sb.append(", childWidgetsDirection=");
        sb.append(i2);
        sb.append(", entityId=");
        androidx.compose.ui.unit.a.z(sb, str3, ", entityType=", str4, ", frequencyCapping=");
        sb.append(frequencyCapping);
        sb.append(", cardListViewType=");
        sb.append(cardListViewType);
        sb.append(", cardListStyle=");
        sb.append(cardListStyle);
        sb.append(", backgroundColor=");
        sb.append(str5);
        sb.append(", toggledCardList=");
        sb.append(list2);
        sb.append(", isPathwayAvailable=");
        sb.append(z2);
        sb.append(", isDefaultBackground=");
        com.airbnb.lottie.compose.a.A(sb, z3, ", showShimmerAsLoader=", z4, ", backgroundWidgetSize=");
        sb.append(i3);
        sb.append(", themeConfig=");
        sb.append(bottomBarItemThemeConfig);
        sb.append(")");
        return sb.toString();
    }

    public final WidgetMargin u() {
        return this.widgetMargin;
    }

    public final boolean v() {
        return this.isDefaultBackground;
    }

    public final boolean w() {
        return this.isPathwayAvailable;
    }
}
