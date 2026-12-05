package com.moengage.core.internal.model.data;

import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f24246a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        e eVar = new e();
        f24246a = eVar;
        l1 l1Var = new l1("com.moengage.core.internal.model.data.BatchMetaData", eVar, 9);
        l1Var.k("bid", false);
        l1Var.k("request_time", false);
        l1Var.k("b_num", false);
        l1Var.k("source", true);
        l1Var.k("session", true);
        l1Var.k("dev_pref", true);
        l1Var.k("integratedModules", true);
        l1Var.k("integrations", true);
        l1Var.k("featuresUsage", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = g.f24248j;
        KSerializer kSerializer = kSerializerArr[3];
        KSerializer kSerializerX = com.facebook.appevents.j.x(k.f24269a);
        KSerializer kSerializerX2 = com.facebook.appevents.j.x(com.moengage.core.internal.model.network.data.i.f24403a);
        KSerializer kSerializerX3 = com.facebook.appevents.j.x(kSerializerArr[6]);
        KSerializer kSerializerX4 = com.facebook.appevents.j.x(kSerializerArr[7]);
        KSerializer kSerializerX5 = com.facebook.appevents.j.x(kSerializerArr[8]);
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, v0.f88578a, kSerializer, kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, kSerializerX5};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        KSerializer[] kSerializerArr;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr2 = g.f24248j;
        long jG = 0;
        Map map = null;
        List list = null;
        boolean z = true;
        com.moengage.core.internal.model.network.data.k kVar = null;
        Map map2 = null;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        List list2 = null;
        m mVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    kSerializerArr = kSerializerArr2;
                    z = false;
                    break;
                case 0:
                    kSerializerArr = kSerializerArr2;
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    kSerializerArr = kSerializerArr2;
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    kSerializerArr = kSerializerArr2;
                    jG = aVarB.g(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    kSerializerArr = kSerializerArr2;
                    list2 = (List) aVarB.x(serialDescriptor, 3, kSerializerArr[3], list2);
                    i2 |= 8;
                    break;
                case 4:
                    kSerializerArr = kSerializerArr2;
                    mVar = (m) aVarB.n(serialDescriptor, 4, k.f24269a, mVar);
                    i2 |= 16;
                    break;
                case 5:
                    kSerializerArr = kSerializerArr2;
                    kVar = (com.moengage.core.internal.model.network.data.k) aVarB.n(serialDescriptor, 5, com.moengage.core.internal.model.network.data.i.f24403a, kVar);
                    i2 |= 32;
                    break;
                case 6:
                    kSerializerArr = kSerializerArr2;
                    map2 = (Map) aVarB.n(serialDescriptor, 6, kSerializerArr[6], map2);
                    i2 |= 64;
                    break;
                case 7:
                    kSerializerArr = kSerializerArr2;
                    list = (List) aVarB.n(serialDescriptor, 7, kSerializerArr[7], list);
                    i2 |= 128;
                    break;
                case 8:
                    kSerializerArr = kSerializerArr2;
                    map = (Map) aVarB.n(serialDescriptor, 8, kSerializerArr2[8], map);
                    i2 |= 256;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
            kSerializerArr2 = kSerializerArr;
        }
        aVarB.c(serialDescriptor);
        return new g(i2, strM, strM2, jG, list2, mVar, kVar, map2, list, map);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        g gVar = (g) obj;
        gVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = g.f24248j;
        String str = gVar.f24249a;
        Map map = gVar.f24256i;
        List list = gVar.f24255h;
        Map map2 = gVar.f24254g;
        com.moengage.core.internal.model.network.data.k kVar = gVar.f24253f;
        m mVar = gVar.f24252e;
        List list2 = gVar.f24251d;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, gVar.b);
        bVarB.F(serialDescriptor, 2, gVar.f24250c);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list2, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 3, kSerializerArr[3], list2);
        }
        if (bVarB.o(serialDescriptor) || mVar != null) {
            bVarB.i(serialDescriptor, 4, k.f24269a, mVar);
        }
        if (bVarB.o(serialDescriptor) || kVar != null) {
            bVarB.i(serialDescriptor, 5, com.moengage.core.internal.model.network.data.i.f24403a, kVar);
        }
        if (bVarB.o(serialDescriptor) || map2 != null) {
            bVarB.i(serialDescriptor, 6, kSerializerArr[6], map2);
        }
        if (bVarB.o(serialDescriptor) || list != null) {
            bVarB.i(serialDescriptor, 7, kSerializerArr[7], list);
        }
        if (bVarB.o(serialDescriptor) || map != null) {
            bVarB.i(serialDescriptor, 8, kSerializerArr[8], map);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
