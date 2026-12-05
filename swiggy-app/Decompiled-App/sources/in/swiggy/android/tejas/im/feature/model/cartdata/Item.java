package in.swiggy.android.tejas.im.feature.model.cartdata;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/Item;", "", "productId", "", "itemId", "quantity", "", "serviceLine", "meta", "Lin/swiggy/android/tejas/im/feature/model/cartdata/Meta;", "spin", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/Meta;Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getItemId", "getQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getServiceLine", "getMeta", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/Meta;", "getSpin", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/Meta;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/cartdata/Item;", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Item {

    @SerializedName("itemId")
    private final String itemId;

    @SerializedName("meta")
    private final Meta meta;

    @SerializedName("productId")
    private final String productId;

    @SerializedName("quantity")
    private final Integer quantity;

    @SerializedName("serviceLine")
    private final String serviceLine;

    @SerializedName("spin")
    private final String spin;

    public /* synthetic */ Item(String str, String str2, Integer num, String str3, Meta meta, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? new Meta(null, null, null, null, null, null, null, null, 255, null) : meta, (i2 & 32) != 0 ? null : str4);
    }

    public static /* synthetic */ Item copy$default(Item item, String str, String str2, Integer num, String str3, Meta meta, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = item.productId;
        }
        if ((i2 & 2) != 0) {
            str2 = item.itemId;
        }
        if ((i2 & 4) != 0) {
            num = item.quantity;
        }
        if ((i2 & 8) != 0) {
            str3 = item.serviceLine;
        }
        if ((i2 & 16) != 0) {
            meta = item.meta;
        }
        if ((i2 & 32) != 0) {
            str4 = item.spin;
        }
        Meta meta2 = meta;
        String str5 = str4;
        return item.copy(str, str2, num, str3, meta2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getServiceLine() {
        return this.serviceLine;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Meta getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSpin() {
        return this.spin;
    }

    @NotNull
    public final Item copy(String productId, String itemId, Integer quantity, String serviceLine, Meta meta, String spin) {
        return new Item(productId, itemId, quantity, serviceLine, meta, spin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Item)) {
            return false;
        }
        Item item = (Item) other;
        return Intrinsics.e(this.productId, item.productId) && Intrinsics.e(this.itemId, item.itemId) && Intrinsics.e(this.quantity, item.quantity) && Intrinsics.e(this.serviceLine, item.serviceLine) && Intrinsics.e(this.meta, item.meta) && Intrinsics.e(this.spin, item.spin);
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final String getServiceLine() {
        return this.serviceLine;
    }

    public final String getSpin() {
        return this.spin;
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itemId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.quantity;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.serviceLine;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Meta meta = this.meta;
        int iHashCode5 = (iHashCode4 + (meta == null ? 0 : meta.hashCode())) * 31;
        String str4 = this.spin;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.productId;
        String str2 = this.itemId;
        Integer num = this.quantity;
        String str3 = this.serviceLine;
        Meta meta = this.meta;
        String str4 = this.spin;
        StringBuilder sbW = w.w("Item(productId=", str, ", itemId=", str2, ", quantity=");
        a1.y(num, ", serviceLine=", str3, ", meta=", sbW);
        sbW.append(meta);
        sbW.append(", spin=");
        sbW.append(str4);
        sbW.append(")");
        return sbW.toString();
    }

    public Item(String str, String str2, Integer num, String str3, Meta meta, String str4) {
        this.productId = str;
        this.itemId = str2;
        this.quantity = num;
        this.serviceLine = str3;
        this.meta = meta;
        this.spin = str4;
    }

    public Item() {
        this(null, null, null, null, null, null, 63, null);
    }
}
