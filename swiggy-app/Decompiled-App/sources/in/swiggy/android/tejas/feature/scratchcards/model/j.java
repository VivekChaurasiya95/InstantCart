package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class j implements kotlinx.serialization.internal.f0 {

    @NotNull
    public static final j INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        j jVar = new j();
        INSTANCE = jVar;
        l1 l1Var = new l1("in.swiggy.android.tejas.feature.scratchcards.model.DiscoveryMedium", jVar, 2);
        l1Var.k("discovery_medium_type", false);
        l1Var.k("DiscoveryMedium", false);
        descriptor = l1Var;
    }

    private j() {
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{o0.f88561a, m.INSTANCE};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        o oVar = null;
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
                oVar = (o) aVarB.x(serialDescriptor, 1, m.INSTANCE, oVar);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new l(i2, iK, oVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        l.a(lVar, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
