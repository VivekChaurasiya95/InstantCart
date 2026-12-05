package in.swiggy.android.tejas.feature.menu.freebieItem.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/freebieItem/model/c;", "", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/generic/datamodel/a;", "amount", "Lin/swiggy/android/tejas/generic/datamodel/a;", "getAmount", "()Lin/swiggy/android/tejas/generic/datamodel/a;", "minCartAmount", "a", "discountCap", "getDiscountCap", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("amount")
    private final in.swiggy.android.tejas.generic.datamodel.a amount;

    @SerializedName("discount_cap")
    private final in.swiggy.android.tejas.generic.datamodel.a discountCap;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("min_cart_amount")
    private final in.swiggy.android.tejas.generic.datamodel.a minCartAmount;

    public c(String str, in.swiggy.android.tejas.generic.datamodel.a aVar, in.swiggy.android.tejas.generic.datamodel.a aVar2, in.swiggy.android.tejas.generic.datamodel.a aVar3) {
        str.getClass();
        this.id = str;
        this.amount = aVar;
        this.minCartAmount = aVar2;
        this.discountCap = aVar3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final in.swiggy.android.tejas.generic.datamodel.a getMinCartAmount() {
        return this.minCartAmount;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.id, cVar.id) && Intrinsics.e(this.amount, cVar.amount) && Intrinsics.e(this.minCartAmount, cVar.minCartAmount) && Intrinsics.e(this.discountCap, cVar.discountCap);
    }

    public final int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        in.swiggy.android.tejas.generic.datamodel.a aVar = this.amount;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        in.swiggy.android.tejas.generic.datamodel.a aVar2 = this.minCartAmount;
        int iHashCode3 = (iHashCode2 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        in.swiggy.android.tejas.generic.datamodel.a aVar3 = this.discountCap;
        return iHashCode3 + (aVar3 != null ? aVar3.hashCode() : 0);
    }

    public final String toString() {
        return "MenuFreebieOffer(id=" + this.id + ", amount=" + this.amount + ", minCartAmount=" + this.minCartAmount + ", discountCap=" + this.discountCap + ")";
    }
}
