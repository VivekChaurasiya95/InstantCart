package com.swiggy.app.core.deviceid.lib.info;

import com.google.mlkit.vision.barcode.common.Barcode;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g2 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g2 f26410a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        g2 g2Var = new g2();
        f26410a = g2Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.app.core.deviceid.lib.info.SettingsInfo", g2Var, 12);
        l1Var.k("isAccessibilityEnabled", true);
        l1Var.k("isAdbEnabled", true);
        l1Var.k("alarmAlertPath", true);
        l1Var.k("dateFormat", true);
        l1Var.k("defaultInputMethod", true);
        l1Var.k("isDevelopmentSettingsEnabled", true);
        l1Var.k("endButtonBehaviour", true);
        l1Var.k("fontScale", true);
        l1Var.k("screenOffTimeout", true);
        l1Var.k("isTouchExplorationEnabled", true);
        l1Var.k("transitionAnimationScale", true);
        l1Var.k("windowAnimationScale", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        KSerializer kSerializerX = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX2 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX3 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX4 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX5 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX6 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX7 = com.facebook.appevents.j.x(z1Var);
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        return new KSerializer[]{kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, kSerializerX5, kSerializerX6, kSerializerX7, com.facebook.appevents.j.x(e0Var), com.facebook.appevents.j.x(kotlinx.serialization.internal.v0.f88578a), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(e0Var), com.facebook.appevents.j.x(e0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Float f2 = null;
        Float f3 = null;
        String str = null;
        boolean z = true;
        Long l2 = null;
        int i2 = 0;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        Float f4 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    f2 = f2;
                    break;
                case 0:
                    str2 = (String) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str2);
                    i2 |= 1;
                    z = z;
                    f2 = f2;
                    break;
                case 1:
                    str3 = (String) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str3);
                    i2 |= 2;
                    z = z;
                    str2 = str2;
                    break;
                case 2:
                    str4 = (String) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str4);
                    i2 |= 4;
                    z = z;
                    str2 = str2;
                    break;
                case 3:
                    str5 = (String) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str5);
                    i2 |= 8;
                    z = z;
                    str2 = str2;
                    break;
                case 4:
                    str6 = (String) aVarB.n(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str6);
                    i2 |= 16;
                    z = z;
                    str2 = str2;
                    break;
                case 5:
                    str7 = (String) aVarB.n(serialDescriptor, 5, kotlinx.serialization.internal.z1.f88597a, str7);
                    i2 |= 32;
                    z = z;
                    str2 = str2;
                    break;
                case 6:
                    str8 = (String) aVarB.n(serialDescriptor, 6, kotlinx.serialization.internal.z1.f88597a, str8);
                    i2 |= 64;
                    z = z;
                    str2 = str2;
                    break;
                case 7:
                    f4 = (Float) aVarB.n(serialDescriptor, 7, kotlinx.serialization.internal.e0.f88518a, f4);
                    i2 |= 128;
                    z = z;
                    str2 = str2;
                    break;
                case 8:
                    l2 = (Long) aVarB.n(serialDescriptor, 8, kotlinx.serialization.internal.v0.f88578a, l2);
                    i2 |= 256;
                    z = z;
                    str2 = str2;
                    break;
                case 9:
                    str = (String) aVarB.n(serialDescriptor, 9, kotlinx.serialization.internal.z1.f88597a, str);
                    i2 |= 512;
                    z = z;
                    str2 = str2;
                    break;
                case 10:
                    f3 = (Float) aVarB.n(serialDescriptor, 10, kotlinx.serialization.internal.e0.f88518a, f3);
                    i2 |= 1024;
                    z = z;
                    str2 = str2;
                    break;
                case 11:
                    f2 = (Float) aVarB.n(serialDescriptor, 11, kotlinx.serialization.internal.e0.f88518a, f2);
                    i2 |= Barcode.FORMAT_PDF417;
                    z = z;
                    str2 = str2;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new i2(i2, str2, str3, str4, str5, str6, str7, str8, f4, l2, str, f3, f2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        i2 i2Var = (i2) obj;
        i2Var.getClass();
        Float f2 = i2Var.f26428l;
        Float f3 = i2Var.f26427k;
        String str = i2Var.f26426j;
        Long l2 = i2Var.f26425i;
        Float f4 = i2Var.f26424h;
        String str2 = i2Var.f26423g;
        String str3 = i2Var.f26422f;
        String str4 = i2Var.f26421e;
        String str5 = i2Var.f26420d;
        String str6 = i2Var.f26419c;
        String str7 = i2Var.b;
        String str8 = i2Var.f26418a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str8 != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str8);
        }
        if (bVarB.o(serialDescriptor) || str7 != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str7);
        }
        if (bVarB.o(serialDescriptor) || str6 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str6);
        }
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 5, kotlinx.serialization.internal.z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 6, kotlinx.serialization.internal.z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || f4 != null) {
            bVarB.i(serialDescriptor, 7, kotlinx.serialization.internal.e0.f88518a, f4);
        }
        if (bVarB.o(serialDescriptor) || l2 != null) {
            bVarB.i(serialDescriptor, 8, kotlinx.serialization.internal.v0.f88578a, l2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 9, kotlinx.serialization.internal.z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || f3 != null) {
            bVarB.i(serialDescriptor, 10, kotlinx.serialization.internal.e0.f88518a, f3);
        }
        if (bVarB.o(serialDescriptor) || f2 != null) {
            bVarB.i(serialDescriptor, 11, kotlinx.serialization.internal.e0.f88518a, f2);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return kotlinx.serialization.internal.m1.f88555a;
    }
}
