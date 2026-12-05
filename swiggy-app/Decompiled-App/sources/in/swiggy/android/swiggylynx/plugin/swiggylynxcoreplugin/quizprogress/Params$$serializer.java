package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.quizprogress;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.payu.threedsbase.constants.APIConstants;
import java.util.HashMap;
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
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.n;
import kotlinx.serialization.json.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/quizprogress/Params.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/quizprogress/Params;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/quizprogress/Params;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/quizprogress/Params;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class Params$$serializer implements f0 {

    @NotNull
    public static final Params$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        Params$$serializer params$$serializer = new Params$$serializer();
        INSTANCE = params$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.quizprogress.Params", params$$serializer, 6);
        l1Var.k("attemptedQuestions", false);
        l1Var.k("totalQuestions", false);
        l1Var.k("quizName", false);
        l1Var.k("flowType", false);
        l1Var.k("appNavigationEnabled", false);
        l1Var.k(APIConstants.PAYMENT_API_META_DATA, true);
        descriptor = l1Var;
    }

    private Params$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(h.f88527a), j.x(n.f88699a)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final Params deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Boolean bool = null;
        l lVar = null;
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
                    bool = (Boolean) aVarB.n(serialDescriptor, 4, h.f88527a, bool);
                    i2 |= 16;
                    break;
                case 5:
                    lVar = (l) aVarB.n(serialDescriptor, 5, n.f88699a, lVar);
                    i2 |= 32;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new Params(i2, str, str2, str3, str4, bool, lVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull Params value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        z1 z1Var = z1.f88597a;
        String str = value.f65805a;
        l lVar = value.f65809f;
        bVarB.i(serialDescriptor, 0, z1Var, str);
        bVarB.i(serialDescriptor, 1, z1Var, value.b);
        bVarB.i(serialDescriptor, 2, z1Var, value.f65806c);
        bVarB.i(serialDescriptor, 3, z1Var, value.f65807d);
        bVarB.i(serialDescriptor, 4, h.f88527a, value.f65808e);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(lVar, new z(new HashMap()))) {
            bVarB.i(serialDescriptor, 5, n.f88699a, lVar);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
