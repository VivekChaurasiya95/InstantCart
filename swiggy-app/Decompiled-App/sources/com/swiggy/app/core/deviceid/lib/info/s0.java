package com.swiggy.app.core.deviceid.lib.info;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s0 f26480a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        s0 s0Var = new s0();
        f26480a = s0Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.app.core.deviceid.lib.info.FjsSignalsInfo.FjsSignal", s0Var, 5);
        l1Var.k("signalName", false);
        l1Var.k("signalValue", false);
        l1Var.k("stabilityLevel", false);
        l1Var.k("versionStart", false);
        l1Var.k("versionEnd", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                strM2 = aVarB.m(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                strM3 = aVarB.m(serialDescriptor, 2);
                i2 |= 4;
            } else if (iO == 3) {
                strM4 = aVarB.m(serialDescriptor, 3);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                strM5 = aVarB.m(serialDescriptor, 4);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new u0(i2, strM, strM2, strM3, strM4, strM5);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        u0 u0Var = (u0) obj;
        u0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.z(serialDescriptor, 0, u0Var.f26492a);
        bVarB.z(serialDescriptor, 1, u0Var.b);
        bVarB.z(serialDescriptor, 2, u0Var.f26493c);
        bVarB.z(serialDescriptor, 3, u0Var.f26494d);
        bVarB.z(serialDescriptor, 4, u0Var.f26495e);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return kotlinx.serialization.internal.m1.f88555a;
    }
}
