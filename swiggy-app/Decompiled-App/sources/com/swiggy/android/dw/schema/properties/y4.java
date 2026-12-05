package com.swiggy.android.dw.schema.properties;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y4 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y4 f26293a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        y4 y4Var = new y4();
        f26293a = y4Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("pv", y4Var, 1);
        l1Var.k("percentage", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{kotlinx.serialization.internal.o0.f88561a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else {
                if (iO != 0) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                iK = aVarB.k(serialDescriptor, 0);
                i2 = 1;
            }
        }
        aVarB.c(serialDescriptor);
        return new a5(i2, iK);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        a5 a5Var = (a5) obj;
        a5Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.u(0, a5Var.b, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
