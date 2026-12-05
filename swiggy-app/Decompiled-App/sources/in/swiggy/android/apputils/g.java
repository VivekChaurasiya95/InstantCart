package in.swiggy.android.apputils;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/apputils/g;", "", "", "a", "Ljava/lang/String;", "getAppVersioncode", "()Ljava/lang/String;", "setAppVersioncode", "(Ljava/lang/String;)V", "appVersioncode", "b", "getOsVersion", "setOsVersion", AnalyticsAttribute.OS_VERSION_ATTRIBUTE, "c", "getMake", "setMake", "make", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getModel", "setModel", "model", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("appVersioncode")
    private String appVersioncode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(AnalyticsAttribute.OS_VERSION_ATTRIBUTE)
    private String osVersion;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("Make")
    private String make;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("Model")
    private String model;

    public g(String str, String str2, String str3, String str4) {
        this.appVersioncode = str;
        this.osVersion = str2;
        this.make = str3;
        this.model = str4;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == null || !(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (com.bumptech.glide.d.a0(gVar.appVersioncode) && com.bumptech.glide.d.a0(gVar.osVersion) && com.bumptech.glide.d.a0(gVar.make) && com.bumptech.glide.d.a0(gVar.model)) {
            return false;
        }
        if (androidx.transition.h.N(this.appVersioncode, gVar.appVersioncode) && (str4 = this.appVersioncode) != null && !str4.equalsIgnoreCase(gVar.appVersioncode)) {
            return false;
        }
        if (androidx.transition.h.N(this.osVersion, gVar.osVersion) && (str3 = this.osVersion) != null && !str3.equalsIgnoreCase(gVar.osVersion)) {
            return false;
        }
        if (!androidx.transition.h.N(this.make, gVar.make) || (str2 = this.make) == null || str2.equalsIgnoreCase(gVar.make)) {
            return !androidx.transition.h.N(this.model, gVar.model) || (str = this.model) == null || str.equalsIgnoreCase(gVar.model);
        }
        return false;
    }

    public final String toString() {
        String strC = kotlin.jvm.internal.m.t().c(this);
        strC.getClass();
        return strC;
    }

    public g() {
        this(null, null, null, null);
    }
}
