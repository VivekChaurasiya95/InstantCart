package in.swiggy.android.tejas.commons.listing.grid.model;

import com.google.android.gms.internal.ads.a;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010-\u001a\u00020.H\u0016J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000bHÆ\u0003JC\u00104\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u00105\u001a\u00020)2\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u00020.HÖ\u0001J\t\u00109\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u001aR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u001aR\u001c\u0010!\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u001aR\u001c\u0010$\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010*\"\u0004\b+\u0010,¨\u0006:"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridSimilarRestaurantSection;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "info", "", "Lin/swiggy/android/tejas/commons/feature/listing/restaurant/model/RestaurantEntity;", CollectionLinkProcessor.THEME, "", "collectionId", "widgetType", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;", "favouriteItemStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;)V", "getInfo", "()Ljava/util/List;", "getTheme", "()Ljava/lang/String;", "getCollectionId", "getWidgetType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;", "getFavouriteItemStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "anchorRestId", "getAnchorRestId", "setAnchorRestId", "(Ljava/lang/String;)V", "anchorTheme", "getAnchorTheme", "setAnchorTheme", "requestId", "getRequestId", "setRequestId", "widgetId", "getWidgetId", "setWidgetId", "expectedWidgetType", "getExpectedWidgetType", "setExpectedWidgetType", "(Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;)V", "isCached", "", "()Z", "setCached", "(Z)V", "getItemsCount", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridSimilarRestaurantSection extends GridWidgetItem {
    private String anchorRestId;
    private String anchorTheme;

    @NotNull
    private final String collectionId;
    private WidgetType expectedWidgetType;
    private final FavouriteItemStyle favouriteItemStyle;

    @NotNull
    private final List<RestaurantEntity> info;
    private boolean isCached;
    private String requestId;

    @NotNull
    private final String theme;
    private String widgetId;

    @NotNull
    private final WidgetType widgetType;

    /* JADX WARN: Multi-variable type inference failed */
    public GridSimilarRestaurantSection(@NotNull List<? extends RestaurantEntity> list, @NotNull String str, @NotNull String str2, @NotNull WidgetType widgetType, FavouriteItemStyle favouriteItemStyle) {
        list.getClass();
        str.getClass();
        str2.getClass();
        widgetType.getClass();
        this.info = list;
        this.theme = str;
        this.collectionId = str2;
        this.widgetType = widgetType;
        this.favouriteItemStyle = favouriteItemStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridSimilarRestaurantSection copy$default(GridSimilarRestaurantSection gridSimilarRestaurantSection, List list, String str, String str2, WidgetType widgetType, FavouriteItemStyle favouriteItemStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = gridSimilarRestaurantSection.info;
        }
        if ((i2 & 2) != 0) {
            str = gridSimilarRestaurantSection.theme;
        }
        if ((i2 & 4) != 0) {
            str2 = gridSimilarRestaurantSection.collectionId;
        }
        if ((i2 & 8) != 0) {
            widgetType = gridSimilarRestaurantSection.widgetType;
        }
        if ((i2 & 16) != 0) {
            favouriteItemStyle = gridSimilarRestaurantSection.favouriteItemStyle;
        }
        FavouriteItemStyle favouriteItemStyle2 = favouriteItemStyle;
        String str3 = str2;
        return gridSimilarRestaurantSection.copy(list, str, str3, widgetType, favouriteItemStyle2);
    }

    @NotNull
    public final List<RestaurantEntity> component1() {
        return this.info;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WidgetType getWidgetType() {
        return this.widgetType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FavouriteItemStyle getFavouriteItemStyle() {
        return this.favouriteItemStyle;
    }

    @NotNull
    public final GridSimilarRestaurantSection copy(@NotNull List<? extends RestaurantEntity> info, @NotNull String theme, @NotNull String collectionId, @NotNull WidgetType widgetType, FavouriteItemStyle favouriteItemStyle) {
        info.getClass();
        theme.getClass();
        collectionId.getClass();
        widgetType.getClass();
        return new GridSimilarRestaurantSection(info, theme, collectionId, widgetType, favouriteItemStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridSimilarRestaurantSection)) {
            return false;
        }
        GridSimilarRestaurantSection gridSimilarRestaurantSection = (GridSimilarRestaurantSection) other;
        return Intrinsics.e(this.info, gridSimilarRestaurantSection.info) && Intrinsics.e(this.theme, gridSimilarRestaurantSection.theme) && Intrinsics.e(this.collectionId, gridSimilarRestaurantSection.collectionId) && this.widgetType == gridSimilarRestaurantSection.widgetType && Intrinsics.e(this.favouriteItemStyle, gridSimilarRestaurantSection.favouriteItemStyle);
    }

    public final String getAnchorRestId() {
        return this.anchorRestId;
    }

    public final String getAnchorTheme() {
        return this.anchorTheme;
    }

    @NotNull
    public final String getCollectionId() {
        return this.collectionId;
    }

    public final WidgetType getExpectedWidgetType() {
        return this.expectedWidgetType;
    }

    public final FavouriteItemStyle getFavouriteItemStyle() {
        return this.favouriteItemStyle;
    }

    @NotNull
    public final List<RestaurantEntity> getInfo() {
        return this.info;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public int getItemsCount() {
        return this.info.size();
    }

    public final String getRequestId() {
        return this.requestId;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    public final WidgetType getWidgetType() {
        return this.widgetType;
    }

    public int hashCode() {
        int iHashCode = (this.widgetType.hashCode() + w.b(w.b(this.info.hashCode() * 31, 31, this.theme), 31, this.collectionId)) * 31;
        FavouriteItemStyle favouriteItemStyle = this.favouriteItemStyle;
        return iHashCode + (favouriteItemStyle == null ? 0 : favouriteItemStyle.hashCode());
    }

    /* JADX INFO: renamed from: isCached, reason: from getter */
    public final boolean getIsCached() {
        return this.isCached;
    }

    public final void setAnchorRestId(String str) {
        this.anchorRestId = str;
    }

    public final void setAnchorTheme(String str) {
        this.anchorTheme = str;
    }

    public final void setCached(boolean z) {
        this.isCached = z;
    }

    public final void setExpectedWidgetType(WidgetType widgetType) {
        this.expectedWidgetType = widgetType;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setWidgetId(String str) {
        this.widgetId = str;
    }

    @NotNull
    public String toString() {
        List<RestaurantEntity> list = this.info;
        String str = this.theme;
        String str2 = this.collectionId;
        WidgetType widgetType = this.widgetType;
        FavouriteItemStyle favouriteItemStyle = this.favouriteItemStyle;
        StringBuilder sbK = a.k("GridSimilarRestaurantSection(info=", ", theme=", str, list, ", collectionId=");
        sbK.append(str2);
        sbK.append(", widgetType=");
        sbK.append(widgetType);
        sbK.append(", favouriteItemStyle=");
        sbK.append(favouriteItemStyle);
        sbK.append(")");
        return sbK.toString();
    }
}
