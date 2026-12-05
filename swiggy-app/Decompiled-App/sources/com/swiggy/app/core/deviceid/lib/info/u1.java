package com.swiggy.app.core.deviceid.lib.info;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u1 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u1 f26496a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        u1 u1Var = new u1();
        f26496a = u1Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.app.core.deviceid.lib.info.PackageManagerInfo", u1Var, 10);
        l1Var.k("clientAppName", false);
        l1Var.k("clientAppPackage", false);
        l1Var.k("clientAppVersionName", false);
        l1Var.k("clientAppVersionCode", false);
        l1Var.k("isPackageDebuggable", false);
        l1Var.k("clientAppInstallTime", false);
        l1Var.k("clientAppInstallPath", false);
        l1Var.k("installSource", true);
        l1Var.k("signatureHashcode", true);
        l1Var.k("applicationList", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = w1.f26500k;
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, kotlinx.serialization.internal.o0.f88561a, kotlinx.serialization.internal.h.f88527a, kotlinx.serialization.internal.v0.f88578a, z1Var, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), kSerializerArr[9]};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = w1.f26500k;
        long jG = 0;
        List list = null;
        boolean z = true;
        String str = null;
        String str2 = null;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        int iK = 0;
        boolean z2 = false;
        String strM4 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    strM3 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    iK = aVarB.k(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    z2 = aVarB.z(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    jG = aVarB.g(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    strM4 = aVarB.m(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                case 7:
                    str = (String) aVarB.n(serialDescriptor, 7, kotlinx.serialization.internal.z1.f88597a, str);
                    i2 |= 128;
                    break;
                case 8:
                    str2 = (String) aVarB.n(serialDescriptor, 8, kotlinx.serialization.internal.z1.f88597a, str2);
                    i2 |= 256;
                    break;
                case 9:
                    list = (List) aVarB.x(serialDescriptor, 9, kSerializerArr[9], list);
                    i2 |= 512;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new w1(i2, strM, strM2, strM3, iK, z2, jG, strM4, str, str2, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        w1 w1Var = (w1) obj;
        w1Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = w1.f26500k;
        String str = w1Var.f26501a;
        String str2 = w1Var.f26508i;
        String str3 = w1Var.f26507h;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, w1Var.b);
        bVarB.z(serialDescriptor, 2, w1Var.f26502c);
        bVarB.u(3, w1Var.f26503d, serialDescriptor);
        bVarB.y(serialDescriptor, 4, w1Var.f26504e);
        bVarB.F(serialDescriptor, 5, w1Var.f26505f);
        bVarB.z(serialDescriptor, 6, w1Var.f26506g);
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 7, kotlinx.serialization.internal.z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 8, kotlinx.serialization.internal.z1.f88597a, str2);
        }
        bVarB.C(serialDescriptor, 9, kSerializerArr[9], w1Var.f26509j);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return kotlinx.serialization.internal.m1.f88555a;
    }
}
