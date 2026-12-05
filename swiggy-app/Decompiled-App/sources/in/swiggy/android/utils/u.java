package in.swiggy.android.utils;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\b\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/utils/u;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "enabledCities", "", "b", "I", "c", "()I", "radius", "halfCardMaxCountThreshold", "", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Z", "()Z", "shouldExcludeHomeWorkAddress", "foodcart-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("enabled_cities")
    @NotNull
    private final String enabledCities;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("radius")
    private final int radius;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("half_card_max_count")
    private final int halfCardMaxCountThreshold;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("should_exclude_home_work")
    private final boolean shouldExcludeHomeWorkAddress;

    public u(int i2) {
        this.enabledCities = "none";
        this.radius = 500;
        this.halfCardMaxCountThreshold = 1;
        this.shouldExcludeHomeWorkAddress = true;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEnabledCities() {
        return this.enabledCities;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getHalfCardMaxCountThreshold() {
        return this.halfCardMaxCountThreshold;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getRadius() {
        return this.radius;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getShouldExcludeHomeWorkAddress() {
        return this.shouldExcludeHomeWorkAddress;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.enabledCities, uVar.enabledCities) && this.radius == uVar.radius && this.halfCardMaxCountThreshold == uVar.halfCardMaxCountThreshold && this.shouldExcludeHomeWorkAddress == uVar.shouldExcludeHomeWorkAddress;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.shouldExcludeHomeWorkAddress) + androidx.camera.camera2.internal.l.b(this.halfCardMaxCountThreshold, androidx.camera.camera2.internal.l.b(this.radius, this.enabledCities.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        String str = this.enabledCities;
        int i2 = this.radius;
        int i3 = this.halfCardMaxCountThreshold;
        boolean z = this.shouldExcludeHomeWorkAddress;
        StringBuilder sbR = androidx.activity.a.r(i2, "OfoNudgeData(enabledCities=", str, ", radius=", ", halfCardMaxCountThreshold=");
        sbR.append(i3);
        sbR.append(", shouldExcludeHomeWorkAddress=");
        sbR.append(z);
        sbR.append(")");
        return sbR.toString();
    }

    public u() {
        this(0);
    }
}
