package in.swiggy.android.tejas.commons.feature;

import androidx.camera.camera2.internal.l;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/b;", "", "", AppsFlyerProperties.CURRENCY_CODE, "Ljava/lang/String;", "getCurrencyCode", "()Ljava/lang/String;", "", "nanos", "Ljava/lang/Integer;", "getNanos", "()Ljava/lang/Integer;", "units", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName(AppsFlyerProperties.CURRENCY_CODE)
    private final String currencyCode;

    @SerializedName("nanos")
    private final Integer nanos;

    @SerializedName("units")
    private final String units;

    public b(String str, String str2, Integer num) {
        this.currencyCode = str;
        this.nanos = num;
        this.units = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getUnits() {
        return this.units;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.currencyCode, bVar.currencyCode) && Intrinsics.e(this.nanos, bVar.nanos) && Intrinsics.e(this.units, bVar.units);
    }

    public final int hashCode() {
        String str = this.currencyCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.nanos;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.units;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.currencyCode;
        Integer num = this.nanos;
        return l.v(k.m("CurrencyInfo(currencyCode=", str, ", nanos=", ", units=", num), this.units, ")");
    }

    public b() {
        this(null, null, null);
    }
}
