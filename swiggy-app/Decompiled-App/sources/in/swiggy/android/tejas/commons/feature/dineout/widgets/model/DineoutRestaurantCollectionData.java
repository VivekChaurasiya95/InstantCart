package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.presentation.food.v2.ContentBanner;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderWidgetEntity;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00160\u000bJ\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bHÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bHÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bHÆ\u0003J\t\u00108\u001a\u00020\u0014HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00160\u000bHÆ\u0003J\t\u0010:\u001a\u00020\u0018HÆ\u0003J\t\u0010;\u001a\u00020\u0018HÆ\u0003J¥\u0001\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0018HÆ\u0001J\u0013\u0010=\u001a\u00020\u00052\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0019\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-¨\u0006B"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionData;", "", "header", "Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderWidgetEntity;", "renderHeaderOutsideScroll", "", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;", "containerStyle", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", FirebaseAnalytics.Param.ITEMS, "", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionItemData;", "tiles", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallFlatTileData;", "bigTiles", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantBigTileData;", "banners", "Lcom/swiggy/presentation/food/v2/ContentBanner;", "widgetId", "", "cards", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionCardData;", "itemSpacingDp", "", "lineSpacingDp", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderWidgetEntity;ZLin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;FF)V", "getHeader", "()Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderWidgetEntity;", "getRenderHeaderOutsideScroll", "()Z", "getStyle", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantCollectionStyle;", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "getItems", "()Ljava/util/List;", "getTiles", "getBigTiles", "getBanners", "getWidgetId", "()Ljava/lang/String;", "getCards", "getItemSpacingDp", "()F", "getLineSpacingDp", "resolvedCards", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutRestaurantCollectionData {

    @NotNull
    private final List<ContentBanner> banners;

    @NotNull
    private final List<DineoutRestaurantBigTileData> bigTiles;

    @NotNull
    private final List<DineoutRestaurantCollectionCardData> cards;
    private final ContainerStyleV2 containerStyle;
    private final HeaderWidgetEntity header;
    private final float itemSpacingDp;

    @NotNull
    private final List<DineoutRestaurantCollectionItemData> items;
    private final float lineSpacingDp;
    private final boolean renderHeaderOutsideScroll;
    private final DineoutRestaurantCollectionStyle style;

    @NotNull
    private final List<DineoutRestaurantSmallFlatTileData> tiles;

    @NotNull
    private final String widgetId;

    public DineoutRestaurantCollectionData(HeaderWidgetEntity headerWidgetEntity, boolean z, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, ContainerStyleV2 containerStyleV2, List list, List list2, List list3, List list4, String str, List list5, float f2, float f3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : headerWidgetEntity, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : dineoutRestaurantCollectionStyle, (i2 & 8) != 0 ? null : containerStyleV2, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? EmptyList.f87280a : list2, (i2 & 64) != 0 ? EmptyList.f87280a : list3, (i2 & 128) != 0 ? EmptyList.f87280a : list4, (i2 & 256) != 0 ? "" : str, (i2 & 512) != 0 ? EmptyList.f87280a : list5, (i2 & 1024) != 0 ? 0.0f : f2, (i2 & Barcode.FORMAT_PDF417) != 0 ? 0.0f : f3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DineoutRestaurantCollectionData copy$default(DineoutRestaurantCollectionData dineoutRestaurantCollectionData, HeaderWidgetEntity headerWidgetEntity, boolean z, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, ContainerStyleV2 containerStyleV2, List list, List list2, List list3, List list4, String str, List list5, float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            headerWidgetEntity = dineoutRestaurantCollectionData.header;
        }
        if ((i2 & 2) != 0) {
            z = dineoutRestaurantCollectionData.renderHeaderOutsideScroll;
        }
        if ((i2 & 4) != 0) {
            dineoutRestaurantCollectionStyle = dineoutRestaurantCollectionData.style;
        }
        if ((i2 & 8) != 0) {
            containerStyleV2 = dineoutRestaurantCollectionData.containerStyle;
        }
        if ((i2 & 16) != 0) {
            list = dineoutRestaurantCollectionData.items;
        }
        if ((i2 & 32) != 0) {
            list2 = dineoutRestaurantCollectionData.tiles;
        }
        if ((i2 & 64) != 0) {
            list3 = dineoutRestaurantCollectionData.bigTiles;
        }
        if ((i2 & 128) != 0) {
            list4 = dineoutRestaurantCollectionData.banners;
        }
        if ((i2 & 256) != 0) {
            str = dineoutRestaurantCollectionData.widgetId;
        }
        if ((i2 & 512) != 0) {
            list5 = dineoutRestaurantCollectionData.cards;
        }
        if ((i2 & 1024) != 0) {
            f2 = dineoutRestaurantCollectionData.itemSpacingDp;
        }
        if ((i2 & Barcode.FORMAT_PDF417) != 0) {
            f3 = dineoutRestaurantCollectionData.lineSpacingDp;
        }
        float f4 = f2;
        float f5 = f3;
        String str2 = str;
        List list6 = list5;
        List list7 = list3;
        List list8 = list4;
        List list9 = list;
        List list10 = list2;
        return dineoutRestaurantCollectionData.copy(headerWidgetEntity, z, dineoutRestaurantCollectionStyle, containerStyleV2, list9, list10, list7, list8, str2, list6, f4, f5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HeaderWidgetEntity getHeader() {
        return this.header;
    }

    @NotNull
    public final List<DineoutRestaurantCollectionCardData> component10() {
        return this.cards;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final float getItemSpacingDp() {
        return this.itemSpacingDp;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final float getLineSpacingDp() {
        return this.lineSpacingDp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getRenderHeaderOutsideScroll() {
        return this.renderHeaderOutsideScroll;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DineoutRestaurantCollectionStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    @NotNull
    public final List<DineoutRestaurantCollectionItemData> component5() {
        return this.items;
    }

    @NotNull
    public final List<DineoutRestaurantSmallFlatTileData> component6() {
        return this.tiles;
    }

    @NotNull
    public final List<DineoutRestaurantBigTileData> component7() {
        return this.bigTiles;
    }

    @NotNull
    public final List<ContentBanner> component8() {
        return this.banners;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    public final DineoutRestaurantCollectionData copy(HeaderWidgetEntity header, boolean renderHeaderOutsideScroll, DineoutRestaurantCollectionStyle style, ContainerStyleV2 containerStyle, @NotNull List<? extends DineoutRestaurantCollectionItemData> items, @NotNull List<DineoutRestaurantSmallFlatTileData> tiles, @NotNull List<DineoutRestaurantBigTileData> bigTiles, @NotNull List<ContentBanner> banners, @NotNull String widgetId, @NotNull List<DineoutRestaurantCollectionCardData> cards, float itemSpacingDp, float lineSpacingDp) {
        items.getClass();
        tiles.getClass();
        bigTiles.getClass();
        banners.getClass();
        widgetId.getClass();
        cards.getClass();
        return new DineoutRestaurantCollectionData(header, renderHeaderOutsideScroll, style, containerStyle, items, tiles, bigTiles, banners, widgetId, cards, itemSpacingDp, lineSpacingDp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutRestaurantCollectionData)) {
            return false;
        }
        DineoutRestaurantCollectionData dineoutRestaurantCollectionData = (DineoutRestaurantCollectionData) other;
        return Intrinsics.e(this.header, dineoutRestaurantCollectionData.header) && this.renderHeaderOutsideScroll == dineoutRestaurantCollectionData.renderHeaderOutsideScroll && Intrinsics.e(this.style, dineoutRestaurantCollectionData.style) && Intrinsics.e(this.containerStyle, dineoutRestaurantCollectionData.containerStyle) && Intrinsics.e(this.items, dineoutRestaurantCollectionData.items) && Intrinsics.e(this.tiles, dineoutRestaurantCollectionData.tiles) && Intrinsics.e(this.bigTiles, dineoutRestaurantCollectionData.bigTiles) && Intrinsics.e(this.banners, dineoutRestaurantCollectionData.banners) && Intrinsics.e(this.widgetId, dineoutRestaurantCollectionData.widgetId) && Intrinsics.e(this.cards, dineoutRestaurantCollectionData.cards) && Float.compare(this.itemSpacingDp, dineoutRestaurantCollectionData.itemSpacingDp) == 0 && Float.compare(this.lineSpacingDp, dineoutRestaurantCollectionData.lineSpacingDp) == 0;
    }

    @NotNull
    public final List<ContentBanner> getBanners() {
        return this.banners;
    }

    @NotNull
    public final List<DineoutRestaurantBigTileData> getBigTiles() {
        return this.bigTiles;
    }

    @NotNull
    public final List<DineoutRestaurantCollectionCardData> getCards() {
        return this.cards;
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

    public final boolean getRenderHeaderOutsideScroll() {
        return this.renderHeaderOutsideScroll;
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
        int iC = w.c((headerWidgetEntity == null ? 0 : headerWidgetEntity.hashCode()) * 31, 31, this.renderHeaderOutsideScroll);
        DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle = this.style;
        int iHashCode = (iC + (dineoutRestaurantCollectionStyle == null ? 0 : dineoutRestaurantCollectionStyle.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        return Float.hashCode(this.lineSpacingDp) + a1.c(this.itemSpacingDp, l.d(w.b(l.d(l.d(l.d(l.d((iHashCode + (containerStyleV2 != null ? containerStyleV2.hashCode() : 0)) * 31, 31, this.items), 31, this.tiles), 31, this.bigTiles), 31, this.banners), 31, this.widgetId), 31, this.cards), 31);
    }

    @NotNull
    public final List<DineoutRestaurantCollectionCardData> resolvedCards() {
        if (this.cards.isEmpty()) {
            return (this.items.isEmpty() && this.tiles.isEmpty() && this.bigTiles.isEmpty() && this.banners.isEmpty()) ? EmptyList.f87280a : z.c(new DineoutRestaurantCollectionCardData(this.header, this.style, this.containerStyle, this.items, this.tiles, this.bigTiles, this.banners, this.widgetId, this.itemSpacingDp, this.lineSpacingDp, null, 1024, null));
        }
        return this.cards;
    }

    @NotNull
    public String toString() {
        HeaderWidgetEntity headerWidgetEntity = this.header;
        boolean z = this.renderHeaderOutsideScroll;
        DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle = this.style;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        List<DineoutRestaurantCollectionItemData> list = this.items;
        List<DineoutRestaurantSmallFlatTileData> list2 = this.tiles;
        List<DineoutRestaurantBigTileData> list3 = this.bigTiles;
        List<ContentBanner> list4 = this.banners;
        String str = this.widgetId;
        List<DineoutRestaurantCollectionCardData> list5 = this.cards;
        float f2 = this.itemSpacingDp;
        float f3 = this.lineSpacingDp;
        StringBuilder sb = new StringBuilder("DineoutRestaurantCollectionData(header=");
        sb.append(headerWidgetEntity);
        sb.append(", renderHeaderOutsideScroll=");
        sb.append(z);
        sb.append(", style=");
        sb.append(dineoutRestaurantCollectionStyle);
        sb.append(", containerStyle=");
        sb.append(containerStyleV2);
        sb.append(", items=");
        a.y(sb, list, ", tiles=", list2, ", bigTiles=");
        a.y(sb, list3, ", banners=", list4, ", widgetId=");
        androidx.activity.a.A(sb, str, ", cards=", list5, ", itemSpacingDp=");
        return androidx.activity.a.m(sb, f2, ", lineSpacingDp=", f3, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DineoutRestaurantCollectionData(HeaderWidgetEntity headerWidgetEntity, boolean z, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, ContainerStyleV2 containerStyleV2, @NotNull List<? extends DineoutRestaurantCollectionItemData> list, @NotNull List<DineoutRestaurantSmallFlatTileData> list2, @NotNull List<DineoutRestaurantBigTileData> list3, @NotNull List<ContentBanner> list4, @NotNull String str, @NotNull List<DineoutRestaurantCollectionCardData> list5, float f2, float f3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        str.getClass();
        list5.getClass();
        this.header = headerWidgetEntity;
        this.renderHeaderOutsideScroll = z;
        this.style = dineoutRestaurantCollectionStyle;
        this.containerStyle = containerStyleV2;
        this.items = list;
        this.tiles = list2;
        this.bigTiles = list3;
        this.banners = list4;
        this.widgetId = str;
        this.cards = list5;
        this.itemSpacingDp = f2;
        this.lineSpacingDp = f3;
    }

    public DineoutRestaurantCollectionData() {
        this(null, false, null, null, null, null, null, null, null, null, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 4095, null);
    }
}
