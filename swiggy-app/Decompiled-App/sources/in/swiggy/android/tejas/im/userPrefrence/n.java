package in.swiggy.android.tejas.im.userPrefrence;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/im/userPrefrence/n;", "", "", "productId", "Ljava/lang/String;", "getProductId", "()Ljava/lang/String;", "spinId", "getSpinId", "imageId", "getImageId", "cartQuantity", "getCartQuantity", "quantityDescription", "getQuantityDescription", "displayName", "getDisplayName", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class n {

    @SerializedName("cart_quantity")
    private final String cartQuantity;

    @SerializedName("display_name")
    private final String displayName;

    @SerializedName("image_id")
    private final String imageId;

    @SerializedName("product_id")
    @NotNull
    private final String productId;

    @SerializedName("quantity_description")
    private final String quantityDescription;

    @SerializedName("spin_id")
    @NotNull
    private final String spinId;

    public n(String str, String str2, String str3, String str4, String str5, String str6) {
        str.getClass();
        str2.getClass();
        this.productId = str;
        this.spinId = str2;
        this.imageId = str3;
        this.cartQuantity = str4;
        this.quantityDescription = str5;
        this.displayName = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.productId, nVar.productId) && Intrinsics.e(this.spinId, nVar.spinId) && Intrinsics.e(this.imageId, nVar.imageId) && Intrinsics.e(this.cartQuantity, nVar.cartQuantity) && Intrinsics.e(this.quantityDescription, nVar.quantityDescription) && Intrinsics.e(this.displayName, nVar.displayName);
    }

    public final int hashCode() {
        int iB = w.b(this.productId.hashCode() * 31, 31, this.spinId);
        String str = this.imageId;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cartQuantity;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.quantityDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.displayName;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.productId;
        String str2 = this.spinId;
        String str3 = this.imageId;
        String str4 = this.cartQuantity;
        String str5 = this.quantityDescription;
        String str6 = this.displayName;
        StringBuilder sbW = w.w("WishlistProductDetails(productId=", str, ", spinId=", str2, ", imageId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", cartQuantity=", str4, ", quantityDescription=");
        return androidx.camera.camera2.internal.l.w(sbW, str5, ", displayName=", str6, ")");
    }
}
