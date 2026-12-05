package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/l0;", "", "<init>", "()V", "", "mSwiggyOneAbuseBreach", "Z", "a", "()Z", "c", "(Z)V", "", "mSwiggyOneDeviceLimit", "Ljava/lang/String;", "b", "()Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class l0 {

    @SerializedName("swiggy_one_abuse_breach")
    private boolean mSwiggyOneAbuseBreach;

    @SerializedName("swiggy_one_device_limit")
    private String mSwiggyOneDeviceLimit;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getMSwiggyOneAbuseBreach() {
        return this.mSwiggyOneAbuseBreach;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMSwiggyOneDeviceLimit() {
        return this.mSwiggyOneDeviceLimit;
    }

    public final void c(boolean z) {
        this.mSwiggyOneAbuseBreach = z;
    }

    public final void d(String str) {
        this.mSwiggyOneDeviceLimit = str;
    }

    public final String toString() {
        return com.appsflyer.internal.k.h("UserLaunchData{mSwiggyOneAbuseBreach=", ", mSwiggyOneDeviceLimit='", this.mSwiggyOneDeviceLimit, this.mSwiggyOneAbuseBreach, "'}");
    }
}
