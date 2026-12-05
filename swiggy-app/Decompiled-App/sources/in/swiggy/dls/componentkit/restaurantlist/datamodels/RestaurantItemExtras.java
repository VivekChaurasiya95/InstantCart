package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/dls/componentkit/restaurantlist/datamodels/RestaurantItemExtras;", "Ljava/io/Serializable;", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantItemExtras implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f81835a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.rxcards.viewmodels.m f81837d;

    public RestaurantItemExtras(boolean z, String str, String str2, in.swiggy.android.widget.rxcards.viewmodels.m mVar) {
        this.f81835a = z;
        this.b = str;
        this.f81836c = str2;
        this.f81837d = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RestaurantItemExtras) {
            RestaurantItemExtras restaurantItemExtras = (RestaurantItemExtras) obj;
            return this.f81835a == restaurantItemExtras.f81835a && Intrinsics.e(this.b, restaurantItemExtras.b) && Intrinsics.e(this.f81836c, restaurantItemExtras.f81836c) && this.f81837d == restaurantItemExtras.f81837d;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f81835a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f81836c;
        return this.f81837d.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("RestaurantItemExtras(isEligibleForLottie=", ", lottieUrl=", this.b, this.f81835a, ", lottieDynamicKey=");
        sbH.append(this.f81836c);
        sbH.append(", onLottieLoaded=");
        sbH.append(this.f81837d);
        sbH.append(")");
        return sbH.toString();
    }
}
