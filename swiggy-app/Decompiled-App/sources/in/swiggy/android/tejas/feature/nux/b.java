package in.swiggy.android.tejas.feature.nux;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/nux/b;", "", "Lin/swiggy/android/tejas/feature/nux/a;", "primaryCta", "Lin/swiggy/android/tejas/feature/nux/a;", "getPrimaryCta", "()Lin/swiggy/android/tejas/feature/nux/a;", "setPrimaryCta", "(Lin/swiggy/android/tejas/feature/nux/a;)V", "secondaryCta", "getSecondaryCta", "setSecondaryCta", "", "variantId", "Ljava/lang/String;", "getVariantId", "()Ljava/lang/String;", "setVariantId", "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("primaryCta")
    private a primaryCta = null;

    @SerializedName("secondaryCta")
    private a secondaryCta = null;

    @SerializedName("variantId")
    private String variantId = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.primaryCta, bVar.primaryCta) && Intrinsics.e(this.secondaryCta, bVar.secondaryCta) && Intrinsics.e(this.variantId, bVar.variantId);
    }

    public final int hashCode() {
        a aVar = this.primaryCta;
        int iHashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
        a aVar2 = this.secondaryCta;
        int iHashCode2 = (iHashCode + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        String str = this.variantId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        a aVar = this.primaryCta;
        a aVar2 = this.secondaryCta;
        String str = this.variantId;
        StringBuilder sb = new StringBuilder("NuxOnboardingCtaData(primaryCta=");
        sb.append(aVar);
        sb.append(", secondaryCta=");
        sb.append(aVar2);
        sb.append(", variantId=");
        return l.v(sb, str, ")");
    }
}
