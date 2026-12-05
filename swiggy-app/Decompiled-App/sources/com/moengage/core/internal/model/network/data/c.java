package com.moengage.core.internal.model.network.data;

import com.google.mlkit.vision.barcode.common.Barcode;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.b0;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f24385a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        c cVar = new c();
        f24385a = cVar;
        l1 l1Var = new l1("com.moengage.core.internal.model.network.data.DeviceDataPayload", cVar, 15);
        l1Var.k("OS_VERSION", false);
        l1Var.k("OS_API_LEVEL", false);
        l1Var.k("DEVICE", false);
        l1Var.k("MODEL", false);
        l1Var.k("PRODUCT", false);
        l1Var.k("MANUFACTURER", false);
        l1Var.k("CARRIER", true);
        l1Var.k("DENSITYDPI", true);
        l1Var.k("WIDTH", true);
        l1Var.k("HEIGHT", true);
        l1Var.k("MOE_GAID", true);
        l1Var.k("MOE_ISLAT", true);
        l1Var.k("DEVICE_ID", true);
        l1Var.k("meta", false);
        l1Var.k("query_params", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = com.facebook.appevents.j.x(z1Var);
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{kSerializerX, com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(z1Var), f.f24398a, b0.f88607a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        String str;
        String str2;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Integer num = null;
        String str3 = null;
        Integer num2 = null;
        String str4 = null;
        Integer num3 = null;
        int i2 = 0;
        h hVar = null;
        z zVar = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        Integer num4 = null;
        boolean z = true;
        String str10 = null;
        Integer num5 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    str = str10;
                    z = false;
                    str3 = str3;
                    str6 = str6;
                    str10 = str;
                    num = num;
                    break;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str10);
                    i2 |= 1;
                    str3 = str3;
                    str5 = str5;
                    str6 = str6;
                    str10 = str;
                    num = num;
                    break;
                case 1:
                    str2 = str6;
                    num5 = (Integer) aVarB.n(serialDescriptor, 1, o0.f88561a, num5);
                    i2 |= 2;
                    str5 = str5;
                    str6 = str2;
                    num = num;
                    break;
                case 2:
                    str2 = str6;
                    str5 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str5);
                    i2 |= 4;
                    str6 = str2;
                    num = num;
                    break;
                case 3:
                    num = num;
                    str6 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str6);
                    i2 |= 8;
                    str5 = str5;
                    num = num;
                    break;
                case 4:
                    str7 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str7);
                    i2 |= 16;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 5:
                    str8 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str8);
                    i2 |= 32;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 6:
                    str9 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str9);
                    i2 |= 64;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 7:
                    num4 = (Integer) aVarB.n(serialDescriptor, 7, o0.f88561a, num4);
                    i2 |= 128;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 8:
                    num3 = (Integer) aVarB.n(serialDescriptor, 8, o0.f88561a, num3);
                    i2 |= 256;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 9:
                    num2 = (Integer) aVarB.n(serialDescriptor, 9, o0.f88561a, num2);
                    i2 |= 512;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 10:
                    str3 = (String) aVarB.n(serialDescriptor, 10, z1.f88597a, str3);
                    i2 |= 1024;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 11:
                    num = (Integer) aVarB.n(serialDescriptor, 11, o0.f88561a, num);
                    i2 |= Barcode.FORMAT_PDF417;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 12:
                    str4 = (String) aVarB.n(serialDescriptor, 12, z1.f88597a, str4);
                    i2 |= 4096;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 13:
                    hVar = (h) aVarB.x(serialDescriptor, 13, f.f24398a, hVar);
                    i2 |= 8192;
                    str5 = str5;
                    str6 = str6;
                    break;
                case 14:
                    zVar = (z) aVarB.x(serialDescriptor, 14, b0.f88607a, zVar);
                    i2 |= 16384;
                    str5 = str5;
                    str6 = str6;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        Integer num6 = num;
        String str11 = str6;
        aVarB.c(serialDescriptor);
        return new e(i2, str10, num5, str5, str11, str7, str8, str9, num4, num3, num2, str3, num6, str4, hVar, zVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        z1 z1Var = z1.f88597a;
        String str = eVar.f24386a;
        String str2 = eVar.f24397m;
        Integer num = eVar.f24396l;
        String str3 = eVar.f24395k;
        Integer num2 = eVar.f24394j;
        Integer num3 = eVar.f24393i;
        Integer num4 = eVar.f24392h;
        String str4 = eVar.f24391g;
        bVarB.i(serialDescriptor, 0, z1Var, str);
        o0 o0Var = o0.f88561a;
        bVarB.i(serialDescriptor, 1, o0Var, eVar.b);
        bVarB.i(serialDescriptor, 2, z1Var, eVar.f24387c);
        bVarB.i(serialDescriptor, 3, z1Var, eVar.f24388d);
        bVarB.i(serialDescriptor, 4, z1Var, eVar.f24389e);
        bVarB.i(serialDescriptor, 5, z1Var, eVar.f24390f);
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 6, z1Var, str4);
        }
        if (bVarB.o(serialDescriptor) || num4 != null) {
            bVarB.i(serialDescriptor, 7, o0Var, num4);
        }
        if (bVarB.o(serialDescriptor) || num3 != null) {
            bVarB.i(serialDescriptor, 8, o0Var, num3);
        }
        if (bVarB.o(serialDescriptor) || num2 != null) {
            bVarB.i(serialDescriptor, 9, o0Var, num2);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 10, z1Var, str3);
        }
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 11, o0Var, num);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 12, z1Var, str2);
        }
        bVarB.C(serialDescriptor, 13, f.f24398a, eVar.n);
        bVarB.C(serialDescriptor, 14, b0.f88607a, eVar.o);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
