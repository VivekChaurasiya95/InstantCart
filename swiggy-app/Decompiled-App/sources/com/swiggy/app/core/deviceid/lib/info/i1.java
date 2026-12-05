package com.swiggy.app.core.deviceid.lib.info;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i1 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i1 f26417a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        i1 i1Var = new i1();
        f26417a = i1Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.app.core.deviceid.lib.info.LocationInfo", i1Var, 5);
        l1Var.k("currentLocation", true);
        l1Var.k("lastKnownLocation", true);
        l1Var.k("isLocationEnabled", true);
        l1Var.k("isLocationPermissionEnabled", true);
        l1Var.k("isMockGPSEnabled", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        f1 f1Var = f1.f26403a;
        KSerializer kSerializerX = com.facebook.appevents.j.x(f1Var);
        KSerializer kSerializerX2 = com.facebook.appevents.j.x(f1Var);
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{kSerializerX, kSerializerX2, com.facebook.appevents.j.x(hVar), com.facebook.appevents.j.x(hVar), com.facebook.appevents.j.x(hVar)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        h1 h1Var = null;
        h1 h1Var2 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                h1Var = (h1) aVarB.n(serialDescriptor, 0, f1.f26403a, h1Var);
                i2 |= 1;
            } else if (iO == 1) {
                h1Var2 = (h1) aVarB.n(serialDescriptor, 1, f1.f26403a, h1Var2);
                i2 |= 2;
            } else if (iO == 2) {
                bool = (Boolean) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.h.f88527a, bool);
                i2 |= 4;
            } else if (iO == 3) {
                bool2 = (Boolean) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.h.f88527a, bool2);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                bool3 = (Boolean) aVarB.n(serialDescriptor, 4, kotlinx.serialization.internal.h.f88527a, bool3);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new k1(i2, h1Var, h1Var2, bool, bool2, bool3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        k1 k1Var = (k1) obj;
        k1Var.getClass();
        Boolean bool = k1Var.f26440e;
        Boolean bool2 = k1Var.f26439d;
        Boolean bool3 = k1Var.f26438c;
        h1 h1Var = k1Var.b;
        h1 h1Var2 = k1Var.f26437a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || h1Var2 != null) {
            bVarB.i(serialDescriptor, 0, f1.f26403a, h1Var2);
        }
        if (bVarB.o(serialDescriptor) || h1Var != null) {
            bVarB.i(serialDescriptor, 1, f1.f26403a, h1Var);
        }
        if (bVarB.o(serialDescriptor) || bool3 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.h.f88527a, bool3);
        }
        if (bVarB.o(serialDescriptor) || bool2 != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.h.f88527a, bool2);
        }
        if (bVarB.o(serialDescriptor) || bool != null) {
            bVarB.i(serialDescriptor, 4, kotlinx.serialization.internal.h.f88527a, bool);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return kotlinx.serialization.internal.m1.f88555a;
    }
}
