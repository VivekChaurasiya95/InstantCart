package in.swiggy.android.tejas.feature.inappupi;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final RequestBody gstResponse;

    @NotNull
    private final String inAppUPIAccountsHash;

    public b(String str, RequestBody requestBody) {
        requestBody.getClass();
        this.gstResponse = requestBody;
        this.inAppUPIAccountsHash = str;
    }

    public final RequestBody a() {
        return this.gstResponse;
    }

    public final String b() {
        return this.inAppUPIAccountsHash;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.gstResponse, bVar.gstResponse) && Intrinsics.e(this.inAppUPIAccountsHash, bVar.inAppUPIAccountsHash);
    }

    public final int hashCode() {
        return this.inAppUPIAccountsHash.hashCode() + (this.gstResponse.hashCode() * 31);
    }

    public final String toString() {
        return "InAppUPISaveGstRequestParam(gstResponse=" + this.gstResponse + ", inAppUPIAccountsHash=" + this.inAppUPIAccountsHash + ")";
    }
}
