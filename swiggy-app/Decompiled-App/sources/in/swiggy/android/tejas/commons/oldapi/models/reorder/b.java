package in.swiggy.android.tejas.commons.oldapi.models.reorder;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.order.legacy.model.OrderAddon;
import in.swiggy.android.tejas.commons.feature.order.legacy.model.OrderVariation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u001a\u0010\u001d\u001a\u00020\u001c8\u0006X\u0087D¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u00168\u0006X\u0087D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\"\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\"\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*¨\u0006."}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/reorder/b;", "", "<init>", "()V", "", "quantity", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "", "itemPrice", "Ljava/lang/String;", "getItemPrice", "()Ljava/lang/String;", "id", "getId", "name", "getName", "cloudinaryImageId", "getCloudinaryImageId", "inStock", "getInStock", "", "isVeg", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "enabled", "getEnabled", "", "price", "D", "getPrice", "()D", "showPrice", "Z", "getShowPrice", "()Z", "", "Lin/swiggy/android/tejas/commons/feature/order/legacy/model/OrderVariation;", "variants", "Ljava/util/List;", "getVariants", "()Ljava/util/List;", "Lin/swiggy/android/tejas/commons/feature/order/legacy/model/OrderAddon;", "addons", "getAddons", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b {

    @SerializedName("addons")
    private final List<OrderAddon> addons;

    @SerializedName("cloudinaryImageId")
    private final String cloudinaryImageId;

    @SerializedName("enabled")
    private final Integer enabled;

    @SerializedName("id")
    private final Integer id;

    @SerializedName("inStock")
    private final Integer inStock;

    @SerializedName("veg")
    private final Boolean isVeg;

    @SerializedName("itemPrice")
    private final String itemPrice;

    @SerializedName("name")
    private final String name;

    @SerializedName("price")
    private final double price;

    @SerializedName("quantity")
    private final Integer quantity;

    @SerializedName("showPrice")
    private final boolean showPrice;

    @SerializedName("variants")
    private final List<OrderVariation> variants;

    public final HashMap a() {
        HashMap map = new HashMap();
        List<OrderAddon> list = this.addons;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                OrderAddon orderAddon = this.addons.get(i2);
                ArrayList arrayList = new ArrayList();
                String groupId = orderAddon.getGroupId();
                if (groupId != null) {
                    if (map.containsKey(groupId)) {
                        List list2 = (List) map.get(groupId);
                        if (list2 != null) {
                            arrayList.addAll(list2);
                        }
                        Addon addon = new Addon();
                        addon.mId = orderAddon.getChoiceId();
                        addon.mName = orderAddon.getName();
                        addon.mPrice = orderAddon.getPrice() * 100.0d;
                        arrayList.add(addon);
                        map.put(groupId, arrayList);
                    } else {
                        Addon addon2 = new Addon();
                        addon2.mId = orderAddon.getChoiceId();
                        addon2.mName = orderAddon.getName();
                        addon2.mPrice = orderAddon.getPrice() * 100.0d;
                        arrayList.add(addon2);
                        map.put(groupId, arrayList);
                    }
                }
            }
        }
        return map;
    }

    public final MenuItem b() {
        MenuItem menuItem = new MenuItem();
        menuItem.mId = String.valueOf(this.id);
        menuItem.D(this.price);
        Boolean bool = this.isVeg;
        menuItem.mIsVeg = bool != null ? bool.booleanValue() : false;
        menuItem.mName = this.name;
        return menuItem;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    public final HashMap d() {
        HashMap map = new HashMap();
        List<OrderVariation> list = this.variants;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                OrderVariation orderVariation = this.variants.get(i2);
                String groupId = orderVariation.getGroupId();
                if (groupId != null && !map.containsKey(groupId)) {
                    Variation variation = new Variation();
                    variation.mId = orderVariation.getVariationId();
                    variation.mName = orderVariation.getName();
                    variation.mPrice = orderVariation.getPrice();
                    map.put(groupId, variation);
                }
            }
        }
        return map;
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
