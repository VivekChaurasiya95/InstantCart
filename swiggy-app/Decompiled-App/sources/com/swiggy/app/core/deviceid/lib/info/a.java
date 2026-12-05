package com.swiggy.app.core.deviceid.lib.info;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26384a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f26384a = aVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.app.core.deviceid.lib.info.Application", aVar, 8);
        l1Var.k(RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, false);
        l1Var.k("versionName", false);
        l1Var.k("versionCode", false);
        l1Var.k("firstInstallTime", false);
        l1Var.k("lastUpdateTime", false);
        l1Var.k("sourceDir", false);
        l1Var.k("dataDir", false);
        l1Var.k("targetSdkVersion", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        kotlinx.serialization.internal.o0 o0Var = kotlinx.serialization.internal.o0.f88561a;
        kotlinx.serialization.internal.v0 v0Var = kotlinx.serialization.internal.v0.f88578a;
        return new KSerializer[]{z1Var, z1Var, o0Var, v0Var, v0Var, z1Var, z1Var, o0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        int i2 = 0;
        int iK = 0;
        int iK2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        long jG = 0;
        long jG2 = 0;
        boolean z = true;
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
                    iK = aVarB.k(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    jG = aVarB.g(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    jG2 = aVarB.g(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    strM3 = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    strM4 = aVarB.m(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                case 7:
                    iK2 = aVarB.k(serialDescriptor, 7);
                    i2 |= 128;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, strM, strM2, iK, jG, jG2, strM3, strM4, iK2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.z(serialDescriptor, 0, cVar.f26389a);
        bVarB.z(serialDescriptor, 1, cVar.b);
        bVarB.u(2, cVar.f26390c, serialDescriptor);
        bVarB.F(serialDescriptor, 3, cVar.f26391d);
        bVarB.F(serialDescriptor, 4, cVar.f26392e);
        bVarB.z(serialDescriptor, 5, cVar.f26393f);
        bVarB.z(serialDescriptor, 6, cVar.f26394g);
        bVarB.u(7, cVar.f26395h, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return kotlinx.serialization.internal.m1.f88555a;
    }
}
