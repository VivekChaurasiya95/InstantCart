package com.moengage.core.config;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e1 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1 f23933a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        e1 e1Var = new e1();
        f23933a = e1Var;
        l1 l1Var = new l1("com.moengage.core.config.TrackingOptOutConfig", e1Var, 4);
        l1Var.k("isCarrierTrackingEnabled", false);
        l1Var.k("isDeviceAttributeTrackingEnabled", false);
        l1Var.k("optOutActivities", false);
        l1Var.k("screenNameTrackingConfig", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer kSerializer = g1.f23941f[2];
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{hVar, hVar, kSerializer, v0.f23977a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = g1.f23941f;
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        List list = null;
        x0 x0Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                z2 = aVarB.z(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                z3 = aVarB.z(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                list = (List) aVarB.x(serialDescriptor, 2, kSerializerArr[2], list);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                x0Var = (x0) aVarB.x(serialDescriptor, 3, v0.f23977a, x0Var);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new g1(i2, z2, z3, list, x0Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        g1 g1Var = (g1) obj;
        g1Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = g1.f23941f;
        bVarB.y(serialDescriptor, 0, g1Var.f23942a);
        bVarB.y(serialDescriptor, 1, g1Var.b);
        bVarB.C(serialDescriptor, 2, kSerializerArr[2], g1Var.f23943c);
        bVarB.C(serialDescriptor, 3, v0.f23977a, g1Var.f23944d);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
