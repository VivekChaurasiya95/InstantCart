package in.swiggy.android.tejas.im.feature;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/im/feature/l;", "", "", "spinId", "Ljava/lang/String;", "getSpinId", "()Ljava/lang/String;", "", "podId", "Ljava/lang/Integer;", "getPodId", "()Ljava/lang/Integer;", "inStock", "getInStock", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class l {

    @SerializedName("in_stock")
    private final String inStock;

    @SerializedName("pod_id")
    private final Integer podId;

    @SerializedName("spin_id")
    private final String spinId;

    public l(String str, String str2, Integer num) {
        this.spinId = str;
        this.podId = num;
        this.inStock = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.spinId, lVar.spinId) && Intrinsics.e(this.podId, lVar.podId) && Intrinsics.e(this.inStock, lVar.inStock);
    }

    public final int hashCode() {
        String str = this.spinId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.podId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.inStock;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.spinId;
        Integer num = this.podId;
        return androidx.camera.camera2.internal.l.v(com.appsflyer.internal.k.m("ProductDiscoveryVariant(spinId=", str, ", podId=", ", inStock=", num), this.inStock, ")");
    }

    public l() {
        this(null, null, null);
    }
}
