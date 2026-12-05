package in.swiggy.android.tejas.feature.order.legacy.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.order.legacy.model.OrderAddon;
import in.swiggy.android.tejas.commons.feature.order.legacy.model.OrderVariation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR*\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R$\u0010/\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u000e\u001a\u0004\b0\u0010\u0010\"\u0004\b1\u0010\u0012R$\u00102\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u000e\u001a\u0004\b3\u0010\u0010\"\u0004\b4\u0010\u0012R$\u00106\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010=\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lin/swiggy/android/tejas/feature/order/legacy/model/e;", "", "", "id", "I", "getId", "()I", "setId", "(I)V", "quantity", "getQuantity", "setQuantity", "", "menuItemName", "Ljava/lang/String;", "getMenuItemName", "()Ljava/lang/String;", "setMenuItemName", "(Ljava/lang/String;)V", "", "isVeg", "Z", "()Z", "setVeg", "(Z)V", "", "subtotal", "D", "getSubtotal", "()D", "setSubtotal", "(D)V", "packingCharges", "getPackingCharges", "setPackingCharges", "", "Lin/swiggy/android/tejas/commons/feature/order/legacy/model/OrderVariation;", "variants", "Ljava/util/List;", "getVariants", "()Ljava/util/List;", "setVariants", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/commons/feature/order/legacy/model/OrderAddon;", "addons", "getAddons", "setAddons", "rewardType", "getRewardType", "setRewardType", "itemType", "getItemType", "setItemType", "Lin/swiggy/android/tejas/feature/menu/c;", "itemAttributes", "Lin/swiggy/android/tejas/feature/menu/c;", "getItemAttributes", "()Lin/swiggy/android/tejas/feature/menu/c;", "setItemAttributes", "(Lin/swiggy/android/tejas/feature/menu/c;)V", "Lin/swiggy/android/tejas/feature/order/legacy/model/f;", "categoryDetails", "Lin/swiggy/android/tejas/feature/order/legacy/model/f;", "getCategoryDetails", "()Lin/swiggy/android/tejas/feature/order/legacy/model/f;", "setCategoryDetails", "(Lin/swiggy/android/tejas/feature/order/legacy/model/f;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName(alternate = {"itemId"}, value = "item_id")
    private int id = 0;

    @SerializedName("quantity")
    private int quantity = 0;

    @SerializedName("name")
    private String menuItemName = null;

    @SerializedName(alternate = {"isVeg"}, value = "is_veg")
    private boolean isVeg = false;

    @SerializedName("subtotal")
    private double subtotal = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName(alternate = {"packingCharges"}, value = "packing_charges")
    private double packingCharges = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;

    @SerializedName("variants")
    private List<OrderVariation> variants = null;

    @SerializedName("addons")
    private List<OrderAddon> addons = null;

    @SerializedName("rewardType")
    private String rewardType = null;

    @SerializedName(alternate = {"itemType"}, value = "item_type")
    private String itemType = null;

    @SerializedName(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES)
    private in.swiggy.android.tejas.feature.menu.c itemAttributes = null;

    @SerializedName(alternate = {"categoryDetails"}, value = "category_details")
    private f categoryDetails = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.id == eVar.id && this.quantity == eVar.quantity && Intrinsics.e(this.menuItemName, eVar.menuItemName) && this.isVeg == eVar.isVeg && Double.compare(this.subtotal, eVar.subtotal) == 0 && Double.compare(this.packingCharges, eVar.packingCharges) == 0 && Intrinsics.e(this.variants, eVar.variants) && Intrinsics.e(this.addons, eVar.addons) && Intrinsics.e(this.rewardType, eVar.rewardType) && Intrinsics.e(this.itemType, eVar.itemType) && Intrinsics.e(this.itemAttributes, eVar.itemAttributes) && Intrinsics.e(this.categoryDetails, eVar.categoryDetails);
    }

    public final int hashCode() {
        int iB = l.b(this.quantity, Integer.hashCode(this.id) * 31, 31);
        String str = this.menuItemName;
        int iB2 = a1.b(this.packingCharges, a1.b(this.subtotal, w.c((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.isVeg), 31), 31);
        List<OrderVariation> list = this.variants;
        int iHashCode = (iB2 + (list == null ? 0 : list.hashCode())) * 31;
        List<OrderAddon> list2 = this.addons;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.rewardType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemType;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        in.swiggy.android.tejas.feature.menu.c cVar = this.itemAttributes;
        int iHashCode5 = (iHashCode4 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        f fVar = this.categoryDetails;
        return iHashCode5 + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        int i2 = this.id;
        int i3 = this.quantity;
        String str = this.menuItemName;
        boolean z = this.isVeg;
        double d2 = this.subtotal;
        double d3 = this.packingCharges;
        List<OrderVariation> list = this.variants;
        List<OrderAddon> list2 = this.addons;
        String str2 = this.rewardType;
        String str3 = this.itemType;
        in.swiggy.android.tejas.feature.menu.c cVar = this.itemAttributes;
        f fVar = this.categoryDetails;
        StringBuilder sbU = w.u("OrderItem(id=", ", quantity=", i2, i3, ", menuItemName=");
        androidx.compose.ui.unit.a.A(sbU, str, ", isVeg=", z, ", subtotal=");
        sbU.append(d2);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbU, ", packingCharges=", d3, ", variants=");
        com.google.android.gms.internal.ads.a.y(sbU, list, ", addons=", list2, ", rewardType=");
        androidx.compose.ui.unit.a.z(sbU, str2, ", itemType=", str3, ", itemAttributes=");
        sbU.append(cVar);
        sbU.append(", categoryDetails=");
        sbU.append(fVar);
        sbU.append(")");
        return sbU.toString();
    }
}
