package in.swiggy.android.tejas.oldapi.models.tracknew;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/h;", "", "<init>", "()V", "Lin/swiggy/android/tejas/oldapi/models/tracknew/k;", "deliveryLocation", "Lin/swiggy/android/tejas/oldapi/models/tracknew/k;", "getDeliveryLocation", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/k;", "Lin/swiggy/android/tejas/oldapi/models/tracknew/a;", "annotation", "Lin/swiggy/android/tejas/oldapi/models/tracknew/a;", "getAnnotation", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/a;", "Lin/swiggy/android/tejas/feature/address/model/Address;", "customerDeliveryDetails", "Lin/swiggy/android/tejas/feature/address/model/Address;", "getCustomerDeliveryDetails", "()Lin/swiggy/android/tejas/feature/address/model/Address;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class h {

    @SerializedName("annotation")
    private final a annotation;

    @SerializedName("delivery_address")
    private final Address customerDeliveryDetails;

    @SerializedName("delivery_location")
    private final k deliveryLocation;

    public final String toString() {
        String strC = kotlin.jvm.internal.m.t().c(this);
        strC.getClass();
        return strC;
    }
}
