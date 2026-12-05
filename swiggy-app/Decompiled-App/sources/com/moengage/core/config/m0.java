package com.moengage.core.config;

import com.google.firebase.messaging.Constants;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f23961a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        m0 m0Var = new m0();
        f23961a = m0Var;
        l1 l1Var = new l1("com.moengage.core.config.PushConfig", m0Var, 4);
        l1Var.k("tokenRetryInterval", false);
        l1Var.k("meta", false);
        l1Var.k(Constants.ScionAnalytics.ORIGIN_FCM, false);
        l1Var.k("pushKit", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{kotlinx.serialization.internal.v0.f88578a, g0.f23940a, j.f23955a, p0.f23968a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        long jG = 0;
        boolean z = true;
        int i2 = 0;
        i0 i0Var = null;
        l lVar = null;
        r0 r0Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                jG = aVarB.g(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                i0Var = (i0) aVarB.x(serialDescriptor, 1, g0.f23940a, i0Var);
                i2 |= 2;
            } else if (iO == 2) {
                lVar = (l) aVarB.x(serialDescriptor, 2, j.f23955a, lVar);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                r0Var = (r0) aVarB.x(serialDescriptor, 3, p0.f23968a, r0Var);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, descriptor);
            throw null;
        }
        o0 o0Var = new o0();
        o0Var.f23964a = jG;
        o0Var.b = i0Var;
        o0Var.f23965c = lVar;
        o0Var.f23966d = r0Var;
        return o0Var;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        o0 o0Var = (o0) obj;
        o0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.F(serialDescriptor, 0, o0Var.f23964a);
        bVarB.C(serialDescriptor, 1, g0.f23940a, o0Var.b);
        bVarB.C(serialDescriptor, 2, j.f23955a, o0Var.f23965c);
        bVarB.C(serialDescriptor, 3, p0.f23968a, o0Var.f23966d);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
