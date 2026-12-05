package com.moengage.core.internal.model.data;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f24282a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        t tVar = new t();
        f24282a = tVar;
        l1 l1Var = new l1("com.moengage.core.internal.model.data.DeviceAttributeDataPoint", tVar, 4);
        l1Var.k("name", false);
        l1Var.k("value", false);
        l1Var.k("type", true);
        l1Var.k("gmt_ts", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = v.f24283f;
        return new KSerializer[]{z1.f88597a, kSerializerArr[1], com.facebook.appevents.j.x(kSerializerArr[2]), v0.f88578a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = v.f24283f;
        int i2 = 0;
        String strM = null;
        Object objX = null;
        DeviceAttributeType deviceAttributeType = null;
        long jG = 0;
        boolean z = true;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                objX = aVarB.x(serialDescriptor, 1, kSerializerArr[1], objX);
                i2 |= 2;
            } else if (iO == 2) {
                deviceAttributeType = (DeviceAttributeType) aVarB.n(serialDescriptor, 2, kSerializerArr[2], deviceAttributeType);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                jG = aVarB.g(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new v(i2, strM, objX, deviceAttributeType, jG);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        v vVar = (v) obj;
        vVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = v.f24283f;
        String str = vVar.f24284a;
        DeviceAttributeType deviceAttributeType = vVar.f24285c;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.C(serialDescriptor, 1, kSerializerArr[1], vVar.b);
        if (bVarB.o(serialDescriptor) || deviceAttributeType != null) {
            bVarB.i(serialDescriptor, 2, kSerializerArr[2], deviceAttributeType);
        }
        bVarB.F(serialDescriptor, 3, vVar.f24287e);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
