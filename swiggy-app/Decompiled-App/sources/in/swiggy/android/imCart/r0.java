package in.swiggy.android.imCart;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class r0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r0 f52446a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        r0 r0Var = new r0();
        f52446a = r0Var;
        l1 l1Var = new l1("in.swiggy.android.imCart.UrlPreheatingFeatureFlagConfig", r0Var, 4);
        l1Var.k("url_preheating_enabled", true);
        l1Var.k("timeout_ms", true);
        l1Var.k("delay_ms", true);
        l1Var.k("preheat_url", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{kotlinx.serialization.internal.h.f88527a, z1Var, z1Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                z2 = aVarB.z(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                strM = aVarB.m(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                strM2 = aVarB.m(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                strM3 = aVarB.m(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new t0(strM, strM2, i2, strM3, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        t0 t0Var = (t0) obj;
        t0Var.getClass();
        String str = t0Var.f52457d;
        String str2 = t0Var.f52456c;
        String str3 = t0Var.b;
        boolean z = t0Var.f52455a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 0, z);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str3, "120000")) {
            bVarB.z(serialDescriptor, 1, str3);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, "1000")) {
            bVarB.z(serialDescriptor, 2, str2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "https://stores.swiggy.com/connect")) {
            bVarB.z(serialDescriptor, 3, str);
        }
        bVarB.c(serialDescriptor);
    }
}
