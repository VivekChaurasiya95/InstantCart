package in.swiggy.android.tejas.feature.order.model.network;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/m;", "", "Lin/swiggy/android/tejas/feature/order/model/network/n;", Constants.SessionReplay.OFFLINE_KEY_BODY, "Lin/swiggy/android/tejas/feature/order/model/network/n;", "a", "()Lin/swiggy/android/tejas/feature/order/model/network/n;", "setBody", "(Lin/swiggy/android/tejas/feature/order/model/network/n;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class m {

    @SerializedName(Constants.SessionReplay.OFFLINE_KEY_BODY)
    private n body;

    public m(n nVar) {
        this.body = nVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final n getBody() {
        return this.body;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Intrinsics.e(this.body, ((m) obj).body);
    }

    public final int hashCode() {
        n nVar = this.body;
        if (nVar == null) {
            return 0;
        }
        return nVar.hashCode();
    }

    public final String toString() {
        return "DashOrderResponse(body=" + this.body + ")";
    }
}
