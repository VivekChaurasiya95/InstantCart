package in.swiggy.android.analytics.mixpanel;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f30078a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        c cVar = new c();
        f30078a = cVar;
        l1 l1Var = new l1("in.swiggy.android.analytics.mixpanel.ReplayWpConfigDto", cVar, 2);
        l1Var.k("flush_interval", true);
        l1Var.k("wifi_only", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{o0.f88561a, kotlinx.serialization.internal.h.f88527a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        boolean z2 = false;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                iK = aVarB.k(serialDescriptor, 0);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                z2 = aVarB.z(serialDescriptor, 1);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new e(i2, iK, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        boolean z = eVar.b;
        int i2 = eVar.f30079a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || i2 != 20) {
            bVarB.u(0, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 1, z);
        }
        bVarB.c(serialDescriptor);
    }
}
