package com.swiggy.app.core.deviceid.lib.info;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o1 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o1 f26462a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        o1 o1Var = new o1();
        f26462a = o1Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.app.core.deviceid.lib.info.NetworkInfo", o1Var, 7);
        l1Var.k("iPV4", false);
        l1Var.k("iPV6", false);
        l1Var.k("isVpnConnected", true);
        l1Var.k("isPrivateDnsActive", true);
        l1Var.k("privateDnsServerName", true);
        l1Var.k("wifiInfo", true);
        l1Var.k("carrierInfo", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = q1.f26469h;
        KSerializer kSerializer = kSerializerArr[0];
        KSerializer kSerializer2 = kSerializerArr[1];
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{kSerializer, kSerializer2, com.facebook.appevents.j.x(hVar), com.facebook.appevents.j.x(hVar), com.facebook.appevents.j.x(kotlinx.serialization.internal.z1.f88597a), com.facebook.appevents.j.x(p2.f26467a), com.facebook.appevents.j.x(s.f26479a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = q1.f26469h;
        Object obj = null;
        boolean z = true;
        int i2 = 0;
        List list = null;
        List list2 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        String str = null;
        r2 r2Var = null;
        u uVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    list = (List) aVarB.x(serialDescriptor, 0, kSerializerArr[0], list);
                    i2 |= 1;
                    break;
                case 1:
                    list2 = (List) aVarB.x(serialDescriptor, 1, kSerializerArr[1], list2);
                    i2 |= 2;
                    break;
                case 2:
                    bool = (Boolean) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.h.f88527a, bool);
                    i2 |= 4;
                    break;
                case 3:
                    bool2 = (Boolean) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.h.f88527a, bool2);
                    i2 |= 8;
                    break;
                case 4:
                    str = (String) aVarB.n(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str);
                    i2 |= 16;
                    break;
                case 5:
                    r2Var = (r2) aVarB.n(serialDescriptor, 5, p2.f26467a, r2Var);
                    i2 |= 32;
                    break;
                case 6:
                    uVar = (u) aVarB.n(serialDescriptor, 6, s.f26479a, uVar);
                    i2 |= 64;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new q1(i2, list, list2, bool, bool2, str, r2Var, uVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        q1 q1Var = (q1) obj;
        q1Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = q1.f26469h;
        KSerializer kSerializer = kSerializerArr[0];
        List list = q1Var.f26470a;
        u uVar = q1Var.f26475g;
        r2 r2Var = q1Var.f26474f;
        String str = q1Var.f26473e;
        Boolean bool = q1Var.f26472d;
        Boolean bool2 = q1Var.f26471c;
        bVarB.C(serialDescriptor, 0, kSerializer, list);
        bVarB.C(serialDescriptor, 1, kSerializerArr[1], q1Var.b);
        if (bVarB.o(serialDescriptor) || bool2 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.h.f88527a, bool2);
        }
        if (bVarB.o(serialDescriptor) || bool != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.h.f88527a, bool);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || r2Var != null) {
            bVarB.i(serialDescriptor, 5, p2.f26467a, r2Var);
        }
        if (bVarB.o(serialDescriptor) || uVar != null) {
            bVarB.i(serialDescriptor, 6, s.f26479a, uVar);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return kotlinx.serialization.internal.m1.f88555a;
    }
}
