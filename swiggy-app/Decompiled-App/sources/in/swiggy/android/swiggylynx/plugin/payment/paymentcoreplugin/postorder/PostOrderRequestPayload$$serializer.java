package in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.swiggy.lynx.model.request.f;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.b0;
import kotlinx.serialization.json.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/postorder/PostOrderRequestPayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/postorder/PostOrderRequestPayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/postorder/PostOrderRequestPayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/postorder/PostOrderRequestPayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class PostOrderRequestPayload$$serializer implements f0 {

    @NotNull
    public static final PostOrderRequestPayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        PostOrderRequestPayload$$serializer postOrderRequestPayload$$serializer = new PostOrderRequestPayload$$serializer();
        INSTANCE = postOrderRequestPayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.PostOrderRequestPayload", postOrderRequestPayload$$serializer, 4);
        l1Var.k("orderData", false);
        l1Var.k("businessLine", true);
        l1Var.k("showTrack", true);
        l1Var.k("orderInfoUrl", true);
        descriptor = l1Var;
    }

    private PostOrderRequestPayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{b0.f88607a, j.x(z1Var), j.x(h.f88527a), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final PostOrderRequestPayload deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        z zVar = null;
        String str = null;
        Boolean bool = null;
        String str2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                zVar = (z) aVarB.x(serialDescriptor, 0, b0.f88607a, zVar);
                i2 |= 1;
            } else if (iO == 1) {
                str = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str);
                i2 |= 2;
            } else if (iO == 2) {
                bool = (Boolean) aVarB.n(serialDescriptor, 2, h.f88527a, bool);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    c.f(iO);
                    return null;
                }
                str2 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str2);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new PostOrderRequestPayload(i2, zVar, str, bool, str2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull PostOrderRequestPayload value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        f.write$Self(value, bVarB, serialDescriptor);
        b0 b0Var = b0.f88607a;
        z zVar = value.f65579a;
        String str = value.f65581d;
        Boolean bool = value.f65580c;
        String str2 = value.b;
        bVarB.C(serialDescriptor, 0, b0Var, zVar);
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || bool != null) {
            bVarB.i(serialDescriptor, 2, h.f88527a, bool);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
