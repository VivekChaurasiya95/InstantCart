package com.swiggy.android.dw.schema.properties;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h8 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h8 f26178a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        h8 h8Var = new h8();
        f26178a = h8Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.android.dw.schema.properties.ViewEffect.TiltEffect", h8Var, 7);
        l1Var.k("ti", false);
        l1Var.k("ts", false);
        l1Var.k("tsx", true);
        l1Var.k("tsy", true);
        l1Var.k("ex", false);
        l1Var.k("ey", false);
        l1Var.k("sm", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        KSerializer kSerializerX = com.facebook.appevents.j.x(e0Var);
        KSerializer kSerializerX2 = com.facebook.appevents.j.x(e0Var);
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{e0Var, e0Var, kSerializerX, kSerializerX2, hVar, hVar, e0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        Float f2 = null;
        Float f3 = null;
        boolean z3 = true;
        while (z3) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    fS = aVarB.s(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    fS2 = aVarB.s(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    f2 = (Float) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.e0.f88518a, f2);
                    i2 |= 4;
                    break;
                case 3:
                    f3 = (Float) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.e0.f88518a, f3);
                    i2 |= 8;
                    break;
                case 4:
                    z = aVarB.z(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    z2 = aVarB.z(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    fS3 = aVarB.s(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new j8(i2, fS, fS2, f2, f3, z, z2, fS3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        j8 j8Var = (j8) obj;
        j8Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        float f2 = j8Var.b;
        Float f3 = j8Var.f26202e;
        Float f4 = j8Var.f26201d;
        bVarB.t(serialDescriptor, 0, f2);
        bVarB.t(serialDescriptor, 1, j8Var.f26200c);
        if (bVarB.o(serialDescriptor) || f4 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.e0.f88518a, f4);
        }
        if (bVarB.o(serialDescriptor) || f3 != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.e0.f88518a, f3);
        }
        bVarB.y(serialDescriptor, 4, j8Var.f26203f);
        bVarB.y(serialDescriptor, 5, j8Var.f26204g);
        bVarB.t(serialDescriptor, 6, j8Var.f26205h);
        bVarB.c(serialDescriptor);
    }
}
