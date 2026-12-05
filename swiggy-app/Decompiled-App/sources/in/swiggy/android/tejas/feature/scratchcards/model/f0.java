package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f0 implements kotlinx.serialization.internal.f0 {

    @NotNull
    public static final f0 INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        f0 f0Var = new f0();
        INSTANCE = f0Var;
        l1 l1Var = new l1("in.swiggy.android.tejas.feature.scratchcards.model.ScratchCard", f0Var, 2);
        l1Var.k("callout", false);
        l1Var.k("cta", false);
        descriptor = l1Var;
    }

    private f0() {
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{d.INSTANCE, g.INSTANCE};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        f fVar = null;
        i iVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                fVar = (f) aVarB.x(serialDescriptor, 0, d.INSTANCE, fVar);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                iVar = (i) aVarB.x(serialDescriptor, 1, g.INSTANCE, iVar);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new h0(i2, fVar, iVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        h0 h0Var = (h0) obj;
        h0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        h0.a(h0Var, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
