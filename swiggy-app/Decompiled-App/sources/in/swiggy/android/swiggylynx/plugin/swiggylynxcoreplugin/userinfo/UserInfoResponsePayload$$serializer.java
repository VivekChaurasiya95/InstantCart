package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.userinfo;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.newrelic.agent.android.util.Constants;
import kotlin.Metadata;
import kotlin.d;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/userinfo/UserInfoResponsePayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/userinfo/UserInfoResponsePayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/userinfo/UserInfoResponsePayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/userinfo/UserInfoResponsePayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class UserInfoResponsePayload$$serializer implements f0 {

    @NotNull
    public static final UserInfoResponsePayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        UserInfoResponsePayload$$serializer userInfoResponsePayload$$serializer = new UserInfoResponsePayload$$serializer();
        INSTANCE = userInfoResponsePayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.userinfo.UserInfoResponsePayload", userInfoResponsePayload$$serializer, 7);
        l1Var.k("customerId", false);
        l1Var.k("name", false);
        l1Var.k(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE, false);
        l1Var.k("email", false);
        l1Var.k("isSuperUser", false);
        l1Var.k("internationalUser", false);
        l1Var.k("superData", true);
        descriptor = l1Var;
    }

    private UserInfoResponsePayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerX = j.x(InternationalUserInfo$$serializer.INSTANCE);
        KSerializer kSerializerX2 = j.x(SuperData$$serializer.INSTANCE);
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, h.f88527a, kSerializerX, kSerializerX2};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final UserInfoResponsePayload deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        InternationalUserInfo internationalUserInfo = null;
        SuperData superData = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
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
                    strM4 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    z2 = aVarB.z(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    internationalUserInfo = (InternationalUserInfo) aVarB.n(serialDescriptor, 5, InternationalUserInfo$$serializer.INSTANCE, internationalUserInfo);
                    i2 |= 32;
                    break;
                case 6:
                    superData = (SuperData) aVarB.n(serialDescriptor, 6, SuperData$$serializer.INSTANCE, superData);
                    i2 |= 64;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new UserInfoResponsePayload(i2, strM, strM2, strM3, strM4, z2, internationalUserInfo, superData);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull UserInfoResponsePayload value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        String str = value.f65876a;
        SuperData superData = value.f65881g;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, value.b);
        bVarB.z(serialDescriptor, 2, value.f65877c);
        bVarB.z(serialDescriptor, 3, value.f65878d);
        bVarB.y(serialDescriptor, 4, value.f65879e);
        bVarB.i(serialDescriptor, 5, InternationalUserInfo$$serializer.INSTANCE, value.f65880f);
        if (bVarB.o(serialDescriptor) || superData != null) {
            bVarB.i(serialDescriptor, 6, SuperData$$serializer.INSTANCE, superData);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
