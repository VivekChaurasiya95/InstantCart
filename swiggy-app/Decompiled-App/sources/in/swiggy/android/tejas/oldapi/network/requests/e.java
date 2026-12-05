package in.swiggy.android.tejas.oldapi.network.requests;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/requests/e;", "", "Lin/swiggy/android/tejas/oldapi/network/requests/n;", "foodRequest", "Lin/swiggy/android/tejas/oldapi/network/requests/n;", "getFoodRequest", "()Lin/swiggy/android/tejas/oldapi/network/requests/n;", "setFoodRequest", "(Lin/swiggy/android/tejas/oldapi/network/requests/n;)V", "dashRequest", "getDashRequest", "setDashRequest", "", "", "appConfigList", "Ljava/util/List;", "getAppConfigList", "()Ljava/util/List;", "setAppConfigList", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("appConfigList")
    private List<String> appConfigList;

    @SerializedName("dash")
    private n dashRequest;

    @SerializedName("food")
    private n foodRequest;

    public e(n nVar, List list) {
        this.foodRequest = nVar;
        this.dashRequest = null;
        this.appConfigList = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.foodRequest, eVar.foodRequest) && Intrinsics.e(this.dashRequest, eVar.dashRequest) && Intrinsics.e(this.appConfigList, eVar.appConfigList);
    }

    public final int hashCode() {
        n nVar = this.foodRequest;
        int iHashCode = (nVar == null ? 0 : nVar.hashCode()) * 31;
        n nVar2 = this.dashRequest;
        int iHashCode2 = (iHashCode + (nVar2 == null ? 0 : nVar2.hashCode())) * 31;
        List<String> list = this.appConfigList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        n nVar = this.foodRequest;
        n nVar2 = this.dashRequest;
        List<String> list = this.appConfigList;
        StringBuilder sb = new StringBuilder("PostableAggregatedLaunchRequest(foodRequest=");
        sb.append(nVar);
        sb.append(", dashRequest=");
        sb.append(nVar2);
        sb.append(", appConfigList=");
        return a1.m(sb, list, ")");
    }

    public e() {
        this(null, null);
    }
}
