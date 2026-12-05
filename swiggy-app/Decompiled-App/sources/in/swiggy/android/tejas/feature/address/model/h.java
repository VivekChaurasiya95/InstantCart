package in.swiggy.android.tejas.feature.address.model;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/feature/address/model/h;", "", "", "defaultingType", "I", "getDefaultingType", "()I", "setDefaultingType", "(I)V", "Lin/swiggy/android/tejas/feature/address/model/g;", "defaultingInfo", "Lin/swiggy/android/tejas/feature/address/model/g;", "getDefaultingInfo", "()Lin/swiggy/android/tejas/feature/address/model/g;", "setDefaultingInfo", "(Lin/swiggy/android/tejas/feature/address/model/g;)V", "", "Lin/swiggy/android/tejas/feature/address/model/Address;", "addresses", "Ljava/util/List;", "getAddresses", "()Ljava/util/List;", "setAddresses", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    @SerializedName("addresses")
    @NotNull
    private List<Address> addresses;

    @SerializedName("defaulting_info")
    @NotNull
    private g defaultingInfo;

    @SerializedName("defaulting_type")
    private int defaultingType;

    public h(int i2, g gVar, ArrayList arrayList) {
        this.defaultingType = i2;
        this.defaultingInfo = gVar;
        this.addresses = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.defaultingType == hVar.defaultingType && Intrinsics.e(this.defaultingInfo, hVar.defaultingInfo) && Intrinsics.e(this.addresses, hVar.addresses);
    }

    public final int hashCode() {
        return this.addresses.hashCode() + ((this.defaultingInfo.hashCode() + (Integer.hashCode(this.defaultingType) * 31)) * 31);
    }

    public final String toString() {
        int i2 = this.defaultingType;
        g gVar = this.defaultingInfo;
        List<Address> list = this.addresses;
        StringBuilder sb = new StringBuilder("GetAddressDefaultingResponseData(defaultingType=");
        sb.append(i2);
        sb.append(", defaultingInfo=");
        sb.append(gVar);
        sb.append(", addresses=");
        return a1.m(sb, list, ")");
    }
}
