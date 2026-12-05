package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class m implements kotlinx.serialization.internal.f0 {

    @NotNull
    public static final m INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        m mVar = new m();
        INSTANCE = mVar;
        l1 l1Var = new l1("in.swiggy.android.tejas.feature.scratchcards.model.DiscoveryMediumWrapper", mVar, 1);
        l1Var.k("ScratchCard", false);
        descriptor = l1Var;
    }

    private m() {
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{f0.INSTANCE};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        h0 h0Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else {
                if (iO != 0) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                h0Var = (h0) aVarB.x(serialDescriptor, 0, f0.INSTANCE, h0Var);
                i2 = 1;
            }
        }
        aVarB.c(serialDescriptor);
        return new o(i2, h0Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.C(serialDescriptor, 0, f0.INSTANCE, oVar.scratchCard);
        bVarB.c(serialDescriptor);
    }
}
