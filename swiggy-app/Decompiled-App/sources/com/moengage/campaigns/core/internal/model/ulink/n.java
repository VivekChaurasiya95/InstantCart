package com.moengage.campaigns.core.internal.model.ulink;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f23875a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        n nVar = new n();
        f23875a = nVar;
        l1 l1Var = new l1("com.moengage.campaigns.core.internal.model.ulink.UniversalLinkClickTrackMetaData", nVar, 8);
        l1Var.k("app_id", false);
        l1Var.k(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, false);
        l1Var.k("project_code", true);
        l1Var.k("sdk_ver", false);
        l1Var.k("app_ver", false);
        l1Var.k("os", false);
        l1Var.k("unique_id", false);
        l1Var.k("device_unique_id", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, com.facebook.appevents.j.x(z1Var), z1Var, z1Var, z1Var, z1Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Object obj = null;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String str = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    str = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str);
                    i2 |= 4;
                    break;
                case 3:
                    strM3 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    continue;
                case 4:
                    strM4 = aVarB.m(serialDescriptor, 4);
                    i2 |= 16;
                    continue;
                case 5:
                    strM5 = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    continue;
                case 6:
                    strM6 = aVarB.m(serialDescriptor, 6);
                    i2 |= 64;
                    continue;
                case 7:
                    strM7 = aVarB.m(serialDescriptor, 7);
                    i2 |= 128;
                    continue;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new p(i2, strM, strM2, str, strM3, strM4, strM5, strM6, strM7);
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
        String str = pVar.f23876a;
        String str2 = pVar.f23877c;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, pVar.b);
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str2);
        }
        bVarB.z(serialDescriptor, 3, pVar.f23878d);
        bVarB.z(serialDescriptor, 4, pVar.f23879e);
        bVarB.z(serialDescriptor, 5, pVar.f23880f);
        bVarB.z(serialDescriptor, 6, pVar.f23881g);
        bVarB.z(serialDescriptor, 7, pVar.f23882h);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
