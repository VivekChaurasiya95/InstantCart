package com.swiggy.android.dw.schema.properties;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k7 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k7 f26209a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        k7 k7Var = new k7();
        f26209a = k7Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.android.dw.schema.properties.VideoUIConfig", k7Var, 2);
        l1Var.k("de", true);
        l1Var.k("cl", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{hVar, hVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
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
                z3 = aVarB.z(serialDescriptor, 1);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new m7(i2, z2, z3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        m7 m7Var = (m7) obj;
        m7Var.getClass();
        boolean z = m7Var.b;
        boolean z2 = m7Var.f26224a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || z2) {
            bVarB.y(serialDescriptor, 0, z2);
        }
        if (bVarB.o(serialDescriptor) || !z) {
            bVarB.y(serialDescriptor, 1, z);
        }
        bVarB.c(serialDescriptor);
    }
}
