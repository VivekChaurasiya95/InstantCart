package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.assure.v1.x0;
import com.swiggy.presentation.food.v2.ContentBanner;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderWidgetEntity;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0\tHÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00100\tHÆ\u0003J\t\u00104\u001a\u00020\u0012HÆ\u0003J\t\u00105\u001a\u00020\u0014HÆ\u0003J\t\u00106\u001a\u00020\u0014HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u0097\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006?"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionCardData;", "", "header", "Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderWidgetEntity;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;", "containerStyle", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", FirebaseAnalytics.Param.ITEMS, "", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionItemData;", "tiles", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallFlatTileData;", "bigTiles", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantBigTileData;", "banners", "Lcom/swiggy/presentation/food/v2/ContentBanner;", "widgetId", "", "itemSpacingDp", "", "lineSpacingDp", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderWidgetEntity;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;FFLin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getHeader", "()Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderWidgetEntity;", "getStyle", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "getItems", "()Ljava/util/List;", "getTiles", "getBigTiles", "getBanners", "getWidgetId", "()Ljava/lang/String;", "getItemSpacingDp", "()F", "getLineSpacingDp", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "resolvedItems", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutRestaurantCollectionCardData {
    private final AnalyticsData analyticsData;

    @NotNull
    private final List<ContentBanner> banners;

    @NotNull
    private final List<DineoutRestaurantBigTileData> bigTiles;
    private final ContainerStyleV2 containerStyle;
    private final HeaderWidgetEntity header;
    private final float itemSpacingDp;

    @NotNull
    private final List<DineoutRestaurantCollectionItemData> items;
    private final float lineSpacingDp;
    private final DineoutRestaurantCollectionStyle style;

    @NotNull
    private final List<DineoutRestaurantSmallFlatTileData> tiles;

    @NotNull
    private final String widgetId;

    public DineoutRestaurantCollectionCardData(HeaderWidgetEntity headerWidgetEntity, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, ContainerStyleV2 containerStyleV2, List list, List list2, List list3, List list4, String str, float f2, float f3, AnalyticsData analyticsData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : headerWidgetEntity, (i2 & 2) != 0 ? null : dineoutRestaurantCollectionStyle, (i2 & 4) != 0 ? null : containerStyleV2, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? EmptyList.f87280a : list2, (i2 & 32) != 0 ? EmptyList.f87280a : list3, (i2 & 64) != 0 ? EmptyList.f87280a : list4, (i2 & 128) != 0 ? "" : str, (i2 & 256) != 0 ? 0.0f : f2, (i2 & 512) != 0 ? 0.0f : f3, (i2 & 1024) != 0 ? null : analyticsData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DineoutRestaurantCollectionCardData copy$default(DineoutRestaurantCollectionCardData dineoutRestaurantCollectionCardData, HeaderWidgetEntity headerWidgetEntity, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, ContainerStyleV2 containerStyleV2, List list, List list2, List list3, List list4, String str, float f2, float f3, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            headerWidgetEntity = dineoutRestaurantCollectionCardData.header;
        }
        if ((i2 & 2) != 0) {
            dineoutRestaurantCollectionStyle = dineoutRestaurantCollectionCardData.style;
        }
        if ((i2 & 4) != 0) {
            containerStyleV2 = dineoutRestaurantCollectionCardData.containerStyle;
        }
        if ((i2 & 8) != 0) {
            list = dineoutRestaurantCollectionCardData.items;
        }
        if ((i2 & 16) != 0) {
            list2 = dineoutRestaurantCollectionCardData.tiles;
        }
        if ((i2 & 32) != 0) {
            list3 = dineoutRestaurantCollectionCardData.bigTiles;
        }
        if ((i2 & 64) != 0) {
            list4 = dineoutRestaurantCollectionCardData.banners;
        }
        if ((i2 & 128) != 0) {
            str = dineoutRestaurantCollectionCardData.widgetId;
        }
        if ((i2 & 256) != 0) {
            f2 = dineoutRestaurantCollectionCardData.itemSpacingDp;
        }
        if ((i2 & 512) != 0) {
            f3 = dineoutRestaurantCollectionCardData.lineSpacingDp;
        }
        if ((i2 & 1024) != 0) {
            analyticsData = dineoutRestaurantCollectionCardData.analyticsData;
        }
        float f4 = f3;
        AnalyticsData analyticsData2 = analyticsData;
        String str2 = str;
        float f5 = f2;
        List list5 = list3;
        List list6 = list4;
        List list7 = list2;
        ContainerStyleV2 containerStyleV3 = containerStyleV2;
        return dineoutRestaurantCollectionCardData.copy(headerWidgetEntity, dineoutRestaurantCollectionStyle, containerStyleV3, list, list7, list5, list6, str2, f5, f4, analyticsData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HeaderWidgetEntity getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final float getLineSpacingDp() {
        return this.lineSpacingDp;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DineoutRestaurantCollectionStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    @NotNull
    public final List<DineoutRestaurantCollectionItemData> component4() {
        return this.items;
    }

    @NotNull
    public final List<DineoutRestaurantSmallFlatTileData> component5() {
        return this.tiles;
    }

    @NotNull
    public final List<DineoutRestaurantBigTileData> component6() {
        return this.bigTiles;
    }

    @NotNull
    public final List<ContentBanner> component7() {
        return this.banners;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getItemSpacingDp() {
        return this.itemSpacingDp;
    }

    @NotNull
    public final DineoutRestaurantCollectionCardData copy(HeaderWidgetEntity header, DineoutRestaurantCollectionStyle style, ContainerStyleV2 containerStyle, @NotNull List<? extends DineoutRestaurantCollectionItemData> items, @NotNull List<DineoutRestaurantSmallFlatTileData> tiles, @NotNull List<DineoutRestaurantBigTileData> bigTiles, @NotNull List<ContentBanner> banners, @NotNull String widgetId, float itemSpacingDp, float lineSpacingDp, AnalyticsData analyticsData) {
        items.getClass();
        tiles.getClass();
        bigTiles.getClass();
        banners.getClass();
        widgetId.getClass();
        return new DineoutRestaurantCollectionCardData(header, style, containerStyle, items, tiles, bigTiles, banners, widgetId, itemSpacingDp, lineSpacingDp, analyticsData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutRestaurantCollectionCardData)) {
            return false;
        }
        DineoutRestaurantCollectionCardData dineoutRestaurantCollectionCardData = (DineoutRestaurantCollectionCardData) other;
        return Intrinsics.e(this.header, dineoutRestaurantCollectionCardData.header) && Intrinsics.e(this.style, dineoutRestaurantCollectionCardData.style) && Intrinsics.e(this.containerStyle, dineoutRestaurantCollectionCardData.containerStyle) && Intrinsics.e(this.items, dineoutRestaurantCollectionCardData.items) && Intrinsics.e(this.tiles, dineoutRestaurantCollectionCardData.tiles) && Intrinsics.e(this.bigTiles, dineoutRestaurantCollectionCardData.bigTiles) && Intrinsics.e(this.banners, dineoutRestaurantCollectionCardData.banners) && Intrinsics.e(this.widgetId, dineoutRestaurantCollectionCardData.widgetId) && Float.compare(this.itemSpacingDp, dineoutRestaurantCollectionCardData.itemSpacingDp) == 0 && Float.compare(this.lineSpacingDp, dineoutRestaurantCollectionCardData.lineSpacingDp) == 0 && Intrinsics.e(this.analyticsData, dineoutRestaurantCollectionCardData.analyticsData);
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final List<ContentBanner> getBanners() {
        return this.banners;
    }

    @NotNull
    public final List<DineoutRestaurantBigTileData> getBigTiles() {
        return this.bigTiles;
    }

    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    public final HeaderWidgetEntity getHeader() {
        return this.header;
    }

    public final float getItemSpacingDp() {
        return this.itemSpacingDp;
    }

    @NotNull
    public final List<DineoutRestaurantCollectionItemData> getItems() {
        return this.items;
    }

    public final float getLineSpacingDp() {
        return this.lineSpacingDp;
    }

    public final DineoutRestaurantCollectionStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final List<DineoutRestaurantSmallFlatTileData> getTiles() {
        return this.tiles;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        HeaderWidgetEntity headerWidgetEntity = this.header;
        int iHashCode = (headerWidgetEntity == null ? 0 : headerWidgetEntity.hashCode()) * 31;
        DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle = this.style;
        int iHashCode2 = (iHashCode + (dineoutRestaurantCollectionStyle == null ? 0 : dineoutRestaurantCollectionStyle.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        int iC = a1.c(this.lineSpacingDp, a1.c(this.itemSpacingDp, w.b(l.d(l.d(l.d(l.d((iHashCode2 + (containerStyleV2 == null ? 0 : containerStyleV2.hashCode())) * 31, 31, this.items), 31, this.tiles), 31, this.bigTiles), 31, this.banners), 31, this.widgetId), 31), 31);
        AnalyticsData analyticsData = this.analyticsData;
        return iC + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final List<DineoutRestaurantCollectionItemData> resolvedItems() {
        int i2;
        Object[] objArr;
        Object[] objArr2;
        List<DineoutRestaurantCollectionItemData> listJ0 = this.items;
        if (listJ0.isEmpty()) {
            List<DineoutRestaurantSmallFlatTileData> list = this.tiles;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            Iterator<T> it = list.iterator();
            while (true) {
                i2 = 2;
                DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle = null;
                objArr2 = 0;
                objArr = 0;
                Object[] objArr3 = 0;
                if (!it.hasNext()) {
                    break;
                }
                arrayList.add(new DineoutRestaurantCollectionItemData.SmallFlat((DineoutRestaurantSmallFlatTileData) it.next(), dineoutRestaurantCollectionStyle, i2, objArr3 == true ? 1 : 0));
            }
            List<DineoutRestaurantBigTileData> list2 = this.bigTiles;
            ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new DineoutRestaurantCollectionItemData.Large((DineoutRestaurantBigTileData) it2.next(), objArr == true ? 1 : 0, i2, objArr2 == true ? 1 : 0));
            }
            listJ0 = CollectionsKt.j0(arrayList2, arrayList);
        }
        return listJ0;
    }

    @NotNull
    public String toString() {
        HeaderWidgetEntity headerWidgetEntity = this.header;
        DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle = this.style;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        List<DineoutRestaurantCollectionItemData> list = this.items;
        List<DineoutRestaurantSmallFlatTileData> list2 = this.tiles;
        List<DineoutRestaurantBigTileData> list3 = this.bigTiles;
        List<ContentBanner> list4 = this.banners;
        String str = this.widgetId;
        float f2 = this.itemSpacingDp;
        float f3 = this.lineSpacingDp;
        AnalyticsData analyticsData = this.analyticsData;
        StringBuilder sb = new StringBuilder("DineoutRestaurantCollectionCardData(header=");
        sb.append(headerWidgetEntity);
        sb.append(", style=");
        sb.append(dineoutRestaurantCollectionStyle);
        sb.append(", containerStyle=");
        sb.append(containerStyleV2);
        sb.append(", items=");
        sb.append(list);
        sb.append(", tiles=");
        a.y(sb, list2, ", bigTiles=", list3, ", banners=");
        androidx.activity.a.B(sb, list4, ", widgetId=", str, ", itemSpacingDp=");
        a.x(sb, f2, ", lineSpacingDp=", f3, ", analyticsData=");
        return x0.m(sb, analyticsData, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DineoutRestaurantCollectionCardData(HeaderWidgetEntity headerWidgetEntity, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, ContainerStyleV2 containerStyleV2, @NotNull List<? extends DineoutRestaurantCollectionItemData> list, @NotNull List<DineoutRestaurantSmallFlatTileData> list2, @NotNull List<DineoutRestaurantBigTileData> list3, @NotNull List<ContentBanner> list4, @NotNull String str, float f2, float f3, AnalyticsData analyticsData) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        str.getClass();
        this.header = headerWidgetEntity;
        this.style = dineoutRestaurantCollectionStyle;
        this.containerStyle = containerStyleV2;
        this.items = list;
        this.tiles = list2;
        this.bigTiles = list3;
        this.banners = list4;
        this.widgetId = str;
        this.itemSpacingDp = f2;
        this.lineSpacingDp = f3;
        this.analyticsData = analyticsData;
    }

    public DineoutRestaurantCollectionCardData() {
        this(null, null, null, null, null, null, null, null, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 2047, null);
    }
}
