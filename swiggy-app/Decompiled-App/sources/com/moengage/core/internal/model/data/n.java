package com.moengage.core.internal.model.data;

import com.google.firebase.analytics.FirebaseAnalytics;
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
public final /* synthetic */ class n implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f24271a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        n nVar = new n();
        f24271a = nVar;
        l1 l1Var = new l1("com.moengage.core.internal.model.data.BatchSource", nVar, 8);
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
        KSerializer[] kSerializerArr = p.f24272i;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(kSerializerArr[7])};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = p.f24272i;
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
                    map = (Map) aVarB.n(serialDescriptor, 7, kSerializerArr[7], map);
                    i2 |= 128;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new p(i2, str, str2, str3, str4, str5, str6, str7, map);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        p pVar = (p) obj;
        pVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        p.b(pVar, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
