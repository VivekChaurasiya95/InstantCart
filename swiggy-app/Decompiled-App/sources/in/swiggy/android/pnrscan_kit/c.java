package in.swiggy.android.pnrscan_kit;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.v0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f62231a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        c cVar = new c();
        f62231a = cVar;
        l1 l1Var = new l1("in.swiggy.android.pnrscan_kit.LlmConfig", cVar, 2);
        l1Var.k("enabled", true);
        l1Var.k("timeout", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{kotlinx.serialization.internal.h.f88527a, v0.f88578a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        long jG = 0;
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                z2 = aVarB.z(serialDescriptor, 0);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                jG = aVarB.g(serialDescriptor, 1);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new e(jG, i2, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        long j2 = eVar.b;
        boolean z = eVar.f62232a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || !z) {
            bVarB.y(serialDescriptor, 0, z);
        }
        if (bVarB.o(serialDescriptor) || j2 != 10) {
            bVarB.F(serialDescriptor, 1, j2);
        }
        bVarB.c(serialDescriptor);
    }
}
