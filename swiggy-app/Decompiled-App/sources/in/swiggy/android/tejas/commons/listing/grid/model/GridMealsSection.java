package in.swiggy.android.tejas.commons.listing.grid.model;

import com.google.android.gms.internal.ads.a;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003JO\u0010#\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u001cHÖ\u0001J\t\u0010)\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridMealsSection;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", FirebaseAnalytics.Param.ITEMS, "", "Lin/swiggy/android/tejas/commons/listing/grid/model/MealEntity;", CollectionLinkProcessor.THEME, "", "collectionId", "itemStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "type", "Lin/swiggy/android/tejas/commons/listing/grid/model/MealCollectionType;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/MealCollectionType;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "getItems", "()Ljava/util/List;", "getTheme", "()Ljava/lang/String;", "getCollectionId", "getItemStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "getType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/MealCollectionType;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getItemsCount", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridMealsSection extends GridWidgetItem {

    @NotNull
    private final String collectionId;
    private final CTA cta;
    private final FavouriteItemStyle itemStyle;

    @NotNull
    private final List<MealEntity> items;

    @NotNull
    private final String theme;

    @NotNull
    private final MealCollectionType type;

    public GridMealsSection(@NotNull List<MealEntity> list, @NotNull String str, @NotNull String str2, FavouriteItemStyle favouriteItemStyle, @NotNull MealCollectionType mealCollectionType, CTA cta) {
        list.getClass();
        str.getClass();
        str2.getClass();
        mealCollectionType.getClass();
        this.items = list;
        this.theme = str;
        this.collectionId = str2;
        this.itemStyle = favouriteItemStyle;
        this.type = mealCollectionType;
        this.cta = cta;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridMealsSection copy$default(GridMealsSection gridMealsSection, List list, String str, String str2, FavouriteItemStyle favouriteItemStyle, MealCollectionType mealCollectionType, CTA cta, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = gridMealsSection.items;
        }
        if ((i2 & 2) != 0) {
            str = gridMealsSection.theme;
        }
        if ((i2 & 4) != 0) {
            str2 = gridMealsSection.collectionId;
        }
        if ((i2 & 8) != 0) {
            favouriteItemStyle = gridMealsSection.itemStyle;
        }
        if ((i2 & 16) != 0) {
            mealCollectionType = gridMealsSection.type;
        }
        if ((i2 & 32) != 0) {
            cta = gridMealsSection.cta;
        }
        MealCollectionType mealCollectionType2 = mealCollectionType;
        CTA cta2 = cta;
        return gridMealsSection.copy(list, str, str2, favouriteItemStyle, mealCollectionType2, cta2);
    }

    @NotNull
    public final List<MealEntity> component1() {
        return this.items;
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

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FavouriteItemStyle getItemStyle() {
        return this.itemStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MealCollectionType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final GridMealsSection copy(@NotNull List<MealEntity> items, @NotNull String theme, @NotNull String collectionId, FavouriteItemStyle itemStyle, @NotNull MealCollectionType type, CTA cta) {
        items.getClass();
        theme.getClass();
        collectionId.getClass();
        type.getClass();
        return new GridMealsSection(items, theme, collectionId, itemStyle, type, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridMealsSection)) {
            return false;
        }
        GridMealsSection gridMealsSection = (GridMealsSection) other;
        return Intrinsics.e(this.items, gridMealsSection.items) && Intrinsics.e(this.theme, gridMealsSection.theme) && Intrinsics.e(this.collectionId, gridMealsSection.collectionId) && Intrinsics.e(this.itemStyle, gridMealsSection.itemStyle) && this.type == gridMealsSection.type && Intrinsics.e(this.cta, gridMealsSection.cta);
    }

    @NotNull
    public final String getCollectionId() {
        return this.collectionId;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final FavouriteItemStyle getItemStyle() {
        return this.itemStyle;
    }

    @NotNull
    public final List<MealEntity> getItems() {
        return this.items;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public int getItemsCount() {
        return this.items.size();
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    public final MealCollectionType getType() {
        return this.type;
    }

    public int hashCode() {
        int iB = w.b(w.b(this.items.hashCode() * 31, 31, this.theme), 31, this.collectionId);
        FavouriteItemStyle favouriteItemStyle = this.itemStyle;
        int iHashCode = (this.type.hashCode() + ((iB + (favouriteItemStyle == null ? 0 : favouriteItemStyle.hashCode())) * 31)) * 31;
        CTA cta = this.cta;
        return iHashCode + (cta != null ? cta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        List<MealEntity> list = this.items;
        String str = this.theme;
        String str2 = this.collectionId;
        FavouriteItemStyle favouriteItemStyle = this.itemStyle;
        MealCollectionType mealCollectionType = this.type;
        CTA cta = this.cta;
        StringBuilder sbK = a.k("GridMealsSection(items=", ", theme=", str, list, ", collectionId=");
        sbK.append(str2);
        sbK.append(", itemStyle=");
        sbK.append(favouriteItemStyle);
        sbK.append(", type=");
        sbK.append(mealCollectionType);
        sbK.append(", cta=");
        sbK.append(cta);
        sbK.append(")");
        return sbK.toString();
    }
}
