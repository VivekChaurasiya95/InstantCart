package in.swiggy.android.referral;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f62597a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        e0 e0Var = new e0();
        f62597a = e0Var;
        l1 l1Var = new l1("in.swiggy.android.referral.ToingReferralRiveDataModel", e0Var, 3);
        l1Var.k("minOSVersion", true);
        l1Var.k("blacklistedModels", true);
        l1Var.k("blacklistedManufactures", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{o0.f88561a, z1Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                iK = aVarB.k(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                strM = aVarB.m(serialDescriptor, 1);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                strM2 = aVarB.m(serialDescriptor, 2);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new g0(i2, iK, strM, strM2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        g0 g0Var = (g0) obj;
        g0Var.getClass();
        String str = g0Var.f62607c;
        String str2 = g0Var.b;
        int i2 = g0Var.f62606a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || i2 != 0) {
            bVarB.u(0, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, "")) {
            bVarB.z(serialDescriptor, 1, str2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "")) {
            bVarB.z(serialDescriptor, 2, str);
        }
        bVarB.c(serialDescriptor);
    }
}
