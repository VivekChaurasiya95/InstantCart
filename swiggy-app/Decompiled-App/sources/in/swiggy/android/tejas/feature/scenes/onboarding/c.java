package in.swiggy.android.tejas.feature.scenes.onboarding;

import androidx.camera.camera2.internal.l;
import com.appsflyer.AppsFlyerProperties;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/feature/scenes/onboarding/c;", "", "", AppsFlyerProperties.CHANNEL, "Ljava/lang/String;", "getChannel", "()Ljava/lang/String;", "clientId", "getClientId", "idempotencyId", "getIdempotencyId", "requestId", "getRequestId", "requestTime", "getRequestTime", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName(AppsFlyerProperties.CHANNEL)
    @NotNull
    private final String channel;

    @SerializedName(PaymentConstants.CLIENT_ID)
    @NotNull
    private final String clientId;

    @SerializedName("idempotency_id")
    @NotNull
    private final String idempotencyId;

    @SerializedName(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)
    private final String requestId;

    @SerializedName("request_time")
    @NotNull
    private final String requestTime;

    public c(String str, String str2, String str3) {
        str.getClass();
        this.channel = "CHANNEL_SWIGGY";
        this.clientId = "android-consumer-app";
        this.idempotencyId = str;
        this.requestId = str2;
        this.requestTime = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.channel, cVar.channel) && Intrinsics.e(this.clientId, cVar.clientId) && Intrinsics.e(this.idempotencyId, cVar.idempotencyId) && Intrinsics.e(this.requestId, cVar.requestId) && Intrinsics.e(this.requestTime, cVar.requestTime);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.channel.hashCode() * 31, 31, this.clientId), 31, this.idempotencyId);
        String str = this.requestId;
        return this.requestTime.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.channel;
        String str2 = this.clientId;
        String str3 = this.idempotencyId;
        String str4 = this.requestId;
        String str5 = this.requestTime;
        StringBuilder sbW = w.w("RequestContext(channel=", str, ", clientId=", str2, ", idempotencyId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", requestId=", str4, ", requestTime=");
        return l.v(sbW, str5, ")");
    }
}
