package com.swiggy.app.core.deviceid.lib.info;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyper.constants.LogSubCategory;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r1 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r1 f26477a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        r1 r1Var = new r1();
        f26477a = r1Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.app.core.deviceid.lib.info.OsBuildInfo", r1Var, 11);
        l1Var.k("manufacturerName", true);
        l1Var.k("modelName", true);
        l1Var.k("product", true);
        l1Var.k("brand", true);
        l1Var.k(AnalyticsAttribute.OS_VERSION_ATTRIBUTE, true);
        l1Var.k("sdkVersion", true);
        l1Var.k("board", true);
        l1Var.k(LogSubCategory.Context.DEVICE, true);
        l1Var.k(AnalyticsAttribute.APP_EXIT_FINGERPRINT_ATTRIBUTE, true);
        l1Var.k("kernelVersion", true);
        l1Var.k("buildId", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        return new KSerializer[]{com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        String str = null;
        String str2 = null;
        boolean z = true;
        String str3 = null;
        int i2 = 0;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str4 = (String) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str4);
                    i2 |= 1;
                    break;
                case 1:
                    str5 = (String) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str5);
                    i2 |= 2;
                    break;
                case 2:
                    str6 = (String) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str6);
                    i2 |= 4;
                    break;
                case 3:
                    str7 = (String) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str7);
                    i2 |= 8;
                    break;
                case 4:
                    str8 = (String) aVarB.n(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str8);
                    i2 |= 16;
                    break;
                case 5:
                    str9 = (String) aVarB.n(serialDescriptor, 5, kotlinx.serialization.internal.z1.f88597a, str9);
                    i2 |= 32;
                    break;
                case 6:
                    str10 = (String) aVarB.n(serialDescriptor, 6, kotlinx.serialization.internal.z1.f88597a, str10);
                    i2 |= 64;
                    break;
                case 7:
                    str11 = (String) aVarB.n(serialDescriptor, 7, kotlinx.serialization.internal.z1.f88597a, str11);
                    i2 |= 128;
                    break;
                case 8:
                    str3 = (String) aVarB.n(serialDescriptor, 8, kotlinx.serialization.internal.z1.f88597a, str3);
                    i2 |= 256;
                    break;
                case 9:
                    str2 = (String) aVarB.n(serialDescriptor, 9, kotlinx.serialization.internal.z1.f88597a, str2);
                    i2 |= 512;
                    break;
                case 10:
                    str = (String) aVarB.n(serialDescriptor, 10, kotlinx.serialization.internal.z1.f88597a, str);
                    i2 |= 1024;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
            z = z;
        }
        aVarB.c(serialDescriptor);
        return new t1(i2, str4, str5, str6, str7, str8, str9, str10, str11, str3, str2, str);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        t1 t1Var = (t1) obj;
        t1Var.getClass();
        String str = t1Var.f26490k;
        String str2 = t1Var.f26489j;
        String str3 = t1Var.f26488i;
        String str4 = t1Var.f26487h;
        String str5 = t1Var.f26486g;
        String str6 = t1Var.f26485f;
        String str7 = t1Var.f26484e;
        String str8 = t1Var.f26483d;
        String str9 = t1Var.f26482c;
        String str10 = t1Var.b;
        String str11 = t1Var.f26481a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str11 != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str11);
        }
        if (bVarB.o(serialDescriptor) || str10 != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str10);
        }
        if (bVarB.o(serialDescriptor) || str9 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str9);
        }
        if (bVarB.o(serialDescriptor) || str8 != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str8);
        }
        if (bVarB.o(serialDescriptor) || str7 != null) {
            bVarB.i(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str7);
        }
        if (bVarB.o(serialDescriptor) || str6 != null) {
            bVarB.i(serialDescriptor, 5, kotlinx.serialization.internal.z1.f88597a, str6);
        }
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 6, kotlinx.serialization.internal.z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 7, kotlinx.serialization.internal.z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 8, kotlinx.serialization.internal.z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 9, kotlinx.serialization.internal.z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 10, kotlinx.serialization.internal.z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return kotlinx.serialization.internal.m1.f88555a;
    }
}
