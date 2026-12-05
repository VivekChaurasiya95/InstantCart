package in.swiggy.android.tejas.feature.inappupi;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final RequestBody gstResponse;

    @NotNull
    private final JSONObject juspayGstResponse;

    public a(RequestBody requestBody, JSONObject jSONObject) {
        requestBody.getClass();
        this.gstResponse = requestBody;
        this.juspayGstResponse = jSONObject;
    }

    public final RequestBody a() {
        return this.gstResponse;
    }

    public final JSONObject b() {
        return this.juspayGstResponse;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.gstResponse, aVar.gstResponse) && Intrinsics.e(this.juspayGstResponse, aVar.juspayGstResponse);
    }

    public final int hashCode() {
        return this.juspayGstResponse.hashCode() + (this.gstResponse.hashCode() * 31);
    }

    public final String toString() {
        return "InAppUPIJuspayGstResponse(gstResponse=" + this.gstResponse + ", juspayGstResponse=" + this.juspayGstResponse + ")";
    }
}
