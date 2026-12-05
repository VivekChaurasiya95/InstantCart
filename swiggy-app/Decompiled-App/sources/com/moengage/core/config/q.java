package com.moengage.core.config;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f23969a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        q qVar = new q();
        f23969a = qVar;
        l1 l1Var = new l1("com.moengage.core.config.LogConfig", qVar, 2);
        l1Var.k(FirebaseAnalytics.Param.LEVEL, true);
        l1Var.k("isEnabledForReleaseBuild", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{kotlinx.serialization.internal.o0.f88561a, kotlinx.serialization.internal.h.f88527a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        boolean z2 = false;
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
                z2 = aVarB.z(serialDescriptor, 1);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new s(i2, iK, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        s sVar = (s) obj;
        sVar.getClass();
        boolean z = sVar.b;
        int i2 = sVar.f23971a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || i2 != 3) {
            bVarB.u(0, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 1, z);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
