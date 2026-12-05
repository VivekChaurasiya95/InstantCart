package com.mixpanel.android.sessionreplay.models;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f23666a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        g gVar = new g();
        f23666a = gVar;
        l1 l1Var = new l1("com.mixpanel.android.sessionreplay.models.SessionEvent", gVar, 3);
        l1Var.k("type", false);
        l1Var.k("data", false);
        l1Var.k("timestamp", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{o0.f88561a, com.facebook.appevents.j.x(d0.f23660a), v0.f88578a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        int i2 = 0;
        int iK = 0;
        c0 c0Var = null;
        long jG = 0;
        boolean z = true;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                iK = aVarB.k(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                c0Var = (c0) aVarB.n(serialDescriptor, 1, d0.f23660a, c0Var);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                jG = aVarB.g(serialDescriptor, 2);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new i(i2, iK, c0Var, jG);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.u(0, iVar.f23678a, serialDescriptor);
        bVarB.i(serialDescriptor, 1, d0.f23660a, iVar.b);
        bVarB.F(serialDescriptor, 2, iVar.f23679c);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
