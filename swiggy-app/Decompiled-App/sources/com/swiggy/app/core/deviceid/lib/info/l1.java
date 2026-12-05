package com.swiggy.app.core.deviceid.lib.info;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l1 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l1 f26444a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        l1 l1Var = new l1();
        f26444a = l1Var;
        kotlinx.serialization.internal.l1 l1Var2 = new kotlinx.serialization.internal.l1("com.swiggy.app.core.deviceid.lib.info.MemoryInfo", l1Var, 5);
        l1Var2.k("totalExternalStorageSpace", true);
        l1Var2.k("freeExternalStorageSpace", true);
        l1Var2.k("totalInternalStorageSpace", true);
        l1Var2.k("freeInternalStorageSpace", true);
        l1Var2.k("totalRAM", true);
        descriptor = l1Var2;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.v0 v0Var = kotlinx.serialization.internal.v0.f88578a;
        return new KSerializer[]{com.facebook.appevents.j.x(v0Var), com.facebook.appevents.j.x(v0Var), com.facebook.appevents.j.x(v0Var), com.facebook.appevents.j.x(v0Var), com.facebook.appevents.j.x(v0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        Long l2 = null;
        Long l3 = null;
        Long l4 = null;
        Long l5 = null;
        Long l6 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                l2 = (Long) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.v0.f88578a, l2);
                i2 |= 1;
            } else if (iO == 1) {
                l3 = (Long) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.v0.f88578a, l3);
                i2 |= 2;
            } else if (iO == 2) {
                l4 = (Long) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.v0.f88578a, l4);
                i2 |= 4;
            } else if (iO == 3) {
                l5 = (Long) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.v0.f88578a, l5);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                l6 = (Long) aVarB.n(serialDescriptor, 4, kotlinx.serialization.internal.v0.f88578a, l6);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new n1(i2, l2, l3, l4, l5, l6);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        n1 n1Var = (n1) obj;
        n1Var.getClass();
        Long l2 = n1Var.f26459e;
        Long l3 = n1Var.f26458d;
        Long l4 = n1Var.f26457c;
        Long l5 = n1Var.b;
        Long l6 = n1Var.f26456a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || l6 != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.v0.f88578a, l6);
        }
        if (bVarB.o(serialDescriptor) || l5 != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.v0.f88578a, l5);
        }
        if (bVarB.o(serialDescriptor) || l4 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.v0.f88578a, l4);
        }
        if (bVarB.o(serialDescriptor) || l3 != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.v0.f88578a, l3);
        }
        if (bVarB.o(serialDescriptor) || l2 != null) {
            bVarB.i(serialDescriptor, 4, kotlinx.serialization.internal.v0.f88578a, l2);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return kotlinx.serialization.internal.m1.f88555a;
    }
}
