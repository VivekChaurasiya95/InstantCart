package in.swiggy.android.tejas.im.feature.model.cartdata;

import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016Jb\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0019\u0010\u0016¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/ItemInfo;", "", "quantity", "", "itemId", "", "spin", "productId", "itemPrice", "", "vmPrice", "flashSalePrice", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getItemId", "()Ljava/lang/String;", "getSpin", "getProductId", "getItemPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getVmPrice", "getFlashSalePrice", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lin/swiggy/android/tejas/im/feature/model/cartdata/ItemInfo;", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ItemInfo {

    @SerializedName("flashSalePrice")
    private final Double flashSalePrice;

    @SerializedName("itemId")
    private final String itemId;

    @SerializedName("itemPrice")
    private final Double itemPrice;

    @SerializedName("productId")
    private final String productId;

    @SerializedName("quantity")
    private final Integer quantity;

    @SerializedName("spin")
    private final String spin;

    @SerializedName("vmPrice")
    private final Double vmPrice;

    public /* synthetic */ ItemInfo(Integer num, String str, String str2, String str3, Double d2, Double d3, Double d4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : d2, (i2 & 32) != 0 ? null : d3, (i2 & 64) != 0 ? null : d4);
    }

    public static /* synthetic */ ItemInfo copy$default(ItemInfo itemInfo, Integer num, String str, String str2, String str3, Double d2, Double d3, Double d4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = itemInfo.quantity;
        }
        if ((i2 & 2) != 0) {
            str = itemInfo.itemId;
        }
        if ((i2 & 4) != 0) {
            str2 = itemInfo.spin;
        }
        if ((i2 & 8) != 0) {
            str3 = itemInfo.productId;
        }
        if ((i2 & 16) != 0) {
            d2 = itemInfo.itemPrice;
        }
        if ((i2 & 32) != 0) {
            d3 = itemInfo.vmPrice;
        }
        if ((i2 & 64) != 0) {
            d4 = itemInfo.flashSalePrice;
        }
        Double d5 = d3;
        Double d6 = d4;
        Double d7 = d2;
        String str4 = str2;
        return itemInfo.copy(num, str, str4, str3, d7, d5, d6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSpin() {
        return this.spin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getItemPrice() {
        return this.itemPrice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getVmPrice() {
        return this.vmPrice;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getFlashSalePrice() {
        return this.flashSalePrice;
    }

    @NotNull
    public final ItemInfo copy(Integer quantity, String itemId, String spin, String productId, Double itemPrice, Double vmPrice, Double flashSalePrice) {
        return new ItemInfo(quantity, itemId, spin, productId, itemPrice, vmPrice, flashSalePrice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemInfo)) {
            return false;
        }
        ItemInfo itemInfo = (ItemInfo) other;
        return Intrinsics.e(this.quantity, itemInfo.quantity) && Intrinsics.e(this.itemId, itemInfo.itemId) && Intrinsics.e(this.spin, itemInfo.spin) && Intrinsics.e(this.productId, itemInfo.productId) && Intrinsics.e(this.itemPrice, itemInfo.itemPrice) && Intrinsics.e(this.vmPrice, itemInfo.vmPrice) && Intrinsics.e(this.flashSalePrice, itemInfo.flashSalePrice);
    }

    public final Double getFlashSalePrice() {
        return this.flashSalePrice;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final Double getItemPrice() {
        return this.itemPrice;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final String getSpin() {
        return this.spin;
    }

    public final Double getVmPrice() {
        return this.vmPrice;
    }

    public int hashCode() {
        Integer num = this.quantity;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.itemId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.spin;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d2 = this.itemPrice;
        int iHashCode5 = (iHashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.vmPrice;
        int iHashCode6 = (iHashCode5 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.flashSalePrice;
        return iHashCode6 + (d4 != null ? d4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        Integer num = this.quantity;
        String str = this.itemId;
        String str2 = this.spin;
        String str3 = this.productId;
        Double d2 = this.itemPrice;
        Double d3 = this.vmPrice;
        Double d4 = this.flashSalePrice;
        StringBuilder sb = new StringBuilder("ItemInfo(quantity=");
        sb.append(num);
        sb.append(", itemId=");
        sb.append(str);
        sb.append(", spin=");
        a.z(sb, str2, ", productId=", str3, ", itemPrice=");
        sb.append(d2);
        sb.append(", vmPrice=");
        sb.append(d3);
        sb.append(", flashSalePrice=");
        sb.append(d4);
        sb.append(")");
        return sb.toString();
    }

    public ItemInfo(Integer num, String str, String str2, String str3, Double d2, Double d3, Double d4) {
        this.quantity = num;
        this.itemId = str;
        this.spin = str2;
        this.productId = str3;
        this.itemPrice = d2;
        this.vmPrice = d3;
        this.flashSalePrice = d4;
    }

    public ItemInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
