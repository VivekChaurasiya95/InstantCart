package in.swiggy.android.tejas.payment.model.juspaywallet;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R.\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/payment/model/juspaywallet/JuspayAuthTokenV3Response;", "Ljava/io/Serializable;", "", "", "", "Lin/swiggy/android/tejas/payment/model/juspaywallet/JuspayAuthTokenEntry;", "authTokens", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class JuspayAuthTokenV3Response implements Serializable {

    @SerializedName("auth_tokens")
    private final Map<String, List<JuspayAuthTokenEntry>> authTokens;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getAuthTokens() {
        return this.authTokens;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JuspayAuthTokenV3Response) && Intrinsics.e(this.authTokens, ((JuspayAuthTokenV3Response) obj).authTokens);
    }

    public final int hashCode() {
        Map<String, List<JuspayAuthTokenEntry>> map = this.authTokens;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        return "JuspayAuthTokenV3Response(authTokens=" + this.authTokens + ")";
    }
}
