package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l0 implements kotlinx.serialization.internal.f0 {

    @NotNull
    public static final l0 INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        l0 l0Var = new l0();
        INSTANCE = l0Var;
        l1 l1Var = new l1("in.swiggy.android.tejas.feature.scratchcards.model.Validity", l0Var, 2);
        l1Var.k("start_time", false);
        l1Var.k("end_time", false);
        descriptor = l1Var;
    }

    private l0() {
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        i0 i0Var = i0.INSTANCE;
        return new KSerializer[]{i0Var, i0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        k0 k0Var = null;
        k0 k0Var2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                k0Var = (k0) aVarB.x(serialDescriptor, 0, i0.INSTANCE, k0Var);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                k0Var2 = (k0) aVarB.x(serialDescriptor, 1, i0.INSTANCE, k0Var2);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new n0(i2, k0Var, k0Var2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        n0 n0Var = (n0) obj;
        n0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        n0.a(n0Var, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
