package com.moengage.core.config;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f23940a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        g0 g0Var = new g0();
        f23940a = g0Var;
        l1 l1Var = new l1("com.moengage.core.config.NotificationConfig", g0Var, 7);
        l1Var.k("smallIcon", true);
        l1Var.k("largeIcon", true);
        l1Var.k("notificationColor", true);
        l1Var.k("isMultipleNotificationInDrawerEnabled", true);
        l1Var.k("isBuildingBackStackEnabled", true);
        l1Var.k("isLargeIconDisplayEnabled", true);
        l1Var.k("isDirectPostingForHeadsUpEnabled", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.o0 o0Var = kotlinx.serialization.internal.o0.f88561a;
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{o0Var, o0Var, o0Var, hVar, hVar, hVar, hVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iK = aVarB.k(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    iK2 = aVarB.k(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    iK3 = aVarB.k(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    z2 = aVarB.z(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    z3 = aVarB.z(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    z4 = aVarB.z(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    z5 = aVarB.z(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new i0(i2, iK, iK2, iK3, z2, z3, z4, z5);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        i0 i0Var = (i0) obj;
        i0Var.getClass();
        boolean z = i0Var.f23953g;
        boolean z2 = i0Var.f23952f;
        boolean z3 = i0Var.f23951e;
        boolean z4 = i0Var.f23950d;
        int i2 = i0Var.f23949c;
        int i3 = i0Var.b;
        int i4 = i0Var.f23948a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || i4 != -1) {
            bVarB.u(0, i4, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i3 != -1) {
            bVarB.u(1, i3, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i2 != -1) {
            bVarB.u(2, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || z4) {
            bVarB.y(serialDescriptor, 3, z4);
        }
        if (bVarB.o(serialDescriptor) || !z3) {
            bVarB.y(serialDescriptor, 4, z3);
        }
        if (bVarB.o(serialDescriptor) || !z2) {
            bVarB.y(serialDescriptor, 5, z2);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 6, z);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
