package in.swiggy.android.tejas.feature.egregiouscart.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/egregiouscart/model/a;", "", "", "isEnabled", "Z", "c", "()Z", "", "dataExpiryPeriodInHour", "I", "a", "()I", "maxSizeOfRxList", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("dataExpiryPeriodInHour")
    private final int dataExpiryPeriodInHour;

    @SerializedName("isEnabled")
    private final boolean isEnabled;

    @SerializedName("maxSizeOfRxList")
    private final int maxSizeOfRxList;

    public a(int i2) {
        this.isEnabled = true;
        this.dataExpiryPeriodInHour = 3;
        this.maxSizeOfRxList = 10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getDataExpiryPeriodInHour() {
        return this.dataExpiryPeriodInHour;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getMaxSizeOfRxList() {
        return this.maxSizeOfRxList;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.isEnabled == aVar.isEnabled && this.dataExpiryPeriodInHour == aVar.dataExpiryPeriodInHour && this.maxSizeOfRxList == aVar.maxSizeOfRxList;
    }

    public final int hashCode() {
        return Integer.hashCode(this.maxSizeOfRxList) + l.b(this.dataExpiryPeriodInHour, Boolean.hashCode(this.isEnabled) * 31, 31);
    }

    public final String toString() {
        boolean z = this.isEnabled;
        int i2 = this.dataExpiryPeriodInHour;
        return l.r(com.google.android.gms.internal.ads.a.i("EgregiousCartConfig(isEnabled=", ", dataExpiryPeriodInHour=", i2, ", maxSizeOfRxList=", z), this.maxSizeOfRxList, ")");
    }

    public a() {
        this(0);
    }
}
