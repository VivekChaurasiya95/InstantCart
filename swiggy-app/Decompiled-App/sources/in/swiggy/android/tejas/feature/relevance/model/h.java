package in.swiggy.android.tejas.feature.relevance.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/feature/relevance/model/h;", "", "", "itemId", "Ljava/lang/String;", "getItemId", "()Ljava/lang/String;", "", "count", "I", "getCount", "()I", "Lin/swiggy/android/tejas/feature/relevance/model/a;", "price", "Lin/swiggy/android/tejas/feature/relevance/model/a;", "getPrice", "()Lin/swiggy/android/tejas/feature/relevance/model/a;", "defaultVariantPrice", "getDefaultVariantPrice", "variantPrice", "getVariantPrice", "orderableItemId", "getOrderableItemId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    @SerializedName("count")
    private final int count;

    @SerializedName("default_variant_price")
    private final a defaultVariantPrice;

    @SerializedName("item_id")
    @NotNull
    private final String itemId;

    @SerializedName("orderable_item_id")
    private final String orderableItemId;

    @SerializedName("price")
    @NotNull
    private final a price;

    @SerializedName("variant_price")
    private final a variantPrice;

    public h(String str, int i2, a aVar, a aVar2, a aVar3, String str2) {
        str.getClass();
        this.itemId = str;
        this.count = i2;
        this.price = aVar;
        this.defaultVariantPrice = aVar2;
        this.variantPrice = aVar3;
        this.orderableItemId = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.itemId, hVar.itemId) && this.count == hVar.count && Intrinsics.e(this.price, hVar.price) && Intrinsics.e(this.defaultVariantPrice, hVar.defaultVariantPrice) && Intrinsics.e(this.variantPrice, hVar.variantPrice) && Intrinsics.e(this.orderableItemId, hVar.orderableItemId);
    }

    public final int hashCode() {
        int iHashCode = (this.price.hashCode() + l.b(this.count, this.itemId.hashCode() * 31, 31)) * 31;
        a aVar = this.defaultVariantPrice;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        a aVar2 = this.variantPrice;
        int iHashCode3 = (iHashCode2 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        String str = this.orderableItemId;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String str = this.itemId;
        int i2 = this.count;
        a aVar = this.price;
        a aVar2 = this.defaultVariantPrice;
        a aVar3 = this.variantPrice;
        String str2 = this.orderableItemId;
        StringBuilder sbR = androidx.activity.a.r(i2, "NudgeOfferItem(itemId=", str, ", count=", ", price=");
        sbR.append(aVar);
        sbR.append(", defaultVariantPrice=");
        sbR.append(aVar2);
        sbR.append(", variantPrice=");
        sbR.append(aVar3);
        sbR.append(", orderableItemId=");
        sbR.append(str2);
        sbR.append(")");
        return sbR.toString();
    }
}
