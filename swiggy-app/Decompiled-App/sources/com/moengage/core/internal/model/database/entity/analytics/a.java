package com.moengage.core.internal.model.database.entity.analytics;

import com.facebook.appevents.j;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f24302a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f24302a = aVar;
        l1 l1Var = new l1("com.moengage.core.internal.model.database.entity.analytics.TrafficSourceEntity", aVar, 8);
        l1Var.k("source", true);
        l1Var.k("medium", true);
        l1Var.k("campaign_name", true);
        l1Var.k(FirebaseAnalytics.Param.CAMPAIGN_ID, true);
        l1Var.k("source_url", true);
        l1Var.k(FirebaseAnalytics.Param.CONTENT, true);
        l1Var.k(FirebaseAnalytics.Param.TERM, true);
        l1Var.k("extras", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = c.f24303i;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), kSerializerArr[7]};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = c.f24303i;
        Object obj = null;
        boolean z = true;
        Map map = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        int i2 = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                    i2 |= 1;
                    break;
                case 1:
                    str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                    i2 |= 2;
                    break;
                case 2:
                    str3 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str3);
                    i2 |= 4;
                    break;
                case 3:
                    str4 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str4);
                    i2 |= 8;
                    break;
                case 4:
                    str5 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str5);
                    i2 |= 16;
                    break;
                case 5:
                    str6 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str6);
                    i2 |= 32;
                    break;
                case 6:
                    str7 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str7);
                    i2 |= 64;
                    break;
                case 7:
                    map = (Map) aVarB.x(serialDescriptor, 7, kSerializerArr[7], map);
                    i2 |= 128;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new c(i2, str, str2, str3, str4, str5, str6, str7, map);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        Map map = cVar.f24310h;
        String str = cVar.f24309g;
        String str2 = cVar.f24308f;
        String str3 = cVar.f24307e;
        String str4 = cVar.f24306d;
        String str5 = cVar.f24305c;
        String str6 = cVar.b;
        String str7 = cVar.f24304a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = c.f24303i;
        if (bVarB.o(serialDescriptor) || str7 != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str7);
        }
        if (bVarB.o(serialDescriptor) || str6 != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str6);
        }
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 4, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 5, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 6, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(map, p0.c())) {
            bVarB.C(serialDescriptor, 7, kSerializerArr[7], map);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
