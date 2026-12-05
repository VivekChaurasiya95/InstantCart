package com.swiggy.app.core.deviceid.lib.info;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x1 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x1 f26512a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        x1 x1Var = new x1();
        f26512a = x1Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.app.core.deviceid.lib.info.ScreenInfo", x1Var, 5);
        l1Var.k("density", true);
        l1Var.k("screenCount", true);
        l1Var.k("screenWidth", true);
        l1Var.k("screenHeight", true);
        l1Var.k("brightness", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerX = com.facebook.appevents.j.x(kotlinx.serialization.internal.e0.f88518a);
        kotlinx.serialization.internal.o0 o0Var = kotlinx.serialization.internal.o0.f88561a;
        return new KSerializer[]{kSerializerX, com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(o0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        Float f2 = null;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        Integer num4 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                f2 = (Float) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.e0.f88518a, f2);
                i2 |= 1;
            } else if (iO == 1) {
                num = (Integer) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.o0.f88561a, num);
                i2 |= 2;
            } else if (iO == 2) {
                num2 = (Integer) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.o0.f88561a, num2);
                i2 |= 4;
            } else if (iO == 3) {
                num3 = (Integer) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.o0.f88561a, num3);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                num4 = (Integer) aVarB.n(serialDescriptor, 4, kotlinx.serialization.internal.o0.f88561a, num4);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new z1(i2, f2, num, num2, num3, num4);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        z1 z1Var = (z1) obj;
        z1Var.getClass();
        Integer num = z1Var.f26519e;
        Integer num2 = z1Var.f26518d;
        Integer num3 = z1Var.f26517c;
        Integer num4 = z1Var.b;
        Float f2 = z1Var.f26516a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || f2 != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.e0.f88518a, f2);
        }
        if (bVarB.o(serialDescriptor) || num4 != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.o0.f88561a, num4);
        }
        if (bVarB.o(serialDescriptor) || num3 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.o0.f88561a, num3);
        }
        if (bVarB.o(serialDescriptor) || num2 != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.o0.f88561a, num2);
        }
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 4, kotlinx.serialization.internal.o0.f88561a, num);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return kotlinx.serialization.internal.m1.f88555a;
    }
}
