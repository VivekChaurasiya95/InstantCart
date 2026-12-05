package com.swiggy.android.dw.schema.properties;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g7 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g7 f26167a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        g7 g7Var = new g7();
        f26167a = g7Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("isp", g7Var, 4);
        l1Var.k("id", false);
        l1Var.k("w", true);
        l1Var.k("h", true);
        l1Var.k("iodp", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        return new KSerializer[]{kotlinx.serialization.internal.z1.f88597a, com.facebook.appevents.j.x(e0Var), com.facebook.appevents.j.x(e0Var), kotlinx.serialization.internal.h.f88527a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        String strM = null;
        Float f2 = null;
        Float f3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                f2 = (Float) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.e0.f88518a, f2);
                i2 |= 2;
            } else if (iO == 2) {
                f3 = (Float) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.e0.f88518a, f3);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                z2 = aVarB.z(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new i7(i2, strM, f2, f3, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        i7 i7Var = (i7) obj;
        i7Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        String str = i7Var.b;
        boolean z = i7Var.f26189e;
        Float f2 = i7Var.f26188d;
        Float f3 = i7Var.f26187c;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || f3 != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.e0.f88518a, f3);
        }
        if (bVarB.o(serialDescriptor) || f2 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.e0.f88518a, f2);
        }
        if (bVarB.o(serialDescriptor) || !z) {
            bVarB.y(serialDescriptor, 3, z);
        }
        bVarB.c(serialDescriptor);
    }
}
