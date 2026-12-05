package in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.payusingamazon.responsedata;

import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.google.gson.internal.c;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/payment/amazonpayplugin/payusingamazon/responsedata/LinkWalletV2ResponsePayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/payment/amazonpayplugin/payusingamazon/responsedata/LinkWalletV2ResponsePayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/payment/amazonpayplugin/payusingamazon/responsedata/LinkWalletV2ResponsePayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/payment/amazonpayplugin/payusingamazon/responsedata/LinkWalletV2ResponsePayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class LinkWalletV2ResponsePayload$$serializer implements f0 {

    @NotNull
    public static final LinkWalletV2ResponsePayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        LinkWalletV2ResponsePayload$$serializer linkWalletV2ResponsePayload$$serializer = new LinkWalletV2ResponsePayload$$serializer();
        INSTANCE = linkWalletV2ResponsePayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.payusingamazon.responsedata.LinkWalletV2ResponsePayload", linkWalletV2ResponsePayload$$serializer, 5);
        l1Var.k("status", false);
        l1Var.k("authCode", false);
        l1Var.k("clientId", false);
        l1Var.k(AuthorizationResponseParser.REDIRECT_URI_STATE, false);
        l1Var.k("codeVerifier", false);
        descriptor = l1Var;
    }

    private LinkWalletV2ResponsePayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final LinkWalletV2ResponsePayload deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                strM2 = aVarB.m(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                strM3 = aVarB.m(serialDescriptor, 2);
                i2 |= 4;
            } else if (iO == 3) {
                strM4 = aVarB.m(serialDescriptor, 3);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    c.f(iO);
                    return null;
                }
                strM5 = aVarB.m(serialDescriptor, 4);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new LinkWalletV2ResponsePayload(i2, strM, strM2, strM3, strM4, strM5);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull LinkWalletV2ResponsePayload value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        bVarB.z(serialDescriptor, 0, value.f65451a);
        bVarB.z(serialDescriptor, 1, value.b);
        bVarB.z(serialDescriptor, 2, value.f65452c);
        bVarB.z(serialDescriptor, 3, value.f65453d);
        bVarB.z(serialDescriptor, 4, value.f65454e);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
