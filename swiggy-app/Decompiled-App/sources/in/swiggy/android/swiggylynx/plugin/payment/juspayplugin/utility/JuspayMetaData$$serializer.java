package in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility;

import com.facebook.appevents.j;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/payment/juspayplugin/utility/JuspayMetaData.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/utility/JuspayMetaData;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/utility/JuspayMetaData;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/utility/JuspayMetaData;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlin.d
public final /* synthetic */ class JuspayMetaData$$serializer implements f0 {

    @NotNull
    public static final JuspayMetaData$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        JuspayMetaData$$serializer juspayMetaData$$serializer = new JuspayMetaData$$serializer();
        INSTANCE = juspayMetaData$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.JuspayMetaData", juspayMetaData$$serializer, 6);
        l1Var.k("temporaryToken", true);
        l1Var.k("providerCategory", true);
        l1Var.k("requesterId", true);
        l1Var.k("tokenType", true);
        l1Var.k("provider", true);
        l1Var.k("providerReferenceId", true);
        descriptor = l1Var;
    }

    private JuspayMetaData$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final JuspayMetaData deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                    i2 |= 1;
                    break;
                case 1:
                    str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                    i2 |= 2;
                    break;
                case 2:
                    str3 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str3);
                    i2 |= 4;
                    break;
                case 3:
                    str4 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str4);
                    i2 |= 8;
                    break;
                case 4:
                    str5 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str5);
                    i2 |= 16;
                    break;
                case 5:
                    str6 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str6);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new JuspayMetaData(i2, str, str2, str3, str4, str5, str6);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull JuspayMetaData value) {
        encoder.getClass();
        value.getClass();
        String str = value.f65515f;
        String str2 = value.f65514e;
        String str3 = value.f65513d;
        String str4 = value.f65512c;
        String str5 = value.b;
        String str6 = value.f65511a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str6 != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str6);
        }
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 4, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 5, z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
