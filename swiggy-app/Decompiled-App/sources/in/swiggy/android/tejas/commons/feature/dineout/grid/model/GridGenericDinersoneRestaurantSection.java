package in.swiggy.android.tejas.commons.feature.dineout.grid.model;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0019\u001a\u00020\u001aH\u0016J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JE\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u001aHÖ\u0001J\t\u0010&\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/GridGenericDinersoneRestaurantSection;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "widgetType", "Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DinersoneSectionType;", "restaurants", "", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DinersoneRestaurantEntity;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "collectionId", "", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DinersoneSectionType;Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;)V", "getWidgetType", "()Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DinersoneSectionType;", "getRestaurants", "()Ljava/util/List;", "getStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCollectionId", "()Ljava/lang/String;", "getItemsCount", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridGenericDinersoneRestaurantSection extends GridWidgetItem {
    private final String collectionId;
    private final CTA cta;

    @NotNull
    private final List<DinersoneRestaurantEntity> restaurants;

    @NotNull
    private final ItemStyle style;

    @NotNull
    private final DinersoneSectionType widgetType;

    public GridGenericDinersoneRestaurantSection(@NotNull DinersoneSectionType dinersoneSectionType, @NotNull List<DinersoneRestaurantEntity> list, @NotNull ItemStyle itemStyle, CTA cta, String str) {
        dinersoneSectionType.getClass();
        list.getClass();
        itemStyle.getClass();
        this.widgetType = dinersoneSectionType;
        this.restaurants = list;
        this.style = itemStyle;
        this.cta = cta;
        this.collectionId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridGenericDinersoneRestaurantSection copy$default(GridGenericDinersoneRestaurantSection gridGenericDinersoneRestaurantSection, DinersoneSectionType dinersoneSectionType, List list, ItemStyle itemStyle, CTA cta, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dinersoneSectionType = gridGenericDinersoneRestaurantSection.widgetType;
        }
        if ((i2 & 2) != 0) {
            list = gridGenericDinersoneRestaurantSection.restaurants;
        }
        if ((i2 & 4) != 0) {
            itemStyle = gridGenericDinersoneRestaurantSection.style;
        }
        if ((i2 & 8) != 0) {
            cta = gridGenericDinersoneRestaurantSection.cta;
        }
        if ((i2 & 16) != 0) {
            str = gridGenericDinersoneRestaurantSection.collectionId;
        }
        String str2 = str;
        ItemStyle itemStyle2 = itemStyle;
        return gridGenericDinersoneRestaurantSection.copy(dinersoneSectionType, list, itemStyle2, cta, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DinersoneSectionType getWidgetType() {
        return this.widgetType;
    }

    @NotNull
    public final List<DinersoneRestaurantEntity> component2() {
        return this.restaurants;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ItemStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    public final GridGenericDinersoneRestaurantSection copy(@NotNull DinersoneSectionType widgetType, @NotNull List<DinersoneRestaurantEntity> restaurants, @NotNull ItemStyle style, CTA cta, String collectionId) {
        widgetType.getClass();
        restaurants.getClass();
        style.getClass();
        return new GridGenericDinersoneRestaurantSection(widgetType, restaurants, style, cta, collectionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridGenericDinersoneRestaurantSection)) {
            return false;
        }
        GridGenericDinersoneRestaurantSection gridGenericDinersoneRestaurantSection = (GridGenericDinersoneRestaurantSection) other;
        return this.widgetType == gridGenericDinersoneRestaurantSection.widgetType && Intrinsics.e(this.restaurants, gridGenericDinersoneRestaurantSection.restaurants) && Intrinsics.e(this.style, gridGenericDinersoneRestaurantSection.style) && Intrinsics.e(this.cta, gridGenericDinersoneRestaurantSection.cta) && Intrinsics.e(this.collectionId, gridGenericDinersoneRestaurantSection.collectionId);
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final CTA getCta() {
        return this.cta;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public int getItemsCount() {
        return this.restaurants.size();
    }

    @NotNull
    public final List<DinersoneRestaurantEntity> getRestaurants() {
        return this.restaurants;
    }

    @NotNull
    public final ItemStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final DinersoneSectionType getWidgetType() {
        return this.widgetType;
    }

    public int hashCode() {
        int iHashCode = (this.style.hashCode() + l.d(this.widgetType.hashCode() * 31, 31, this.restaurants)) * 31;
        CTA cta = this.cta;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        String str = this.collectionId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        DinersoneSectionType dinersoneSectionType = this.widgetType;
        List<DinersoneRestaurantEntity> list = this.restaurants;
        ItemStyle itemStyle = this.style;
        CTA cta = this.cta;
        String str = this.collectionId;
        StringBuilder sb = new StringBuilder("GridGenericDinersoneRestaurantSection(widgetType=");
        sb.append(dinersoneSectionType);
        sb.append(", restaurants=");
        sb.append(list);
        sb.append(", style=");
        sb.append(itemStyle);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", collectionId=");
        return l.v(sb, str, ")");
    }

    public /* synthetic */ GridGenericDinersoneRestaurantSection(DinersoneSectionType dinersoneSectionType, List list, ItemStyle itemStyle, CTA cta, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(dinersoneSectionType, list, itemStyle, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : str);
    }
}
