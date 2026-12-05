package com.moengage.core.internal.model.data;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f24227a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b bVar = new b();
        f24227a = bVar;
        l1 l1Var = new l1("com.moengage.core.internal.model.data.BatchIdentifiers", bVar, 5);
        l1Var.k("moe_user_id", true);
        l1Var.k("user_identities", true);
        l1Var.k("previous_identities", true);
        l1Var.k("segment_id", true);
        l1Var.k("m_particle_id", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = d.f24229f;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(kSerializerArr[1]), com.facebook.appevents.j.x(kSerializerArr[2]), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = d.f24229f;
        boolean z = true;
        int i2 = 0;
        String str = null;
        Map map = null;
        Map map2 = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 |= 1;
            } else if (iO == 1) {
                map = (Map) aVarB.n(serialDescriptor, 1, kSerializerArr[1], map);
                i2 |= 2;
            } else if (iO == 2) {
                map2 = (Map) aVarB.n(serialDescriptor, 2, kSerializerArr[2], map2);
                i2 |= 4;
            } else if (iO == 3) {
                str2 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str2);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                str3 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str3);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new d(i2, str, map, map2, str2, str3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        String str = dVar.f24233e;
        String str2 = dVar.f24232d;
        Map map = dVar.f24231c;
        Map map2 = dVar.b;
        String str3 = dVar.f24230a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = d.f24229f;
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || map2 != null) {
            bVarB.i(serialDescriptor, 1, kSerializerArr[1], map2);
        }
        if (bVarB.o(serialDescriptor) || map != null) {
            bVarB.i(serialDescriptor, 2, kSerializerArr[2], map);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 4, z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
