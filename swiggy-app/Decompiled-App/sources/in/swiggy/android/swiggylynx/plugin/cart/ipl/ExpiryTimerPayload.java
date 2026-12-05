package in.swiggy.android.swiggylynx.plugin.cart.ipl;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.a;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/ipl/ExpiryTimerPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class ExpiryTimerPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f65079c = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(3)), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PayloadType f65080a;
    public final PayloadData b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/cart/ipl/ExpiryTimerPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/cart/ipl/ExpiryTimerPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return ExpiryTimerPayload$$serializer.INSTANCE;
        }
    }

    public ExpiryTimerPayload(int i2, PayloadType payloadType, PayloadData payloadData) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, ExpiryTimerPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65080a = payloadType;
        this.b = payloadData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExpiryTimerPayload)) {
            return false;
        }
        ExpiryTimerPayload expiryTimerPayload = (ExpiryTimerPayload) obj;
        return this.f65080a == expiryTimerPayload.f65080a && Intrinsics.e(this.b, expiryTimerPayload.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f65080a.hashCode() * 31);
    }

    public final String toString() {
        return "ExpiryTimerPayload(type=" + this.f65080a + ", data=" + this.b + ")";
    }

    public ExpiryTimerPayload(PayloadType payloadType, PayloadData payloadData) {
        payloadType.getClass();
        this.f65080a = payloadType;
        this.b = payloadData;
    }
}
