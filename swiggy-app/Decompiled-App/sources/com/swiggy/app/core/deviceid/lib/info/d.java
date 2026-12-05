package com.swiggy.app.core.deviceid.lib.info;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f26398a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f26398a = dVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.app.core.deviceid.lib.info.BatteryInfo", dVar, 4);
        l1Var.k("capacity", true);
        l1Var.k("health", true);
        l1Var.k(FirebaseAnalytics.Param.LEVEL, true);
        l1Var.k("status", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.o0 o0Var = kotlinx.serialization.internal.o0.f88561a;
        KSerializer kSerializerX = com.facebook.appevents.j.x(o0Var);
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        return new KSerializer[]{kSerializerX, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        Integer num = null;
        String str = null;
        Integer num2 = null;
        String str2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                num = (Integer) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.o0.f88561a, num);
                i2 |= 1;
            } else if (iO == 1) {
                str = (String) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str);
                i2 |= 2;
            } else if (iO == 2) {
                num2 = (Integer) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.o0.f88561a, num2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                str2 = (String) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str2);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new l(i2, num, str, num2, str2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        String str = lVar.f26443d;
        Integer num = lVar.f26442c;
        String str2 = lVar.b;
        Integer num2 = lVar.f26441a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || num2 != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.o0.f88561a, num2);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.o0.f88561a, num);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return kotlinx.serialization.internal.m1.f88555a;
    }
}
