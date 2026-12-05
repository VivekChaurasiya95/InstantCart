package in.swiggy.android.tejas.feature.address.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R2\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/address/model/f;", "", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/feature/address/model/Address;", "Lkotlin/collections/ArrayList;", "addresses", "Ljava/util/ArrayList;", "a", "()Ljava/util/ArrayList;", "setAddresses", "(Ljava/util/ArrayList;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName("addresses")
    @NotNull
    private ArrayList<Address> addresses;

    public /* synthetic */ f(int i2) {
        this(new ArrayList());
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ArrayList getAddresses() {
        return this.addresses;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.addresses, ((f) obj).addresses);
    }

    public final int hashCode() {
        return this.addresses.hashCode();
    }

    public final String toString() {
        return com.appsflyer.internal.k.i("AllAddress(addresses=", ")", this.addresses);
    }

    public f() {
        this(0);
    }

    public f(ArrayList arrayList) {
        this.addresses = arrayList;
    }
}
