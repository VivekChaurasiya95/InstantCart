package in.swiggy.android.tejas.commons.feature.listing.dish.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003BE\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/dish/model/MenuItemEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;", "Ljava/io/Serializable;", "data", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "widgetId", "", "showInTabLayout", "", "containerStyleV2", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/CategoryStyle;", "widgetType", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;ZLin/swiggy/android/tejas/commons/feature/listing/dish/model/CategoryStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;", "getWidgetId", "()Ljava/lang/String;", "getShowInTabLayout", "()Z", "setShowInTabLayout", "(Z)V", "getContainerStyleV2", "()Lin/swiggy/android/tejas/commons/feature/listing/dish/model/CategoryStyle;", "setContainerStyleV2", "(Lin/swiggy/android/tejas/commons/feature/listing/dish/model/CategoryStyle;)V", "getWidgetType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;", "setWidgetType", "(Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetType;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class MenuItemEntity extends ListingCardEntity<ListingMenuItem> implements Serializable {
    private CategoryStyle containerStyleV2;

    @NotNull
    private final ListingMenuItem data;
    private boolean showInTabLayout;

    @NotNull
    private final String widgetId;

    @NotNull
    private WidgetType widgetType;

    public /* synthetic */ MenuItemEntity(ListingMenuItem listingMenuItem, AnalyticsData analyticsData, String str, boolean z, CategoryStyle categoryStyle, WidgetType widgetType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(listingMenuItem, (i2 & 2) != 0 ? null : analyticsData, (i2 & 4) != 0 ? "null" : str, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : categoryStyle, (i2 & 32) != 0 ? WidgetType.INVALID : widgetType);
    }

    public final CategoryStyle getContainerStyleV2() {
        return this.containerStyleV2;
    }

    public final boolean getShowInTabLayout() {
        return this.showInTabLayout;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    public final WidgetType getWidgetType() {
        return this.widgetType;
    }

    public final void setContainerStyleV2(CategoryStyle categoryStyle) {
        this.containerStyleV2 = categoryStyle;
    }

    public final void setShowInTabLayout(boolean z) {
        this.showInTabLayout = z;
    }

    public final void setWidgetType(@NotNull WidgetType widgetType) {
        widgetType.getClass();
        this.widgetType = widgetType;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public ListingMenuItem getData() {
        return this.data;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuItemEntity(@NotNull ListingMenuItem listingMenuItem, AnalyticsData analyticsData, @NotNull String str, boolean z, CategoryStyle categoryStyle, @NotNull WidgetType widgetType) {
        super(analyticsData, null, false, null, 14, null);
        listingMenuItem.getClass();
        str.getClass();
        widgetType.getClass();
        this.data = listingMenuItem;
        this.widgetId = str;
        this.showInTabLayout = z;
        this.containerStyleV2 = categoryStyle;
        this.widgetType = widgetType;
    }
}
