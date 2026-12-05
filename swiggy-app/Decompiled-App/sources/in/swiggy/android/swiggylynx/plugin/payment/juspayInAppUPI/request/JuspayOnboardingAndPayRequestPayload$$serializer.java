package in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.request;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.swiggy.lynx.model.request.f;
import in.juspay.hypersdk.core.PaymentConstants;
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
import kotlinx.serialization.json.b0;
import kotlinx.serialization.json.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/payment/juspayInAppUPI/request/JuspayOnboardingAndPayRequestPayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/payment/juspayInAppUPI/request/JuspayOnboardingAndPayRequestPayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/payment/juspayInAppUPI/request/JuspayOnboardingAndPayRequestPayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/payment/juspayInAppUPI/request/JuspayOnboardingAndPayRequestPayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class JuspayOnboardingAndPayRequestPayload$$serializer implements f0 {

    @NotNull
    public static final JuspayOnboardingAndPayRequestPayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        JuspayOnboardingAndPayRequestPayload$$serializer juspayOnboardingAndPayRequestPayload$$serializer = new JuspayOnboardingAndPayRequestPayload$$serializer();
        INSTANCE = juspayOnboardingAndPayRequestPayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.request.JuspayOnboardingAndPayRequestPayload", juspayOnboardingAndPayRequestPayload$$serializer, 9);
        l1Var.k(PaymentConstants.MERCHANT_ID_CAMEL, false);
        l1Var.k("clientAuthToken", false);
        l1Var.k("authExpiry", true);
        l1Var.k("tenant", true);
        l1Var.k("extendedCustomerId", false);
        l1Var.k("orderAmount", true);
        l1Var.k("orderId", true);
        l1Var.k("accountRefId", true);
        l1Var.k("credOfferLayerDetails", true);
        descriptor = l1Var;
    }

    private JuspayOnboardingAndPayRequestPayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, j.x(z1Var), j.x(z1Var), z1Var, j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(b0.f88607a)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final JuspayOnboardingAndPayRequestPayload deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        JuspayOnboardingAndPayRequestPayload juspayOnboardingAndPayRequestPayload = null;
        boolean z = true;
        z zVar = null;
        String strM = null;
        String strM2 = null;
        String str = null;
        String str2 = null;
        String strM3 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        int i2 = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    str = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str);
                    i2 |= 4;
                    break;
                case 3:
                    str2 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str2);
                    i2 |= 8;
                    break;
                case 4:
                    strM3 = aVarB.m(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    str3 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str3);
                    i2 |= 32;
                    break;
                case 6:
                    str4 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str4);
                    i2 |= 64;
                    break;
                case 7:
                    str5 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str5);
                    i2 |= 128;
                    break;
                case 8:
                    zVar = (z) aVarB.n(serialDescriptor, 8, b0.f88607a, zVar);
                    i2 |= 256;
                    break;
                default:
                    c.f(iO);
                    return juspayOnboardingAndPayRequestPayload;
            }
            juspayOnboardingAndPayRequestPayload = null;
        }
        aVarB.c(serialDescriptor);
        return new JuspayOnboardingAndPayRequestPayload(i2, strM, strM2, str, str2, strM3, str3, str4, str5, zVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull JuspayOnboardingAndPayRequestPayload value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        f.write$Self(value, bVarB, serialDescriptor);
        String str = value.f65478a;
        z zVar = value.f65485i;
        String str2 = value.f65484h;
        String str3 = value.f65483g;
        String str4 = value.f65482f;
        String str5 = value.f65480d;
        String str6 = value.f65479c;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, value.b);
        if (bVarB.o(serialDescriptor) || str6 != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str6);
        }
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str5);
        }
        bVarB.z(serialDescriptor, 4, value.f65481e);
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 5, z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 6, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 7, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || zVar != null) {
            bVarB.i(serialDescriptor, 8, b0.f88607a, zVar);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
