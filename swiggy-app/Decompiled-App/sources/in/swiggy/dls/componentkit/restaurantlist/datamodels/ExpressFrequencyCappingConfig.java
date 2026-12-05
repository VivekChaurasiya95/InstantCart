package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000f"}, d2 = {"Lin/swiggy/dls/componentkit/restaurantlist/datamodels/ExpressFrequencyCappingConfig;", "Ljava/io/Serializable;", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "enabled", "days", "c", "e", "times", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "lottieUrl", "lottieDynamicKey", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ExpressFrequencyCappingConfig implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ExpressFrequencyCappingConfig f81829f = new ExpressFrequencyCappingConfig(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, "0", "1", "", "");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("enabled")
    private final String enabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("days")
    private final String days;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("times")
    private final String times;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("lottieUrl")
    private final String lottieUrl;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("lottie_dynamic_key")
    private final String lottieDynamicKey;

    public ExpressFrequencyCappingConfig(String str, String str2, String str3, String str4, String str5) {
        this.enabled = str;
        this.days = str2;
        this.times = str3;
        this.lottieUrl = str4;
        this.lottieDynamicKey = str5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDays() {
        return this.days;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLottieDynamicKey() {
        return this.lottieDynamicKey;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTimes() {
        return this.times;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExpressFrequencyCappingConfig)) {
            return false;
        }
        ExpressFrequencyCappingConfig expressFrequencyCappingConfig = (ExpressFrequencyCappingConfig) obj;
        return Intrinsics.e(this.enabled, expressFrequencyCappingConfig.enabled) && Intrinsics.e(this.days, expressFrequencyCappingConfig.days) && Intrinsics.e(this.times, expressFrequencyCappingConfig.times) && Intrinsics.e(this.lottieUrl, expressFrequencyCappingConfig.lottieUrl) && Intrinsics.e(this.lottieDynamicKey, expressFrequencyCappingConfig.lottieDynamicKey);
    }

    public final int hashCode() {
        String str = this.enabled;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.days;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.times;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lottieUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lottieDynamicKey;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = this.enabled;
        String str2 = this.days;
        String str3 = this.times;
        String str4 = this.lottieUrl;
        String str5 = this.lottieDynamicKey;
        StringBuilder sbW = defpackage.w.w("ExpressFrequencyCappingConfig(enabled=", str, ", days=", str2, ", times=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", lottieUrl=", str4, ", lottieDynamicKey=");
        return androidx.camera.camera2.internal.l.v(sbW, str5, ")");
    }

    public ExpressFrequencyCappingConfig() {
        this(null, null, null, null, null);
    }
}
