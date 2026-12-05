package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/cart/x;", "", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "", "quantity", "I", "getQuantity", "()I", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class x {

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("quantity")
    private final int quantity;

    public x(String str, int i2) {
        str.getClass();
        this.id = str;
        this.quantity = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.e(this.id, xVar.id) && this.quantity == xVar.quantity;
    }

    public final int hashCode() {
        return Integer.hashCode(this.quantity) + (this.id.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.j(this.quantity, "MealCartId(id=", this.id, ", quantity=", ")");
    }

    public x() {
        this("", 0);
    }
}
