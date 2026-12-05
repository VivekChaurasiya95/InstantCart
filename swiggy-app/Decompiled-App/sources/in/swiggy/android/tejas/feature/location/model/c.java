package in.swiggy.android.tejas.feature.location.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/feature/location/model/c;", "", "", "outerRadius", "Ljava/lang/String;", "getOuterRadius", "()Ljava/lang/String;", "innerRadius", "getInnerRadius", "activeAddressUpperBound", "getActiveAddressUpperBound", "recentActiveRadiusUpperBound", "getRecentActiveRadiusUpperBound", "cartAddressRadius", "getCartAddressRadius", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("activeAddress")
    @NotNull
    private final String activeAddressUpperBound;

    @SerializedName("cartAddressRadius")
    @NotNull
    private final String cartAddressRadius;

    @SerializedName("innerRadius")
    @NotNull
    private final String innerRadius;

    @SerializedName("outerRadius")
    @NotNull
    private final String outerRadius;

    @SerializedName("recentAddress")
    @NotNull
    private final String recentActiveRadiusUpperBound;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.outerRadius, cVar.outerRadius) && Intrinsics.e(this.innerRadius, cVar.innerRadius) && Intrinsics.e(this.activeAddressUpperBound, cVar.activeAddressUpperBound) && Intrinsics.e(this.recentActiveRadiusUpperBound, cVar.recentActiveRadiusUpperBound) && Intrinsics.e(this.cartAddressRadius, cVar.cartAddressRadius);
    }

    public final int hashCode() {
        return this.cartAddressRadius.hashCode() + w.b(w.b(w.b(this.outerRadius.hashCode() * 31, 31, this.innerRadius), 31, this.activeAddressUpperBound), 31, this.recentActiveRadiusUpperBound);
    }

    public final String toString() {
        String str = this.outerRadius;
        String str2 = this.innerRadius;
        String str3 = this.activeAddressUpperBound;
        String str4 = this.recentActiveRadiusUpperBound;
        String str5 = this.cartAddressRadius;
        StringBuilder sbW = w.w("LocationAddressWPConfig(outerRadius=", str, ", innerRadius=", str2, ", activeAddressUpperBound=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", recentActiveRadiusUpperBound=", str4, ", cartAddressRadius=");
        return l.v(sbW, str5, ")");
    }
}
