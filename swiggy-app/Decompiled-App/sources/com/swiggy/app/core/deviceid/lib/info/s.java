package com.swiggy.app.core.deviceid.lib.info;

import com.appsflyer.AdRevenueScheme;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f26479a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        s sVar = new s();
        f26479a = sVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.app.core.deviceid.lib.info.CarrierInfo", sVar, 2);
        l1Var.k("name", true);
        l1Var.k(AdRevenueScheme.COUNTRY, true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        return new KSerializer[]{com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                str2 = (String) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str2);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new u(i2, str, str2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        u uVar = (u) obj;
        uVar.getClass();
        String str = uVar.b;
        String str2 = uVar.f26491a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return kotlinx.serialization.internal.m1.f88555a;
    }
}
