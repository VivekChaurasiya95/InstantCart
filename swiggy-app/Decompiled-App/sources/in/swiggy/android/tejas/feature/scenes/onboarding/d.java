package in.swiggy.android.tejas.feature.scenes.onboarding;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/feature/scenes/onboarding/d;", "", "Lin/swiggy/android/tejas/feature/scenes/onboarding/a;", "marketPlaceContext", "Lin/swiggy/android/tejas/feature/scenes/onboarding/a;", "getMarketPlaceContext", "()Lin/swiggy/android/tejas/feature/scenes/onboarding/a;", "Lin/swiggy/android/tejas/feature/scenes/onboarding/c;", "requestContext", "Lin/swiggy/android/tejas/feature/scenes/onboarding/c;", "getRequestContext", "()Lin/swiggy/android/tejas/feature/scenes/onboarding/c;", "", "Lin/swiggy/android/tejas/feature/scenes/onboarding/e;", "updateRequest", "Ljava/util/List;", "getUpdateRequest", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("market_place_context")
    @NotNull
    private final a marketPlaceContext;

    @SerializedName("request_context")
    @NotNull
    private final c requestContext;

    @SerializedName("update_request")
    @NotNull
    private final List<e> updateRequest;

    public d(a aVar, c cVar, ArrayList arrayList) {
        this.marketPlaceContext = aVar;
        this.requestContext = cVar;
        this.updateRequest = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.marketPlaceContext, dVar.marketPlaceContext) && Intrinsics.e(this.requestContext, dVar.requestContext) && Intrinsics.e(this.updateRequest, dVar.updateRequest);
    }

    public final int hashCode() {
        return this.updateRequest.hashCode() + ((this.requestContext.hashCode() + (this.marketPlaceContext.hashCode() * 31)) * 31);
    }

    public final String toString() {
        a aVar = this.marketPlaceContext;
        c cVar = this.requestContext;
        List<e> list = this.updateRequest;
        StringBuilder sb = new StringBuilder("UpdateProfileRequest(marketPlaceContext=");
        sb.append(aVar);
        sb.append(", requestContext=");
        sb.append(cVar);
        sb.append(", updateRequest=");
        return a1.m(sb, list, ")");
    }
}
