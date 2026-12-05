package com.moengage.core.config;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f23930a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f23930a = dVar;
        l1 l1Var = new l1("com.moengage.core.config.DataSyncConfig", dVar, 3);
        l1Var.k("isPeriodicSyncEnabled", false);
        l1Var.k("periodicSyncInterval", false);
        l1Var.k("isBackgroundSyncEnabled", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{hVar, kotlinx.serialization.internal.v0.f88578a, hVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        long jG = 0;
        boolean z3 = true;
        while (z3) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z3 = false;
            } else if (iO == 0) {
                z = aVarB.z(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                jG = aVarB.g(serialDescriptor, 1);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                z2 = aVarB.z(serialDescriptor, 2);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new f(i2, z, jG, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.y(serialDescriptor, 0, fVar.f23934a);
        bVarB.F(serialDescriptor, 1, fVar.b);
        bVarB.y(serialDescriptor, 2, fVar.f23935c);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
