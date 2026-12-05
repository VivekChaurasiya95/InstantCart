package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003Ja\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\bHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantHighlightsData;", "", EntityTileTextContainer.TITLE, "", "contents", "", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TextIconData;", "rowCount", "", "colCount", "elements", "layout", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "restaurantHighlightsType", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantHighlightsType;", "<init>", "(Ljava/lang/String;Ljava/util/List;IILjava/util/List;Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantHighlightsType;)V", "getTitle", "()Ljava/lang/String;", "getContents", "()Ljava/util/List;", "getRowCount", "()I", "getColCount", "getElements", "getLayout", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "getRestaurantHighlightsType", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantHighlightsType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantHighlightsData {
    private final int colCount;

    @NotNull
    private final List<TextIconData> contents;
    private final List<String> elements;
    private final GridLayout layout;
    private final RestaurantHighlightsType restaurantHighlightsType;
    private final int rowCount;

    @NotNull
    private final String title;

    public RestaurantHighlightsData(@NotNull String str, @NotNull List<TextIconData> list, int i2, int i3, List<String> list2, GridLayout gridLayout, RestaurantHighlightsType restaurantHighlightsType) {
        str.getClass();
        list.getClass();
        this.title = str;
        this.contents = list;
        this.rowCount = i2;
        this.colCount = i3;
        this.elements = list2;
        this.layout = gridLayout;
        this.restaurantHighlightsType = restaurantHighlightsType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RestaurantHighlightsData copy$default(RestaurantHighlightsData restaurantHighlightsData, String str, List list, int i2, int i3, List list2, GridLayout gridLayout, RestaurantHighlightsType restaurantHighlightsType, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = restaurantHighlightsData.title;
        }
        if ((i4 & 2) != 0) {
            list = restaurantHighlightsData.contents;
        }
        if ((i4 & 4) != 0) {
            i2 = restaurantHighlightsData.rowCount;
        }
        if ((i4 & 8) != 0) {
            i3 = restaurantHighlightsData.colCount;
        }
        if ((i4 & 16) != 0) {
            list2 = restaurantHighlightsData.elements;
        }
        if ((i4 & 32) != 0) {
            gridLayout = restaurantHighlightsData.layout;
        }
        if ((i4 & 64) != 0) {
            restaurantHighlightsType = restaurantHighlightsData.restaurantHighlightsType;
        }
        GridLayout gridLayout2 = gridLayout;
        RestaurantHighlightsType restaurantHighlightsType2 = restaurantHighlightsType;
        List list3 = list2;
        int i5 = i2;
        return restaurantHighlightsData.copy(str, list, i5, i3, list3, gridLayout2, restaurantHighlightsType2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<TextIconData> component2() {
        return this.contents;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRowCount() {
        return this.rowCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getColCount() {
        return this.colCount;
    }

    public final List<String> component5() {
        return this.elements;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final GridLayout getLayout() {
        return this.layout;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final RestaurantHighlightsType getRestaurantHighlightsType() {
        return this.restaurantHighlightsType;
    }

    @NotNull
    public final RestaurantHighlightsData copy(@NotNull String title, @NotNull List<TextIconData> contents, int rowCount, int colCount, List<String> elements, GridLayout layout, RestaurantHighlightsType restaurantHighlightsType) {
        title.getClass();
        contents.getClass();
        return new RestaurantHighlightsData(title, contents, rowCount, colCount, elements, layout, restaurantHighlightsType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestaurantHighlightsData)) {
            return false;
        }
        RestaurantHighlightsData restaurantHighlightsData = (RestaurantHighlightsData) other;
        return Intrinsics.e(this.title, restaurantHighlightsData.title) && Intrinsics.e(this.contents, restaurantHighlightsData.contents) && this.rowCount == restaurantHighlightsData.rowCount && this.colCount == restaurantHighlightsData.colCount && Intrinsics.e(this.elements, restaurantHighlightsData.elements) && Intrinsics.e(this.layout, restaurantHighlightsData.layout) && this.restaurantHighlightsType == restaurantHighlightsData.restaurantHighlightsType;
    }

    public final int getColCount() {
        return this.colCount;
    }

    @NotNull
    public final List<TextIconData> getContents() {
        return this.contents;
    }

    public final List<String> getElements() {
        return this.elements;
    }

    public final GridLayout getLayout() {
        return this.layout;
    }

    public final RestaurantHighlightsType getRestaurantHighlightsType() {
        return this.restaurantHighlightsType;
    }

    public final int getRowCount() {
        return this.rowCount;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iB = l.b(this.colCount, l.b(this.rowCount, l.d(this.title.hashCode() * 31, 31, this.contents), 31), 31);
        List<String> list = this.elements;
        int iHashCode = (iB + (list == null ? 0 : list.hashCode())) * 31;
        GridLayout gridLayout = this.layout;
        int iHashCode2 = (iHashCode + (gridLayout == null ? 0 : gridLayout.hashCode())) * 31;
        RestaurantHighlightsType restaurantHighlightsType = this.restaurantHighlightsType;
        return iHashCode2 + (restaurantHighlightsType != null ? restaurantHighlightsType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        List<TextIconData> list = this.contents;
        int i2 = this.rowCount;
        int i3 = this.colCount;
        List<String> list2 = this.elements;
        GridLayout gridLayout = this.layout;
        RestaurantHighlightsType restaurantHighlightsType = this.restaurantHighlightsType;
        StringBuilder sbQ = a1.q("RestaurantHighlightsData(title=", str, ", contents=", list, ", rowCount=");
        l.B(i2, i3, ", colCount=", ", elements=", sbQ);
        sbQ.append(list2);
        sbQ.append(", layout=");
        sbQ.append(gridLayout);
        sbQ.append(", restaurantHighlightsType=");
        sbQ.append(restaurantHighlightsType);
        sbQ.append(")");
        return sbQ.toString();
    }

    public /* synthetic */ RestaurantHighlightsData(String str, List list, int i2, int i3, List list2, GridLayout gridLayout, RestaurantHighlightsType restaurantHighlightsType, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, i2, i3, (i4 & 16) != 0 ? null : list2, gridLayout, restaurantHighlightsType);
    }
}
