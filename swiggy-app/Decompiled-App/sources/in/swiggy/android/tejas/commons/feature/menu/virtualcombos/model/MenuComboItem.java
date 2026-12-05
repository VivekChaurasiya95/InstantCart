package in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ImageViewState;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.utils.b;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020!J\u0006\u0010#\u001a\u00020\u0003J\u0006\u0010$\u001a\u00020!J\u0006\u0010%\u001a\u00020\u0003J\r\u0010&\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010'J\u0006\u0010(\u001a\u00020\u0003J\u0006\u0010)\u001a\u00020\u0003J\u0006\u0010*\u001a\u00020\nJ\u0006\u0010+\u001a\u00020\u0003J\u0006\u0010,\u001a\u00020!J\u000e\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u001bJ\u0006\u0010/\u001a\u00020!J\u0006\u00100\u001a\u00020\u0003J\b\u00101\u001a\u00020\u0003H\u0016J\u0006\u0010\u001e\u001a\u000202J\u0006\u00103\u001a\u00020!J\u000e\u00104\u001a\u0002022\u0006\u00105\u001a\u00020!J\u0006\u00106\u001a\u00020!J\u0006\u00107\u001a\u00020\u0003J\u0006\u00108\u001a\u00020!J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÂ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010=\u001a\u00020\nHÂ\u0003J\t\u0010>\u001a\u00020\nHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\nHÂ\u0003¢\u0006\u0002\u0010'J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003Jz\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010CJ\u0013\u0010D\u001a\u00020!2\b\u0010E\u001a\u0004\u0018\u00010FHÖ\u0003J\t\u0010G\u001a\u00020\u001bHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0010\u0010\u0005\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\t\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\f\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u0004\u0018\u00010\n8\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006H"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/menu/virtualcombos/model/MenuComboItem;", "Ljava/io/Serializable;", "name", "", "id", "vegClassifier", FirebaseAnalytics.Param.ITEMS, "", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;", "price", "", "finalPrice", "savingText", "potentialDiscountedPrice", "menuFilterIds", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;DDLjava/lang/String;Ljava/lang/Double;Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getId", "getItems", "()Ljava/util/List;", "getFinalPrice", "()D", "Ljava/lang/Double;", "getMenuFilterIds", "newVegClassifier", "", "getNewVegClassifier", "()I", "setNewVegClassifier", "(I)V", "isVeg", "", "hasStrikePrice", "getComboPrice", "isComboPotentialDiscountedPriceCorrect", "getFormattedComboPotentialDiscountPrice", "getComboPotentialDiscountPrice", "()Ljava/lang/Double;", "getComboPriceWithStrikethrough", "getStrikePrice", "getComboPriceOnlyDigits", "getSavingText", "isCustomisable", "getImageUrl", "position", "isServiceable", "getCustomizationHash", "toString", "", "hasBigCard", "setCardType", "bigCard", "isImageAvailable", "getOutOfStockMessage", "isInStock", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;DDLjava/lang/String;Ljava/lang/Double;Ljava/util/List;)Lin/swiggy/android/tejas/commons/feature/menu/virtualcombos/model/MenuComboItem;", "equals", "other", "", "hashCode", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MenuComboItem implements Serializable {

    @SerializedName("final_price")
    private final double finalPrice;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("combo_items")
    @NotNull
    private final List<ListingMenuItem> items;

    @SerializedName("menu_filter_ids")
    private final List<String> menuFilterIds;

    @SerializedName("name")
    @NotNull
    private final String name;
    private int newVegClassifier;

    @SerializedName("potential_discounted_price")
    private final Double potentialDiscountedPrice;

    @SerializedName("price")
    private final double price;

    @SerializedName("saving_text")
    private final String savingText;

    @SerializedName("vegClassifier")
    @NotNull
    private final String vegClassifier;

    public MenuComboItem(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<ListingMenuItem> list, double d2, double d3, String str4, Double d4, List<String> list2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        this.name = str;
        this.id = str2;
        this.vegClassifier = str3;
        this.items = list;
        this.price = d2;
        this.finalPrice = d3;
        this.savingText = str4;
        this.potentialDiscountedPrice = d4;
        this.menuFilterIds = list2;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getVegClassifier() {
        return this.vegClassifier;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final String getSavingText() {
        return this.savingText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    private final Double getPotentialDiscountedPrice() {
        return this.potentialDiscountedPrice;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MenuComboItem copy$default(MenuComboItem menuComboItem, String str, String str2, String str3, List list, double d2, double d3, String str4, Double d4, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = menuComboItem.name;
        }
        if ((i2 & 2) != 0) {
            str2 = menuComboItem.id;
        }
        if ((i2 & 4) != 0) {
            str3 = menuComboItem.vegClassifier;
        }
        if ((i2 & 8) != 0) {
            list = menuComboItem.items;
        }
        if ((i2 & 16) != 0) {
            d2 = menuComboItem.price;
        }
        if ((i2 & 32) != 0) {
            d3 = menuComboItem.finalPrice;
        }
        if ((i2 & 64) != 0) {
            str4 = menuComboItem.savingText;
        }
        if ((i2 & 128) != 0) {
            d4 = menuComboItem.potentialDiscountedPrice;
        }
        if ((i2 & 256) != 0) {
            list2 = menuComboItem.menuFilterIds;
        }
        List list3 = list2;
        String str5 = str4;
        double d5 = d3;
        double d6 = d2;
        String str6 = str3;
        List list4 = list;
        return menuComboItem.copy(str, str2, str6, list4, d6, d5, str5, d4, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<ListingMenuItem> component4() {
        return this.items;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getFinalPrice() {
        return this.finalPrice;
    }

    public final List<String> component9() {
        return this.menuFilterIds;
    }

    @NotNull
    public final MenuComboItem copy(@NotNull String name, @NotNull String id, @NotNull String vegClassifier, @NotNull List<ListingMenuItem> items, double price, double finalPrice, String savingText, Double potentialDiscountedPrice, List<String> menuFilterIds) {
        name.getClass();
        id.getClass();
        vegClassifier.getClass();
        items.getClass();
        return new MenuComboItem(name, id, vegClassifier, items, price, finalPrice, savingText, potentialDiscountedPrice, menuFilterIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuComboItem)) {
            return false;
        }
        MenuComboItem menuComboItem = (MenuComboItem) other;
        return Intrinsics.e(this.name, menuComboItem.name) && Intrinsics.e(this.id, menuComboItem.id) && Intrinsics.e(this.vegClassifier, menuComboItem.vegClassifier) && Intrinsics.e(this.items, menuComboItem.items) && Double.compare(this.price, menuComboItem.price) == 0 && Double.compare(this.finalPrice, menuComboItem.finalPrice) == 0 && Intrinsics.e(this.savingText, menuComboItem.savingText) && Intrinsics.e(this.potentialDiscountedPrice, menuComboItem.potentialDiscountedPrice) && Intrinsics.e(this.menuFilterIds, menuComboItem.menuFilterIds);
    }

    public final Double getComboPotentialDiscountPrice() {
        return this.potentialDiscountedPrice;
    }

    @NotNull
    public final String getComboPrice() {
        double d2 = this.finalPrice;
        return d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? s.q(d2 / 100.0d) : s.q(this.price / 100.0d);
    }

    public final double getComboPriceOnlyDigits() {
        double d2 = this.finalPrice;
        return d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? d2 / 100.0d : this.price / 100.0d;
    }

    @NotNull
    public final String getComboPriceWithStrikethrough() {
        double d2 = this.finalPrice;
        return d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? s.s(d2 / 100.0d) : s.s(this.price / 100.0d);
    }

    @NotNull
    public final String getCustomizationHash() {
        String strA = b.a(null, this.id, null);
        strA.getClass();
        return strA;
    }

    public final double getFinalPrice() {
        return this.finalPrice;
    }

    @NotNull
    public final String getFormattedComboPotentialDiscountPrice() {
        Double d2 = this.potentialDiscountedPrice;
        return (d2 == null || d2.doubleValue() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? "" : s.q(this.potentialDiscountedPrice.doubleValue() / 100.0d);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImageUrl(int position) {
        if (this.items.size() <= position) {
            return "";
        }
        String str = this.items.get(position).getMenuItem().mImagePath;
        str.getClass();
        return str;
    }

    @NotNull
    public final List<ListingMenuItem> getItems() {
        return this.items;
    }

    public final List<String> getMenuFilterIds() {
        return this.menuFilterIds;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getNewVegClassifier() {
        return this.newVegClassifier;
    }

    @NotNull
    public final String getOutOfStockMessage() {
        String strM = "";
        for (ListingMenuItem listingMenuItem : this.items) {
            if (!listingMenuItem.getMenuItem().mIsInStock && strM.length() == 0) {
                strM = listingMenuItem.getMenuItem().m();
                strM.getClass();
            }
        }
        return strM;
    }

    @NotNull
    public final String getSavingText() {
        String str = this.savingText;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getStrikePrice() {
        return hasStrikePrice() ? s.q(this.price / 100.0d) : "";
    }

    public final boolean hasBigCard() {
        Iterator<T> it = this.items.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= ((ListingMenuItem) it.next()).getMenuItem().imageViewState == ImageViewState.IMAGE_VIEW_ENLARGED;
        }
        return z;
    }

    public final boolean hasStrikePrice() {
        double d2 = this.finalPrice;
        return d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d2 != this.price;
    }

    public int hashCode() {
        int iB = a1.b(this.finalPrice, a1.b(this.price, l.d(w.b(w.b(this.name.hashCode() * 31, 31, this.id), 31, this.vegClassifier), 31, this.items), 31), 31);
        String str = this.savingText;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Double d2 = this.potentialDiscountedPrice;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        List<String> list = this.menuFilterIds;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final boolean isComboPotentialDiscountedPriceCorrect() {
        Double d2 = this.potentialDiscountedPrice;
        return d2 != null && d2.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public final boolean isCustomisable() {
        Iterator<T> it = this.items.iterator();
        boolean zY = false;
        while (it.hasNext()) {
            zY |= ((ListingMenuItem) it.next()).getMenuItem().y();
        }
        return zY;
    }

    public final boolean isImageAvailable() {
        Iterator<T> it = this.items.iterator();
        boolean z = false;
        while (it.hasNext()) {
            String str = ((ListingMenuItem) it.next()).getMenuItem().mImagePath;
            z |= !(str == null || str.length() == 0);
        }
        return z;
    }

    public final boolean isInStock() {
        Iterator<T> it = this.items.iterator();
        boolean z = true;
        while (it.hasNext()) {
            z &= ((ListingMenuItem) it.next()).getMenuItem().mIsInStock;
        }
        return z;
    }

    public final boolean isServiceable() {
        boolean zU = true;
        for (ListingMenuItem listingMenuItem : this.items) {
            zU = zU & com.google.android.play.core.appupdate.b.U(listingMenuItem.getMenuItem().m()) & listingMenuItem.getRestaurant().q();
        }
        return zU;
    }

    public final boolean isVeg() {
        return Intrinsics.e(this.vegClassifier, MenuItem.VEG);
    }

    public final void setCardType(boolean bigCard) {
        for (ListingMenuItem listingMenuItem : this.items) {
            if (bigCard) {
                listingMenuItem.getMenuItem().imageViewState = ImageViewState.IMAGE_VIEW_ENLARGED;
            } else {
                listingMenuItem.getMenuItem().imageViewState = ImageViewState.IMAGE_VIEW_COLLAPSED;
            }
        }
    }

    public final void setNewVegClassifier() {
        if (MenuItem.NON_VEG.equals(this.vegClassifier)) {
            this.newVegClassifier |= 1;
        }
        if (MenuItem.VEG.equals(this.vegClassifier)) {
            this.newVegClassifier |= 2;
        }
        if (MenuItem.EGG.equals(this.vegClassifier)) {
            this.newVegClassifier |= 4;
        }
    }

    @NotNull
    public String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }

    public /* synthetic */ MenuComboItem(String str, String str2, String str3, List list, double d2, double d3, String str4, Double d4, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, list, d2, d3, str4, (i2 & 128) != 0 ? null : d4, (i2 & 256) != 0 ? null : list2);
    }

    public final void setNewVegClassifier(int i2) {
        this.newVegClassifier = i2;
    }
}
