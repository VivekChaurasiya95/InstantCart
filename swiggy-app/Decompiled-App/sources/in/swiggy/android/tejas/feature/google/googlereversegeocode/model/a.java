package in.swiggy.android.tejas.feature.google.googlereversegeocode.model;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/a;", "", "<init>", "()V", "", "Lin/swiggy/android/tejas/feature/google/googlereversegeocode/model/GeocodedAddress;", "addressList", "Ljava/util/List;", "a", "()Ljava/util/List;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a {

    @SerializedName("addressList")
    @NotNull
    private List<GeocodedAddress> addressList = new ArrayList(1);

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getAddressList() {
        return this.addressList;
    }

    public final GeocodedAddress b() {
        return this.addressList.get(0);
    }

    public final boolean c() {
        return !this.addressList.isEmpty();
    }

    public final void d(ArrayList arrayList) {
        this.addressList = arrayList;
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
