package in.swiggy.android.tejas.commons.oldapi.models.menu;

import androidx.camera.camera2.internal.l;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/menu/ComboItemInCart;", "Ljava/io/Serializable;", "", "comboId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "", "quantity", "I", "i", "()I", "k", "(I)V", "Lin/swiggy/android/tejas/commons/feature/menu/virtualcombos/model/MenuComboItem;", "item", "Lin/swiggy/android/tejas/commons/feature/menu/virtualcombos/model/MenuComboItem;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/commons/feature/menu/virtualcombos/model/MenuComboItem;", "setItem", "(Lin/swiggy/android/tejas/commons/feature/menu/virtualcombos/model/MenuComboItem;)V", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuItemInCart;", "Lkotlin/collections/ArrayList;", "comboItems", "Ljava/util/ArrayList;", "c", "()Ljava/util/ArrayList;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ComboItemInCart implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("combo_id")
    @NotNull
    private final String comboId;

    @SerializedName("combo_items")
    @NotNull
    private final ArrayList<MenuItemInCart> comboItems;

    @SerializedName("item")
    @NotNull
    private MenuComboItem item;

    @SerializedName("quantity")
    private int quantity;

    public ComboItemInCart(String str, int i2, MenuComboItem menuComboItem, ArrayList arrayList) {
        str.getClass();
        menuComboItem.getClass();
        arrayList.getClass();
        this.comboId = str;
        this.quantity = i2;
        this.item = menuComboItem;
        this.comboItems = arrayList;
        a();
    }

    public final String a() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (MenuItemInCart menuItemInCart : this.comboItems) {
            HashMap<String, List<Addon>> map3 = menuItemInCart.mAddons;
            map3.getClass();
            map.putAll(map3);
            Map<String, Variation> map4 = menuItemInCart.mVariants;
            map4.getClass();
            map2.putAll(map4);
        }
        String strA = in.swiggy.android.tejas.commons.oldapi.utils.b.a(map, this.comboId, map2);
        for (MenuItemInCart menuItemInCart2 : this.comboItems) {
            menuItemInCart2.comboId = this.comboId;
            menuItemInCart2.comboHash = strA;
            menuItemInCart2.comboInfoContainer.clear();
            List<b> list = menuItemInCart2.comboInfoContainer;
            String str = this.comboId;
            strA.getClass();
            list.add(new b(str, strA, this.quantity));
        }
        strA.getClass();
        return strA;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getComboId() {
        return this.comboId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ArrayList getComboItems() {
        return this.comboItems;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final MenuComboItem getItem() {
        return this.item;
    }

    public final double e() {
        double dH = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        for (MenuItemInCart menuItemInCart : this.comboItems) {
            dH += menuItemInCart.h() / ((double) (menuItemInCart.p() > 0 ? menuItemInCart.p() : 1));
        }
        return dH * ((double) this.quantity);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComboItemInCart)) {
            return false;
        }
        ComboItemInCart comboItemInCart = (ComboItemInCart) obj;
        return Intrinsics.e(this.comboId, comboItemInCart.comboId) && this.quantity == comboItemInCart.quantity && Intrinsics.e(this.item, comboItemInCart.item) && Intrinsics.e(this.comboItems, comboItemInCart.comboItems);
    }

    public final double f() {
        double dO = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        for (MenuItemInCart menuItemInCart : this.comboItems) {
            dO += menuItemInCart.o() / ((double) (menuItemInCart.p() > 0 ? menuItemInCart.p() : 1));
        }
        return dO * ((double) this.quantity);
    }

    public final double g() {
        double dL = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        for (MenuItemInCart menuItemInCart : this.comboItems) {
            dL += menuItemInCart.l() / ((double) (menuItemInCart.p() > 0 ? menuItemInCart.p() : 1));
        }
        return dL * ((double) this.quantity);
    }

    public final double h() {
        double dE = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        for (MenuItemInCart menuItemInCart : this.comboItems) {
            dE += menuItemInCart.e() / ((double) (menuItemInCart.p() > 0 ? menuItemInCart.p() : 1));
        }
        return dE * ((double) this.quantity);
    }

    public final int hashCode() {
        return this.comboItems.hashCode() + ((this.item.hashCode() + l.b(this.quantity, this.comboId.hashCode() * 31, 31)) * 31);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    public final int j() {
        return this.quantity;
    }

    public final void k(int i2) {
        this.quantity = i2;
    }

    public final String toString() {
        String str = this.comboId;
        int i2 = this.quantity;
        MenuComboItem menuComboItem = this.item;
        ArrayList<MenuItemInCart> arrayList = this.comboItems;
        StringBuilder sbR = androidx.activity.a.r(i2, "ComboItemInCart(comboId=", str, ", quantity=", ", item=");
        sbR.append(menuComboItem);
        sbR.append(", comboItems=");
        sbR.append(arrayList);
        sbR.append(")");
        return sbR.toString();
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ ComboItemInCart(String str, MenuComboItem menuComboItem, ArrayList arrayList) {
        this(str, 0, menuComboItem, arrayList);
    }
}
