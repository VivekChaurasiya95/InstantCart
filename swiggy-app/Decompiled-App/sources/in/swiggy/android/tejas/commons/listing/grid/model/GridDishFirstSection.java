package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import com.swiggy.presentation.food.v2.DishCollectionType;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.feature.dishfirst.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001:\u0002XYB\u0087\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b%\u0010\u001eJ\u0010\u0010&\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b&\u0010\u001eJ\u0012\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b+\u0010\u001eJ\u0010\u0010,\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b,\u0010$J\u0010\u0010-\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b-\u0010\u001cJ\u0012\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b.\u0010\u001eJ\u0010\u0010/\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\b1\u00102J\u009e\u0001\u00103\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017HÆ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b5\u0010\u001eJ\u0010\u00106\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b6\u0010\u001cJ\u001a\u00109\u001a\u00020\u00072\b\u00108\u001a\u0004\u0018\u000107HÖ\u0003¢\u0006\u0004\b9\u0010:R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010;\u001a\u0004\b<\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010=\u001a\u0004\b>\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010?\u001a\u0004\b@\u0010$R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010A\u001a\u0004\bB\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bC\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010D\u001a\u0004\bE\u0010(R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010F\u001a\u0004\bG\u0010*R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010A\u001a\u0004\bH\u0010\u001e\"\u0004\bI\u0010JR\"\u0010\u0011\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010?\u001a\u0004\bK\u0010$\"\u0004\bL\u0010MR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010N\u001a\u0004\bO\u0010\u001c\"\u0004\bP\u0010QR$\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010A\u001a\u0004\bR\u0010\u001e\"\u0004\bS\u0010JR\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010T\u001a\u0004\bU\u00100R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010V\u001a\u0004\bW\u00102¨\u0006Z"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridDishFirstSection;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "", "Lin/swiggy/android/tejas/commons/feature/dishfirst/a;", FirebaseAnalytics.Param.ITEMS, "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;", "widgetType", "", "showMetaInfo", "", CollectionLinkProcessor.THEME, "collectionId", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "itemStyle", "Lcom/swiggy/presentation/food/v2/DishCollectionType;", "dishCollectionType", "menuCategoryIdentifier", "shouldSendWidgetImpression", "", "menuCategoryCount", "scrollIdentifier", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridDishFirstSection$DishFirstMetaInfo;", "dishFirstMetaInfo", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridDishFirstSection$Source;", "source", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;ZLjava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;Lcom/swiggy/presentation/food/v2/DishCollectionType;Ljava/lang/String;ZILjava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/GridDishFirstSection$DishFirstMetaInfo;Lin/swiggy/android/tejas/commons/listing/grid/model/GridDishFirstSection$Source;)V", "getItemsCount", "()I", "getTitle", "()Ljava/lang/String;", "component1", "()Ljava/util/List;", "component2", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;", "component3", "()Z", "component4", "component5", "component6", "()Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "component7", "()Lcom/swiggy/presentation/food/v2/DishCollectionType;", "component8", "component9", "component10", "component11", "component12", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridDishFirstSection$DishFirstMetaInfo;", "component13", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridDishFirstSection$Source;", "copy", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;ZLjava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;Lcom/swiggy/presentation/food/v2/DishCollectionType;Ljava/lang/String;ZILjava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/GridDishFirstSection$DishFirstMetaInfo;Lin/swiggy/android/tejas/commons/listing/grid/model/GridDishFirstSection$Source;)Lin/swiggy/android/tejas/commons/listing/grid/model/GridDishFirstSection;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getItems", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;", "getWidgetType", "Z", "getShowMetaInfo", "Ljava/lang/String;", "getTheme", "getCollectionId", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "getItemStyle", "Lcom/swiggy/presentation/food/v2/DishCollectionType;", "getDishCollectionType", "getMenuCategoryIdentifier", "setMenuCategoryIdentifier", "(Ljava/lang/String;)V", "getShouldSendWidgetImpression", "setShouldSendWidgetImpression", "(Z)V", "I", "getMenuCategoryCount", "setMenuCategoryCount", "(I)V", "getScrollIdentifier", "setScrollIdentifier", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridDishFirstSection$DishFirstMetaInfo;", "getDishFirstMetaInfo", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridDishFirstSection$Source;", "getSource", "DishFirstMetaInfo", "Source", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridDishFirstSection extends GridWidgetItem {

    @NotNull
    private final String collectionId;

    @NotNull
    private final DishCollectionType dishCollectionType;

    @NotNull
    private final DishFirstMetaInfo dishFirstMetaInfo;
    private final FavouriteItemStyle itemStyle;

    @NotNull
    private final List<a> items;
    private int menuCategoryCount;
    private String menuCategoryIdentifier;
    private String scrollIdentifier;
    private boolean shouldSendWidgetImpression;
    private final boolean showMetaInfo;

    @NotNull
    private final Source source;

    @NotNull
    private final String theme;

    @NotNull
    private final WidgetType widgetType;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridDishFirstSection$Source;", "", "<init>", "(Ljava/lang/String;I)V", "CATEGORY", "DEFAULT", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum Source {
        CATEGORY,
        DEFAULT;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ GridDishFirstSection(List list, WidgetType widgetType, boolean z, String str, String str2, FavouriteItemStyle favouriteItemStyle, DishCollectionType dishCollectionType, String str3, boolean z2, int i2, String str4, DishFirstMetaInfo dishFirstMetaInfo, Source source, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, widgetType, z, str, str2, favouriteItemStyle, dishCollectionType, (i3 & 128) != 0 ? null : str3, (i3 & 256) != 0 ? true : z2, (i3 & 512) != 0 ? 0 : i2, (i3 & 1024) != 0 ? null : str4, (i3 & Barcode.FORMAT_PDF417) != 0 ? new DishFirstMetaInfo(false, false, false, false, false, 31, null) : dishFirstMetaInfo, (i3 & 4096) != 0 ? Source.DEFAULT : source);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridDishFirstSection copy$default(GridDishFirstSection gridDishFirstSection, List list, WidgetType widgetType, boolean z, String str, String str2, FavouriteItemStyle favouriteItemStyle, DishCollectionType dishCollectionType, String str3, boolean z2, int i2, String str4, DishFirstMetaInfo dishFirstMetaInfo, Source source, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = gridDishFirstSection.items;
        }
        return gridDishFirstSection.copy(list, (i3 & 2) != 0 ? gridDishFirstSection.widgetType : widgetType, (i3 & 4) != 0 ? gridDishFirstSection.showMetaInfo : z, (i3 & 8) != 0 ? gridDishFirstSection.theme : str, (i3 & 16) != 0 ? gridDishFirstSection.collectionId : str2, (i3 & 32) != 0 ? gridDishFirstSection.itemStyle : favouriteItemStyle, (i3 & 64) != 0 ? gridDishFirstSection.dishCollectionType : dishCollectionType, (i3 & 128) != 0 ? gridDishFirstSection.menuCategoryIdentifier : str3, (i3 & 256) != 0 ? gridDishFirstSection.shouldSendWidgetImpression : z2, (i3 & 512) != 0 ? gridDishFirstSection.menuCategoryCount : i2, (i3 & 1024) != 0 ? gridDishFirstSection.scrollIdentifier : str4, (i3 & Barcode.FORMAT_PDF417) != 0 ? gridDishFirstSection.dishFirstMetaInfo : dishFirstMetaInfo, (i3 & 4096) != 0 ? gridDishFirstSection.source : source);
    }

    @NotNull
    public final List<a> component1() {
        return this.items;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getMenuCategoryCount() {
        return this.menuCategoryCount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getScrollIdentifier() {
        return this.scrollIdentifier;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final DishFirstMetaInfo getDishFirstMetaInfo() {
        return this.dishFirstMetaInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Source getSource() {
        return this.source;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WidgetType getWidgetType() {
        return this.widgetType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowMetaInfo() {
        return this.showMetaInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FavouriteItemStyle getItemStyle() {
        return this.itemStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DishCollectionType getDishCollectionType() {
        return this.dishCollectionType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMenuCategoryIdentifier() {
        return this.menuCategoryIdentifier;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getShouldSendWidgetImpression() {
        return this.shouldSendWidgetImpression;
    }

    @NotNull
    public final GridDishFirstSection copy(@NotNull List<a> items, @NotNull WidgetType widgetType, boolean showMetaInfo, @NotNull String theme, @NotNull String collectionId, FavouriteItemStyle itemStyle, @NotNull DishCollectionType dishCollectionType, String menuCategoryIdentifier, boolean shouldSendWidgetImpression, int menuCategoryCount, String scrollIdentifier, @NotNull DishFirstMetaInfo dishFirstMetaInfo, @NotNull Source source) {
        items.getClass();
        widgetType.getClass();
        theme.getClass();
        collectionId.getClass();
        dishCollectionType.getClass();
        dishFirstMetaInfo.getClass();
        source.getClass();
        return new GridDishFirstSection(items, widgetType, showMetaInfo, theme, collectionId, itemStyle, dishCollectionType, menuCategoryIdentifier, shouldSendWidgetImpression, menuCategoryCount, scrollIdentifier, dishFirstMetaInfo, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridDishFirstSection)) {
            return false;
        }
        GridDishFirstSection gridDishFirstSection = (GridDishFirstSection) other;
        return Intrinsics.e(this.items, gridDishFirstSection.items) && this.widgetType == gridDishFirstSection.widgetType && this.showMetaInfo == gridDishFirstSection.showMetaInfo && Intrinsics.e(this.theme, gridDishFirstSection.theme) && Intrinsics.e(this.collectionId, gridDishFirstSection.collectionId) && Intrinsics.e(this.itemStyle, gridDishFirstSection.itemStyle) && Intrinsics.e(this.dishCollectionType, gridDishFirstSection.dishCollectionType) && Intrinsics.e(this.menuCategoryIdentifier, gridDishFirstSection.menuCategoryIdentifier) && this.shouldSendWidgetImpression == gridDishFirstSection.shouldSendWidgetImpression && this.menuCategoryCount == gridDishFirstSection.menuCategoryCount && Intrinsics.e(this.scrollIdentifier, gridDishFirstSection.scrollIdentifier) && Intrinsics.e(this.dishFirstMetaInfo, gridDishFirstSection.dishFirstMetaInfo) && this.source == gridDishFirstSection.source;
    }

    @NotNull
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    public final DishCollectionType getDishCollectionType() {
        return this.dishCollectionType;
    }

    @NotNull
    public final DishFirstMetaInfo getDishFirstMetaInfo() {
        return this.dishFirstMetaInfo;
    }

    public final FavouriteItemStyle getItemStyle() {
        return this.itemStyle;
    }

    @NotNull
    public final List<a> getItems() {
        return this.items;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public int getItemsCount() {
        return this.items.size();
    }

    public final int getMenuCategoryCount() {
        return this.menuCategoryCount;
    }

    public final String getMenuCategoryIdentifier() {
        return this.menuCategoryIdentifier;
    }

    public final String getScrollIdentifier() {
        return this.scrollIdentifier;
    }

    public final boolean getShouldSendWidgetImpression() {
        return this.shouldSendWidgetImpression;
    }

    public final boolean getShowMetaInfo() {
        return this.showMetaInfo;
    }

    @NotNull
    public final Source getSource() {
        return this.source;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
    }

    public final String getTitle() {
        String str = this.menuCategoryIdentifier;
        if (str == null || str.length() == 0) {
            return null;
        }
        return this.menuCategoryIdentifier + " (" + this.menuCategoryCount + ")";
    }

    @NotNull
    public final WidgetType getWidgetType() {
        return this.widgetType;
    }

    public int hashCode() {
        int iB = w.b(w.b(w.c((this.widgetType.hashCode() + (this.items.hashCode() * 31)) * 31, 31, this.showMetaInfo), 31, this.theme), 31, this.collectionId);
        FavouriteItemStyle favouriteItemStyle = this.itemStyle;
        int iHashCode = (this.dishCollectionType.hashCode() + ((iB + (favouriteItemStyle == null ? 0 : favouriteItemStyle.hashCode())) * 31)) * 31;
        String str = this.menuCategoryIdentifier;
        int iB2 = l.b(this.menuCategoryCount, w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.shouldSendWidgetImpression), 31);
        String str2 = this.scrollIdentifier;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        return this.source.hashCode() + ((this.dishFirstMetaInfo.hashCode() + ((iB2 + iHashCode2) * 31)) * 31);
    }

    public final void setMenuCategoryCount(int i2) {
        this.menuCategoryCount = i2;
    }

    public final void setMenuCategoryIdentifier(String str) {
        this.menuCategoryIdentifier = str;
    }

    public final void setScrollIdentifier(String str) {
        this.scrollIdentifier = str;
    }

    public final void setShouldSendWidgetImpression(boolean z) {
        this.shouldSendWidgetImpression = z;
    }

    @NotNull
    public String toString() {
        List<a> list = this.items;
        WidgetType widgetType = this.widgetType;
        boolean z = this.showMetaInfo;
        String str = this.theme;
        String str2 = this.collectionId;
        FavouriteItemStyle favouriteItemStyle = this.itemStyle;
        DishCollectionType dishCollectionType = this.dishCollectionType;
        String str3 = this.menuCategoryIdentifier;
        boolean z2 = this.shouldSendWidgetImpression;
        int i2 = this.menuCategoryCount;
        String str4 = this.scrollIdentifier;
        DishFirstMetaInfo dishFirstMetaInfo = this.dishFirstMetaInfo;
        Source source = this.source;
        StringBuilder sb = new StringBuilder("GridDishFirstSection(items=");
        sb.append(list);
        sb.append(", widgetType=");
        sb.append(widgetType);
        sb.append(", showMetaInfo=");
        androidx.compose.ui.unit.a.B(sb, z, ", theme=", str, ", collectionId=");
        sb.append(str2);
        sb.append(", itemStyle=");
        sb.append(favouriteItemStyle);
        sb.append(", dishCollectionType=");
        sb.append(dishCollectionType);
        sb.append(", menuCategoryIdentifier=");
        sb.append(str3);
        sb.append(", shouldSendWidgetImpression=");
        h.C(sb, z2, ", menuCategoryCount=", i2, ", scrollIdentifier=");
        sb.append(str4);
        sb.append(", dishFirstMetaInfo=");
        sb.append(dishFirstMetaInfo);
        sb.append(", source=");
        sb.append(source);
        sb.append(")");
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridDishFirstSection$DishFirstMetaInfo;", "", "shouldShowRating", "", "shouldShowDescription", "shouldShowServeSize", "shouldShowRestaurantName", "shouldShowSla", "<init>", "(ZZZZZ)V", "getShouldShowRating", "()Z", "getShouldShowDescription", "getShouldShowServeSize", "getShouldShowRestaurantName", "getShouldShowSla", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DishFirstMetaInfo {
        private final boolean shouldShowDescription;
        private final boolean shouldShowRating;
        private final boolean shouldShowRestaurantName;
        private final boolean shouldShowServeSize;
        private final boolean shouldShowSla;

        public /* synthetic */ DishFirstMetaInfo(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? true : z, (i2 & 2) != 0 ? true : z2, (i2 & 4) != 0 ? true : z3, (i2 & 8) != 0 ? true : z4, (i2 & 16) != 0 ? true : z5);
        }

        public static /* synthetic */ DishFirstMetaInfo copy$default(DishFirstMetaInfo dishFirstMetaInfo, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = dishFirstMetaInfo.shouldShowRating;
            }
            if ((i2 & 2) != 0) {
                z2 = dishFirstMetaInfo.shouldShowDescription;
            }
            if ((i2 & 4) != 0) {
                z3 = dishFirstMetaInfo.shouldShowServeSize;
            }
            if ((i2 & 8) != 0) {
                z4 = dishFirstMetaInfo.shouldShowRestaurantName;
            }
            if ((i2 & 16) != 0) {
                z5 = dishFirstMetaInfo.shouldShowSla;
            }
            boolean z6 = z5;
            boolean z7 = z3;
            return dishFirstMetaInfo.copy(z, z2, z7, z4, z6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShouldShowRating() {
            return this.shouldShowRating;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShouldShowDescription() {
            return this.shouldShowDescription;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getShouldShowServeSize() {
            return this.shouldShowServeSize;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getShouldShowRestaurantName() {
            return this.shouldShowRestaurantName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getShouldShowSla() {
            return this.shouldShowSla;
        }

        @NotNull
        public final DishFirstMetaInfo copy(boolean shouldShowRating, boolean shouldShowDescription, boolean shouldShowServeSize, boolean shouldShowRestaurantName, boolean shouldShowSla) {
            return new DishFirstMetaInfo(shouldShowRating, shouldShowDescription, shouldShowServeSize, shouldShowRestaurantName, shouldShowSla);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DishFirstMetaInfo)) {
                return false;
            }
            DishFirstMetaInfo dishFirstMetaInfo = (DishFirstMetaInfo) other;
            return this.shouldShowRating == dishFirstMetaInfo.shouldShowRating && this.shouldShowDescription == dishFirstMetaInfo.shouldShowDescription && this.shouldShowServeSize == dishFirstMetaInfo.shouldShowServeSize && this.shouldShowRestaurantName == dishFirstMetaInfo.shouldShowRestaurantName && this.shouldShowSla == dishFirstMetaInfo.shouldShowSla;
        }

        public final boolean getShouldShowDescription() {
            return this.shouldShowDescription;
        }

        public final boolean getShouldShowRating() {
            return this.shouldShowRating;
        }

        public final boolean getShouldShowRestaurantName() {
            return this.shouldShowRestaurantName;
        }

        public final boolean getShouldShowServeSize() {
            return this.shouldShowServeSize;
        }

        public final boolean getShouldShowSla() {
            return this.shouldShowSla;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldShowSla) + w.c(w.c(w.c(Boolean.hashCode(this.shouldShowRating) * 31, 31, this.shouldShowDescription), 31, this.shouldShowServeSize), 31, this.shouldShowRestaurantName);
        }

        @NotNull
        public String toString() {
            boolean z = this.shouldShowRating;
            boolean z2 = this.shouldShowDescription;
            boolean z3 = this.shouldShowServeSize;
            boolean z4 = this.shouldShowRestaurantName;
            boolean z5 = this.shouldShowSla;
            StringBuilder sbQ = x0.q("DishFirstMetaInfo(shouldShowRating=", ", shouldShowDescription=", ", shouldShowServeSize=", z, z2);
            com.airbnb.lottie.compose.a.A(sbQ, z3, ", shouldShowRestaurantName=", z4, ", shouldShowSla=");
            return w.q(sbQ, z5, ")");
        }

        public DishFirstMetaInfo(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            this.shouldShowRating = z;
            this.shouldShowDescription = z2;
            this.shouldShowServeSize = z3;
            this.shouldShowRestaurantName = z4;
            this.shouldShowSla = z5;
        }

        public DishFirstMetaInfo() {
            this(false, false, false, false, false, 31, null);
        }
    }

    public GridDishFirstSection(@NotNull List<a> list, @NotNull WidgetType widgetType, boolean z, @NotNull String str, @NotNull String str2, FavouriteItemStyle favouriteItemStyle, @NotNull DishCollectionType dishCollectionType, String str3, boolean z2, int i2, String str4, @NotNull DishFirstMetaInfo dishFirstMetaInfo, @NotNull Source source) {
        list.getClass();
        widgetType.getClass();
        str.getClass();
        str2.getClass();
        dishCollectionType.getClass();
        dishFirstMetaInfo.getClass();
        source.getClass();
        this.items = list;
        this.widgetType = widgetType;
        this.showMetaInfo = z;
        this.theme = str;
        this.collectionId = str2;
        this.itemStyle = favouriteItemStyle;
        this.dishCollectionType = dishCollectionType;
        this.menuCategoryIdentifier = str3;
        this.shouldSendWidgetImpression = z2;
        this.menuCategoryCount = i2;
        this.scrollIdentifier = str4;
        this.dishFirstMetaInfo = dishFirstMetaInfo;
        this.source = source;
    }
}
