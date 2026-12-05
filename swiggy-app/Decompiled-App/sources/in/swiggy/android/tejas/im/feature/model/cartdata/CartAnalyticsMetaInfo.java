package in.swiggy.android.tejas.im.feature.model.cartdata;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/CartAnalyticsMetaInfo;", "", "itemInfo", "Lin/swiggy/android/tejas/im/feature/model/cartdata/ItemInfo;", "inventoryInfo", "Lin/swiggy/android/tejas/im/feature/model/cartdata/InventoryInfo;", "actionType", "", "<init>", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/ItemInfo;Lin/swiggy/android/tejas/im/feature/model/cartdata/InventoryInfo;Ljava/lang/String;)V", "getItemInfo", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/ItemInfo;", "getInventoryInfo", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/InventoryInfo;", "getActionType", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CartAnalyticsMetaInfo {

    @SerializedName("actionType")
    private final String actionType;

    @SerializedName("inventoryInfo")
    private final InventoryInfo inventoryInfo;

    @SerializedName("itemInfo")
    private final ItemInfo itemInfo;

    public /* synthetic */ CartAnalyticsMetaInfo(ItemInfo itemInfo, InventoryInfo inventoryInfo, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : itemInfo, (i2 & 2) != 0 ? null : inventoryInfo, (i2 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ CartAnalyticsMetaInfo copy$default(CartAnalyticsMetaInfo cartAnalyticsMetaInfo, ItemInfo itemInfo, InventoryInfo inventoryInfo, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            itemInfo = cartAnalyticsMetaInfo.itemInfo;
        }
        if ((i2 & 2) != 0) {
            inventoryInfo = cartAnalyticsMetaInfo.inventoryInfo;
        }
        if ((i2 & 4) != 0) {
            str = cartAnalyticsMetaInfo.actionType;
        }
        return cartAnalyticsMetaInfo.copy(itemInfo, inventoryInfo, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ItemInfo getItemInfo() {
        return this.itemInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InventoryInfo getInventoryInfo() {
        return this.inventoryInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getActionType() {
        return this.actionType;
    }

    @NotNull
    public final CartAnalyticsMetaInfo copy(ItemInfo itemInfo, InventoryInfo inventoryInfo, String actionType) {
        return new CartAnalyticsMetaInfo(itemInfo, inventoryInfo, actionType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartAnalyticsMetaInfo)) {
            return false;
        }
        CartAnalyticsMetaInfo cartAnalyticsMetaInfo = (CartAnalyticsMetaInfo) other;
        return Intrinsics.e(this.itemInfo, cartAnalyticsMetaInfo.itemInfo) && Intrinsics.e(this.inventoryInfo, cartAnalyticsMetaInfo.inventoryInfo) && Intrinsics.e(this.actionType, cartAnalyticsMetaInfo.actionType);
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final InventoryInfo getInventoryInfo() {
        return this.inventoryInfo;
    }

    public final ItemInfo getItemInfo() {
        return this.itemInfo;
    }

    public int hashCode() {
        ItemInfo itemInfo = this.itemInfo;
        int iHashCode = (itemInfo == null ? 0 : itemInfo.hashCode()) * 31;
        InventoryInfo inventoryInfo = this.inventoryInfo;
        int iHashCode2 = (iHashCode + (inventoryInfo == null ? 0 : inventoryInfo.hashCode())) * 31;
        String str = this.actionType;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ItemInfo itemInfo = this.itemInfo;
        InventoryInfo inventoryInfo = this.inventoryInfo;
        String str = this.actionType;
        StringBuilder sb = new StringBuilder("CartAnalyticsMetaInfo(itemInfo=");
        sb.append(itemInfo);
        sb.append(", inventoryInfo=");
        sb.append(inventoryInfo);
        sb.append(", actionType=");
        return l.v(sb, str, ")");
    }

    public CartAnalyticsMetaInfo(ItemInfo itemInfo, InventoryInfo inventoryInfo, String str) {
        this.itemInfo = itemInfo;
        this.inventoryInfo = inventoryInfo;
        this.actionType = str;
    }

    public CartAnalyticsMetaInfo() {
        this(null, null, null, 7, null);
    }
}
