package in.swiggy.android.tejas.feature.address.model;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R$\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\"\u0010\u001d\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010\u000fR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/feature/address/model/a;", "", "", "addressId", "Ljava/lang/String;", "getAddressId", "()Ljava/lang/String;", "setAddressId", "(Ljava/lang/String;)V", "", "deliveryValid", "Z", "getDeliveryValid", "()Z", "setDeliveryValid", "(Z)V", "", "estimatedSla", "Ljava/lang/Integer;", "getEstimatedSla", "()Ljava/lang/Integer;", "setEstimatedSla", "(Ljava/lang/Integer;)V", "minEstimatedSla", "getMinEstimatedSla", "setMinEstimatedSla", "maxEstimatedSla", "getMaxEstimatedSla", "setMaxEstimatedSla", "recalculationRequired", "getRecalculationRequired", "setRecalculationRequired", "Lin/swiggy/android/tejas/feature/address/model/Address;", "address", "Lin/swiggy/android/tejas/feature/address/model/Address;", "a", "()Lin/swiggy/android/tejas/feature/address/model/Address;", "setAddress", "(Lin/swiggy/android/tejas/feature/address/model/Address;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("updated_address")
    private Address address;

    @SerializedName(EditReceiverDetailsProcessor.KEY_ADDRESS_ID)
    private String addressId;

    @SerializedName("delivery_valid")
    private boolean deliveryValid;

    @SerializedName("estimated_sla")
    private Integer estimatedSla;

    @SerializedName("estimated_sla_max")
    private Integer maxEstimatedSla;

    @SerializedName("estimated_sla_min")
    private Integer minEstimatedSla;

    @SerializedName("recalculation_required")
    private boolean recalculationRequired;

    public a(String str, Address address, int i2) {
        str = (i2 & 1) != 0 ? null : str;
        boolean z = (i2 & 2) == 0;
        address = (i2 & 64) != 0 ? null : address;
        this.addressId = str;
        this.deliveryValid = z;
        this.estimatedSla = null;
        this.minEstimatedSla = null;
        this.maxEstimatedSla = null;
        this.recalculationRequired = true;
        this.address = address;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    public final void b(Address address) {
        address.getClass();
        address.Q0(this.addressId);
        address.J0(this.deliveryValid);
        address.M0(this.estimatedSla);
        address.Y0(this.minEstimatedSla);
        address.V0(this.maxEstimatedSla);
        address.c1(this.recalculationRequired);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.addressId, aVar.addressId) && this.deliveryValid == aVar.deliveryValid && Intrinsics.e(this.estimatedSla, aVar.estimatedSla) && Intrinsics.e(this.minEstimatedSla, aVar.minEstimatedSla) && Intrinsics.e(this.maxEstimatedSla, aVar.maxEstimatedSla) && this.recalculationRequired == aVar.recalculationRequired && Intrinsics.e(this.address, aVar.address);
    }

    public final int hashCode() {
        String str = this.addressId;
        int iC = w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.deliveryValid);
        Integer num = this.estimatedSla;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.minEstimatedSla;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.maxEstimatedSla;
        int iC2 = w.c((iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31, 31, this.recalculationRequired);
        Address address = this.address;
        return iC2 + (address != null ? address.hashCode() : 0);
    }

    public final String toString() {
        String str = this.addressId;
        boolean z = this.deliveryValid;
        Integer num = this.estimatedSla;
        Integer num2 = this.minEstimatedSla;
        Integer num3 = this.maxEstimatedSla;
        boolean z2 = this.recalculationRequired;
        Address address = this.address;
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("AddAddressData(addressId=", str, ", deliveryValid=", z, ", estimatedSla=");
        a1.A(sbR, num, ", minEstimatedSla=", num2, ", maxEstimatedSla=");
        sbR.append(num3);
        sbR.append(", recalculationRequired=");
        sbR.append(z2);
        sbR.append(", address=");
        sbR.append(address);
        sbR.append(")");
        return sbR.toString();
    }

    public a() {
        this(null, null, 127);
    }
}
