package in.swiggy.android.swiggylynx.plugin.dinersCart.getcart.response;

import androidx.appcompat.widget.a1;
import com.airbnb.lottie.compose.a;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/CartLocation;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CartLocation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f65290a;
    public final double b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/CartLocation$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/getcart/response/CartLocation;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return CartLocation$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CartLocation(int i2, double d2, double d3) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, CartLocation$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65290a = d2;
        this.b = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CartLocation)) {
            return false;
        }
        CartLocation cartLocation = (CartLocation) obj;
        return Double.compare(this.f65290a, cartLocation.f65290a) == 0 && Double.compare(this.b, cartLocation.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.f65290a) * 31);
    }

    public final String toString() {
        return a.p(a1.p("CartLocation(latitude=", ", longitude=", this.f65290a), this.b, ")");
    }
}
