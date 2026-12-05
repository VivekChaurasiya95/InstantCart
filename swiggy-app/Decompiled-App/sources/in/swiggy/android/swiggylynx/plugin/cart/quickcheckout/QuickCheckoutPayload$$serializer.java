package in.swiggy.android.swiggylynx.plugin.cart.quickcheckout;

import com.google.gson.internal.c;
import com.swiggy.lynx.model.request.f;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/cart/quickcheckout/QuickCheckoutPayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/cart/quickcheckout/QuickCheckoutPayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/cart/quickcheckout/QuickCheckoutPayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/cart/quickcheckout/QuickCheckoutPayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class QuickCheckoutPayload$$serializer implements f0 {

    @NotNull
    public static final QuickCheckoutPayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        QuickCheckoutPayload$$serializer quickCheckoutPayload$$serializer = new QuickCheckoutPayload$$serializer();
        INSTANCE = quickCheckoutPayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.QuickCheckoutPayload", quickCheckoutPayload$$serializer, 2);
        l1Var.k("type", false);
        l1Var.k("data", false);
        descriptor = l1Var;
    }

    private QuickCheckoutPayload$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{QuickCheckoutPayload.f65094c[0].getF87262a(), QuickCheckoutData$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final QuickCheckoutPayload deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = QuickCheckoutPayload.f65094c;
        boolean z = true;
        int i2 = 0;
        QuickCheckoutType quickCheckoutType = null;
        QuickCheckoutData quickCheckoutData = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                quickCheckoutType = (QuickCheckoutType) aVarB.x(serialDescriptor, 0, (b) lazyArr[0].getF87262a(), quickCheckoutType);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    c.f(iO);
                    return null;
                }
                quickCheckoutData = (QuickCheckoutData) aVarB.x(serialDescriptor, 1, QuickCheckoutData$$serializer.INSTANCE, quickCheckoutData);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new QuickCheckoutPayload(i2, quickCheckoutType, quickCheckoutData);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull QuickCheckoutPayload value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        f.write$Self(value, bVarB, serialDescriptor);
        bVarB.C(serialDescriptor, 0, (h) QuickCheckoutPayload.f65094c[0].getF87262a(), value.f65095a);
        bVarB.C(serialDescriptor, 1, QuickCheckoutData$$serializer.INSTANCE, value.b);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
