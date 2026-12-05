package com.swiggy.app.core.deviceid.lib.info;

import java.util.List;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f26401a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        e0 e0Var = new e0();
        f26401a = e0Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.app.core.deviceid.lib.info.CpuInfo", e0Var, 4);
        l1Var.k("abiType", true);
        l1Var.k("coreCount", true);
        l1Var.k("commonInfo", false);
        l1Var.k("cpuList", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = g0.f26406e;
        return new KSerializer[]{com.facebook.appevents.j.x(kotlinx.serialization.internal.z1.f88597a), com.facebook.appevents.j.x(kotlinx.serialization.internal.o0.f88561a), kSerializerArr[2], kSerializerArr[3]};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = g0.f26406e;
        boolean z = true;
        int i2 = 0;
        String str = null;
        Integer num = null;
        Map map = null;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str);
                i2 |= 1;
            } else if (iO == 1) {
                num = (Integer) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.o0.f88561a, num);
                i2 |= 2;
            } else if (iO == 2) {
                map = (Map) aVarB.x(serialDescriptor, 2, kSerializerArr[2], map);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                list = (List) aVarB.x(serialDescriptor, 3, kSerializerArr[3], list);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new g0(i2, str, num, map, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        g0 g0Var = (g0) obj;
        g0Var.getClass();
        Integer num = g0Var.b;
        String str = g0Var.f26407a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = g0.f26406e;
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.o0.f88561a, num);
        }
        bVarB.C(serialDescriptor, 2, kSerializerArr[2], g0Var.f26408c);
        bVarB.C(serialDescriptor, 3, kSerializerArr[3], g0Var.f26409d);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return kotlinx.serialization.internal.m1.f88555a;
    }
}
