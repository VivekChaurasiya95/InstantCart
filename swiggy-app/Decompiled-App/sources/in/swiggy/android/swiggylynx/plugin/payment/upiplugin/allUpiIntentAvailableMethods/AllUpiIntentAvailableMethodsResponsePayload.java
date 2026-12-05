package in.swiggy.android.swiggylynx.plugin.payment.upiplugin.allUpiIntentAvailableMethods;

import com.appsflyer.internal.k;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.a;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/upiplugin/allUpiIntentAvailableMethods/AllUpiIntentAvailableMethodsResponsePayload;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class AllUpiIntentAvailableMethodsResponsePayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(28))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f65626a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/upiplugin/allUpiIntentAvailableMethods/AllUpiIntentAvailableMethodsResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/upiplugin/allUpiIntentAvailableMethods/AllUpiIntentAvailableMethodsResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return AllUpiIntentAvailableMethodsResponsePayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ AllUpiIntentAvailableMethodsResponsePayload(int i2, ArrayList arrayList) {
        if (1 == (i2 & 1)) {
            this.f65626a = arrayList;
        } else {
            a2.b(i2, 1, AllUpiIntentAvailableMethodsResponsePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AllUpiIntentAvailableMethodsResponsePayload) && Intrinsics.e(this.f65626a, ((AllUpiIntentAvailableMethodsResponsePayload) obj).f65626a);
    }

    public final int hashCode() {
        return this.f65626a.hashCode();
    }

    public final String toString() {
        return k.i("AllUpiIntentAvailableMethodsResponsePayload(methods=", ")", this.f65626a);
    }

    public AllUpiIntentAvailableMethodsResponsePayload(ArrayList arrayList) {
        this.f65626a = arrayList;
    }
}
