package in.swiggy.android.swiggylynx.plugin.payment.walletplugin;

import com.facebook.appevents.j;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/payment/walletplugin/GetLinkedWalletDataPayload.GetLinkedWalletDataResponsePayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/payment/walletplugin/GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/payment/walletplugin/GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/payment/walletplugin/GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlin.d
public final /* synthetic */ class GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload$$serializer implements f0 {

    @NotNull
    public static final GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload$$serializer getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload$$serializer = new GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload$$serializer();
        INSTANCE = getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.payment.walletplugin.GetLinkedWalletDataPayload.GetLinkedWalletDataResponsePayload", getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload$$serializer, 7);
        l1Var.k("displayName", false);
        l1Var.k("balance", false);
        l1Var.k("mobileNumber", false);
        l1Var.k("iconUrl", true);
        l1Var.k("status", true);
        l1Var.k("addMoneyAllowed", true);
        l1Var.k("corporateWalletDetails", true);
        descriptor = l1Var;
    }

    private GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload.f65651h;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, j.x(z1Var), j.x(z1Var), j.x(h.f88527a), j.x((KSerializer) lazyArr[6].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload.f65651h;
        GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload = null;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String str = null;
        String str2 = null;
        Boolean bool = null;
        Map map = null;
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
                    strM3 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    str = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str);
                    i2 |= 8;
                    break;
                case 4:
                    str2 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str2);
                    i2 |= 16;
                    break;
                case 5:
                    bool = (Boolean) aVarB.n(serialDescriptor, 5, h.f88527a, bool);
                    i2 |= 32;
                    break;
                case 6:
                    map = (Map) aVarB.n(serialDescriptor, 6, (kotlinx.serialization.b) lazyArr[6].getF87262a(), map);
                    i2 |= 64;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload;
            }
            getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload = null;
        }
        aVarB.c(serialDescriptor);
        return new GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload(i2, strM, strM2, strM3, str, str2, bool, map);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        com.swiggy.lynx.model.request.f.write$Self(value, bVarB, serialDescriptor);
        Lazy[] lazyArr = GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload.f65651h;
        String str = value.f65652a;
        Map map = value.f65657g;
        Boolean bool = value.f65656f;
        String str2 = value.f65655e;
        String str3 = value.f65654d;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, value.b);
        bVarB.z(serialDescriptor, 2, value.f65653c);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str3, "")) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 4, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || bool != null) {
            bVarB.i(serialDescriptor, 5, h.f88527a, bool);
        }
        if (bVarB.o(serialDescriptor) || map != null) {
            bVarB.i(serialDescriptor, 6, (kotlinx.serialization.h) lazyArr[6].getF87262a(), map);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
