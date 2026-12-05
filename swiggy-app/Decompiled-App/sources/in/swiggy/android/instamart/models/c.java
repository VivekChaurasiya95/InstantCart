package in.swiggy.android.instamart.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/instamart/models/c;", "", "", "a", "I", "getProductType", "()I", "productType", "", "b", "Ljava/lang/String;", "getSpinId", "()Ljava/lang/String;", "spinId", "instamart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("productType")
    private final int productType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("spinId")
    @NotNull
    private final String spinId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.productType == cVar.productType && Intrinsics.e(this.spinId, cVar.spinId);
    }

    public final int hashCode() {
        return this.spinId.hashCode() + (Integer.hashCode(this.productType) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.k(this.productType, "GiftCardCustomizationRequestData(productType=", ", spinId=", this.spinId, ")");
    }
}
