package com.moengage.core.internal.model.data;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f24228a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b0 b0Var = new b0();
        f24228a = b0Var;
        l1 l1Var = new l1("com.moengage.core.internal.model.data.ReportSyncMeta", b0Var, 14);
        l1Var.k("bid", true);
        l1Var.k("request_time", true);
        l1Var.k("b_num", true);
        l1Var.k("source", true);
        l1Var.k("session", true);
        l1Var.k("dev_pref", true);
        l1Var.k("integratedModules", true);
        l1Var.k("integrations", true);
        l1Var.k("featuresUsage", true);
        l1Var.k(AnalyticsAttribute.APP_EXIT_APP_STATE_ATTRIBUTE, true);
        l1Var.k("t_p", true);
        l1Var.k("r_c", true);
        l1Var.k("r_r", true);
        l1Var.k("l_b", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = d0.o;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), v0.f88578a, kSerializerArr[3], com.facebook.appevents.j.x(k.f24269a), com.facebook.appevents.j.x(com.moengage.core.internal.model.network.data.i.f24403a), com.facebook.appevents.j.x(kSerializerArr[6]), com.facebook.appevents.j.x(kSerializerArr[7]), com.facebook.appevents.j.x(kSerializerArr[8]), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(kSerializerArr[10]), com.facebook.appevents.j.x(o0.f88561a), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(kotlinx.serialization.json.b0.f88607a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = d0.o;
        long jG = 0;
        ReportSyncTriggerPoint reportSyncTriggerPoint = null;
        String str = null;
        Map map = null;
        List list = null;
        Integer num = null;
        com.moengage.core.internal.model.network.data.k kVar = null;
        Map map2 = null;
        int i2 = 0;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        kotlinx.serialization.json.z zVar = null;
        List list2 = null;
        m mVar = null;
        boolean z = true;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    reportSyncTriggerPoint = reportSyncTriggerPoint;
                    str = str;
                    break;
                case 0:
                    str2 = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str2);
                    i2 |= 1;
                    reportSyncTriggerPoint = reportSyncTriggerPoint;
                    str = str;
                    break;
                case 1:
                    str3 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str3);
                    i2 |= 2;
                    reportSyncTriggerPoint = reportSyncTriggerPoint;
                    str2 = str2;
                    break;
                case 2:
                    jG = aVarB.g(serialDescriptor, 2);
                    i2 |= 4;
                    str2 = str2;
                    break;
                case 3:
                    list2 = (List) aVarB.x(serialDescriptor, 3, kSerializerArr[3], list2);
                    i2 |= 8;
                    str2 = str2;
                    str3 = str3;
                    break;
                case 4:
                    mVar = (m) aVarB.n(serialDescriptor, 4, k.f24269a, mVar);
                    i2 |= 16;
                    str2 = str2;
                    str3 = str3;
                    break;
                case 5:
                    kVar = (com.moengage.core.internal.model.network.data.k) aVarB.n(serialDescriptor, 5, com.moengage.core.internal.model.network.data.i.f24403a, kVar);
                    i2 |= 32;
                    str2 = str2;
                    str3 = str3;
                    break;
                case 6:
                    map2 = (Map) aVarB.n(serialDescriptor, 6, kSerializerArr[6], map2);
                    i2 |= 64;
                    str2 = str2;
                    str3 = str3;
                    break;
                case 7:
                    list = (List) aVarB.n(serialDescriptor, 7, kSerializerArr[7], list);
                    i2 |= 128;
                    str2 = str2;
                    str3 = str3;
                    break;
                case 8:
                    map = (Map) aVarB.n(serialDescriptor, 8, kSerializerArr[8], map);
                    i2 |= 256;
                    str2 = str2;
                    str3 = str3;
                    break;
                case 9:
                    str = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str);
                    i2 |= 512;
                    str2 = str2;
                    str3 = str3;
                    break;
                case 10:
                    reportSyncTriggerPoint = (ReportSyncTriggerPoint) aVarB.n(serialDescriptor, 10, kSerializerArr[10], reportSyncTriggerPoint);
                    i2 |= 1024;
                    str2 = str2;
                    str3 = str3;
                    break;
                case 11:
                    num = (Integer) aVarB.n(serialDescriptor, 11, o0.f88561a, num);
                    i2 |= Barcode.FORMAT_PDF417;
                    str2 = str2;
                    str3 = str3;
                    break;
                case 12:
                    str4 = (String) aVarB.n(serialDescriptor, 12, z1.f88597a, str4);
                    i2 |= 4096;
                    str2 = str2;
                    str3 = str3;
                    break;
                case 13:
                    zVar = (kotlinx.serialization.json.z) aVarB.n(serialDescriptor, 13, kotlinx.serialization.json.b0.f88607a, zVar);
                    i2 |= 8192;
                    str2 = str2;
                    str3 = str3;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        String str5 = str;
        aVarB.c(serialDescriptor);
        return new d0(i2, str2, str3, jG, list2, mVar, kVar, map2, list, map, str5, reportSyncTriggerPoint, num, str4, zVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d0 d0Var = (d0) obj;
        d0Var.getClass();
        Map map = d0Var.f24241i;
        List list = d0Var.f24240h;
        Map map2 = d0Var.f24239g;
        com.moengage.core.internal.model.network.data.k kVar = d0Var.f24238f;
        m mVar = d0Var.f24237e;
        List list2 = d0Var.f24236d;
        long j2 = d0Var.f24235c;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = d0.o;
        if (bVarB.o(serialDescriptor) || d0Var.f24234a != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, d0Var.f24234a);
        }
        if (bVarB.o(serialDescriptor) || d0Var.b != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, d0Var.b);
        }
        if (bVarB.o(serialDescriptor) || j2 != -1) {
            bVarB.F(serialDescriptor, 2, j2);
        }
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
        if (bVarB.o(serialDescriptor) || d0Var.f24242j != null) {
            bVarB.i(serialDescriptor, 9, z1.f88597a, d0Var.f24242j);
        }
        if (bVarB.o(serialDescriptor) || d0Var.f24243k != null) {
            bVarB.i(serialDescriptor, 10, kSerializerArr[10], d0Var.f24243k);
        }
        if (bVarB.o(serialDescriptor) || d0Var.f24244l != null) {
            bVarB.i(serialDescriptor, 11, o0.f88561a, d0Var.f24244l);
        }
        if (bVarB.o(serialDescriptor) || d0Var.f24245m != null) {
            bVarB.i(serialDescriptor, 12, z1.f88597a, d0Var.f24245m);
        }
        if (bVarB.o(serialDescriptor) || d0Var.n != null) {
            bVarB.i(serialDescriptor, 13, kotlinx.serialization.json.b0.f88607a, d0Var.n);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
