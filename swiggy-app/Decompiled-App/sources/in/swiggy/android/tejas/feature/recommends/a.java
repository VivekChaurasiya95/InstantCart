package in.swiggy.android.tejas.feature.recommends;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0005\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0005\u001a\u0004\b\u0019\u0010\u0007\"\u0004\b\u001a\u0010\t¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/feature/recommends/a;", "", "", "Lin/swiggy/android/tejas/feature/recommends/e;", "bounds", "Ljava/util/List;", "a", "()Ljava/util/List;", "setBounds", "(Ljava/util/List;)V", "", "longName", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setLongName", "(Ljava/lang/String;)V", "shortName", "c", "setShortName", "types", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setTypes", "Lin/swiggy/android/tejas/feature/recommends/f;", "components", "getComponents", "setComponents", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("bounds")
    private List<e> bounds = null;

    @SerializedName("long_name")
    private String longName = null;

    @SerializedName("short_name")
    private String shortName = null;

    @SerializedName("types")
    private List<String> types = null;

    @SerializedName("components")
    private List<f> components = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getBounds() {
        return this.bounds;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLongName() {
        return this.longName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getShortName() {
        return this.shortName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getTypes() {
        return this.types;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.bounds, aVar.bounds) && Intrinsics.e(this.longName, aVar.longName) && Intrinsics.e(this.shortName, aVar.shortName) && Intrinsics.e(this.types, aVar.types) && Intrinsics.e(this.components, aVar.components);
    }

    public final int hashCode() {
        List<e> list = this.bounds;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.longName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shortName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list2 = this.types;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<f> list3 = this.components;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        List<e> list = this.bounds;
        String str = this.longName;
        String str2 = this.shortName;
        List<String> list2 = this.types;
        List<f> list3 = this.components;
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("RecommendsAddressComponents(bounds=", ", longName=", str, list, ", shortName=");
        androidx.activity.a.A(sbK, str2, ", types=", list2, ", components=");
        return a1.m(sbK, list3, ")");
    }
}
