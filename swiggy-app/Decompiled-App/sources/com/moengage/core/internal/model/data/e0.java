package com.moengage.core.internal.model.data;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f24247a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        e0 e0Var = new e0();
        f24247a = e0Var;
        l1 l1Var = new l1("com.moengage.core.internal.model.data.ViewInfo", e0Var, 7);
        l1Var.k("EVENT_ACTION", false);
        l1Var.k("EVENT_ATTRS", true);
        l1Var.k("EVENT_ATTRS_CUST", true);
        l1Var.k("EVENT_G_TIME", false);
        l1Var.k("EVENT_L_TIME", false);
        l1Var.k("N_I_E", true);
        l1Var.k("IS_PORTFOLIO", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), z1Var, z1Var, com.facebook.appevents.j.x(o0.f88561a), com.facebook.appevents.j.x(kotlinx.serialization.internal.h.f88527a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String str = null;
        String str2 = null;
        String strM2 = null;
        String strM3 = null;
        Integer num = null;
        Boolean bool = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    str = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str);
                    i2 |= 2;
                    break;
                case 2:
                    str2 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str2);
                    i2 |= 4;
                    break;
                case 3:
                    strM2 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    strM3 = aVarB.m(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    num = (Integer) aVarB.n(serialDescriptor, 5, o0.f88561a, num);
                    i2 |= 32;
                    break;
                case 6:
                    bool = (Boolean) aVarB.n(serialDescriptor, 6, kotlinx.serialization.internal.h.f88527a, bool);
                    i2 |= 64;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new g0(i2, strM, str, str2, strM2, strM3, num, bool);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        g0 g0Var = (g0) obj;
        g0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        String str = g0Var.f24257a;
        Boolean bool = g0Var.f24262g;
        Integer num = g0Var.f24261f;
        String str2 = g0Var.f24258c;
        String str3 = g0Var.b;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str2);
        }
        bVarB.z(serialDescriptor, 3, g0Var.f24259d);
        bVarB.z(serialDescriptor, 4, g0Var.f24260e);
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 5, o0.f88561a, num);
        }
        if (bVarB.o(serialDescriptor) || bool != null) {
            bVarB.i(serialDescriptor, 6, kotlinx.serialization.internal.h.f88527a, bool);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
