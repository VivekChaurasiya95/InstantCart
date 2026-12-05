package com.mixpanel.android.sessionreplay.models;

import com.newrelic.agent.android.util.Constants;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f23662a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        e0 e0Var = new e0();
        f23662a = e0Var;
        l1 l1Var = new l1("com.mixpanel.android.sessionreplay.models.SessionNode", e0Var, 10);
        l1Var.k("type", false);
        l1Var.k("name", true);
        l1Var.k("publicId", true);
        l1Var.k("systemId", true);
        l1Var.k("tagName", true);
        l1Var.k(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, true);
        l1Var.k("textContent", true);
        l1Var.k("isStyle", true);
        l1Var.k("childNodes", true);
        l1Var.k("id", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = g0.f23667k;
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX2 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX3 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX4 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX5 = com.facebook.appevents.j.x(kSerializerArr[5]);
        KSerializer kSerializerX6 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX7 = com.facebook.appevents.j.x(kotlinx.serialization.internal.h.f88527a);
        KSerializer kSerializerX8 = com.facebook.appevents.j.x(new kotlinx.serialization.internal.e(f23662a, 0));
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{o0Var, kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, kSerializerX5, kSerializerX6, kSerializerX7, kSerializerX8, o0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        KSerializer[] kSerializerArr;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr2 = g0.f23667k;
        int i2 = 0;
        int iK = 0;
        int iK2 = 0;
        List list = null;
        boolean z = true;
        Boolean bool = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Map map = null;
        String str5 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iK = aVarB.k(serialDescriptor, 0);
                    i2 |= 1;
                    continue;
                case 1:
                    kSerializerArr = kSerializerArr2;
                    str = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str);
                    i2 |= 2;
                    break;
                case 2:
                    kSerializerArr = kSerializerArr2;
                    str2 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str2);
                    i2 |= 4;
                    break;
                case 3:
                    kSerializerArr = kSerializerArr2;
                    str3 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str3);
                    i2 |= 8;
                    break;
                case 4:
                    kSerializerArr = kSerializerArr2;
                    str4 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str4);
                    i2 |= 16;
                    break;
                case 5:
                    kSerializerArr = kSerializerArr2;
                    map = (Map) aVarB.n(serialDescriptor, 5, kSerializerArr[5], map);
                    i2 |= 32;
                    break;
                case 6:
                    kSerializerArr = kSerializerArr2;
                    str5 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str5);
                    i2 |= 64;
                    break;
                case 7:
                    kSerializerArr = kSerializerArr2;
                    bool = (Boolean) aVarB.n(serialDescriptor, 7, kotlinx.serialization.internal.h.f88527a, bool);
                    i2 |= 128;
                    break;
                case 8:
                    kSerializerArr = kSerializerArr2;
                    list = (List) aVarB.n(serialDescriptor, 8, new kotlinx.serialization.internal.e(f23662a, 0), list);
                    i2 |= 256;
                    break;
                case 9:
                    iK2 = aVarB.k(serialDescriptor, 9);
                    i2 |= 512;
                    continue;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
            kSerializerArr2 = kSerializerArr;
        }
        aVarB.c(serialDescriptor);
        return new g0(i2, iK, str, str2, str3, str4, map, str5, bool, list, iK2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        g0 g0Var = (g0) obj;
        g0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = g0.f23667k;
        int i2 = g0Var.f23668a;
        List list = g0Var.f23675i;
        Boolean bool = g0Var.f23674h;
        String str = g0Var.f23673g;
        Map map = g0Var.f23672f;
        String str2 = g0Var.f23671e;
        String str3 = g0Var.f23670d;
        String str4 = g0Var.f23669c;
        String str5 = g0Var.b;
        bVarB.u(0, i2, serialDescriptor);
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 4, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || map != null) {
            bVarB.i(serialDescriptor, 5, kSerializerArr[5], map);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 6, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || bool != null) {
            bVarB.i(serialDescriptor, 7, kotlinx.serialization.internal.h.f88527a, bool);
        }
        if (bVarB.o(serialDescriptor) || list != null) {
            bVarB.i(serialDescriptor, 8, new kotlinx.serialization.internal.e(f23662a, 0), list);
        }
        bVarB.u(9, g0Var.f23676j, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
