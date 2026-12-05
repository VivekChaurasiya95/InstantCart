package in.swiggy.android.swiggylynx.plugin.payment.phonepeplugin.model;

import com.facebook.appevents.j;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.internal.c;
import kotlin.Metadata;
import kotlin.d;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/payment/phonepeplugin/model/PhonePePreRequisites.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/payment/phonepeplugin/model/PhonePePreRequisites;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/payment/phonepeplugin/model/PhonePePreRequisites;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/payment/phonepeplugin/model/PhonePePreRequisites;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class PhonePePreRequisites$$serializer implements f0 {

    @NotNull
    public static final PhonePePreRequisites$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        PhonePePreRequisites$$serializer phonePePreRequisites$$serializer = new PhonePePreRequisites$$serializer();
        INSTANCE = phonePePreRequisites$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.payment.phonepeplugin.model.PhonePePreRequisites", phonePePreRequisites$$serializer, 7);
        l1Var.k("base64Body", true);
        l1Var.k("checksum", true);
        l1Var.k("apiEndPoint", true);
        l1Var.k("transactionId", true);
        l1Var.k("s2s_call_back_url", true);
        l1Var.k("isPhonePeUpiFlow", true);
        l1Var.k(RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, true);
        descriptor = l1Var;
    }

    private PhonePePreRequisites$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(h.f88527a), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final PhonePePreRequisites deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Boolean bool = null;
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
                    bool = (Boolean) aVarB.n(serialDescriptor, 5, h.f88527a, bool);
                    i2 |= 32;
                    break;
                case 6:
                    str6 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str6);
                    i2 |= 64;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        PhonePePreRequisites phonePePreRequisites = new PhonePePreRequisites();
        if ((i2 & 1) == 0) {
            phonePePreRequisites.f65602a = null;
        } else {
            phonePePreRequisites.f65602a = str;
        }
        if ((i2 & 2) == 0) {
            phonePePreRequisites.b = null;
        } else {
            phonePePreRequisites.b = str2;
        }
        if ((i2 & 4) == 0) {
            phonePePreRequisites.f65603c = null;
        } else {
            phonePePreRequisites.f65603c = str3;
        }
        if ((i2 & 8) == 0) {
            phonePePreRequisites.f65604d = null;
        } else {
            phonePePreRequisites.f65604d = str4;
        }
        if ((i2 & 16) == 0) {
            phonePePreRequisites.f65605e = null;
        } else {
            phonePePreRequisites.f65605e = str5;
        }
        if ((i2 & 32) == 0) {
            phonePePreRequisites.f65606f = Boolean.FALSE;
        } else {
            phonePePreRequisites.f65606f = bool;
        }
        if ((i2 & 64) == 0) {
            phonePePreRequisites.f65607g = null;
            return phonePePreRequisites;
        }
        phonePePreRequisites.f65607g = str6;
        return phonePePreRequisites;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull PhonePePreRequisites value) {
        encoder.getClass();
        value.getClass();
        String str = value.f65607g;
        Boolean bool = value.f65606f;
        String str2 = value.f65605e;
        String str3 = value.f65604d;
        String str4 = value.f65603c;
        String str5 = value.b;
        String str6 = value.f65602a;
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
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
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(bool, Boolean.FALSE)) {
            bVarB.i(serialDescriptor, 5, h.f88527a, bool);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 6, z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
