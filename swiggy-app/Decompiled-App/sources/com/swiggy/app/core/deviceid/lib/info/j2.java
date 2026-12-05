package com.swiggy.app.core.deviceid.lib.info;

import java.util.List;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j2 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j2 f26435a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        j2 j2Var = new j2();
        f26435a = j2Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.app.core.deviceid.lib.info.SystemInfo", j2Var, 5);
        l1Var.k("isMuted", true);
        l1Var.k("volumeLevels", false);
        l1Var.k("isEmulator", true);
        l1Var.k("isRooted", true);
        l1Var.k("systemProperties", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = l2.f26445f;
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{com.facebook.appevents.j.x(hVar), kSerializerArr[1], com.facebook.appevents.j.x(hVar), com.facebook.appevents.j.x(hVar), kSerializerArr[4]};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = l2.f26445f;
        boolean z = true;
        int i2 = 0;
        Boolean bool = null;
        List list = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        Map map = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                bool = (Boolean) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.h.f88527a, bool);
                i2 |= 1;
            } else if (iO == 1) {
                list = (List) aVarB.x(serialDescriptor, 1, kSerializerArr[1], list);
                i2 |= 2;
            } else if (iO == 2) {
                bool2 = (Boolean) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.h.f88527a, bool2);
                i2 |= 4;
            } else if (iO == 3) {
                bool3 = (Boolean) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.h.f88527a, bool3);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                map = (Map) aVarB.x(serialDescriptor, 4, kSerializerArr[4], map);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new l2(i2, bool, list, bool2, bool3, map);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        l2 l2Var = (l2) obj;
        l2Var.getClass();
        Boolean bool = l2Var.f26446a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = l2.f26445f;
        if (bVarB.o(serialDescriptor) || bool != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.h.f88527a, bool);
        }
        KSerializer kSerializer = kSerializerArr[1];
        List list = l2Var.b;
        Boolean bool2 = l2Var.f26448d;
        Boolean bool3 = l2Var.f26447c;
        bVarB.C(serialDescriptor, 1, kSerializer, list);
        if (bVarB.o(serialDescriptor) || bool3 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.h.f88527a, bool3);
        }
        if (bVarB.o(serialDescriptor) || bool2 != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.h.f88527a, bool2);
        }
        bVarB.C(serialDescriptor, 4, kSerializerArr[4], l2Var.f26449e);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return kotlinx.serialization.internal.m1.f88555a;
    }
}
