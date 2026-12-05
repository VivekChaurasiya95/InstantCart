package com.moengage.core.internal.rest;

import com.payu.threeDS2.constants.LoggingConstants;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f24554a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        j jVar = new j();
        f24554a = jVar;
        l1 l1Var = new l1(LoggingConstants.FAILURE, jVar, 4);
        l1Var.k(CLConstants.FIELD_ERROR_CODE, false);
        l1Var.k("errorMessage", false);
        l1Var.k("responseHeaders", false);
        l1Var.k("authenticationData", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = l.f24555f;
        return new KSerializer[]{o0.f88561a, z1.f88597a, kSerializerArr[2], com.facebook.appevents.j.x(kSerializerArr[3])};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = l.f24555f;
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        String strM = null;
        Map map = null;
        e eVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                iK = aVarB.k(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                strM = aVarB.m(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                map = (Map) aVarB.x(serialDescriptor, 2, kSerializerArr[2], map);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                eVar = (e) aVarB.n(serialDescriptor, 3, kSerializerArr[3], eVar);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new l(i2, iK, strM, map, eVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = l.f24555f;
        int i2 = lVar.b;
        e eVar = lVar.f24558e;
        bVarB.u(0, i2, serialDescriptor);
        bVarB.z(serialDescriptor, 1, lVar.f24556c);
        bVarB.C(serialDescriptor, 2, kSerializerArr[2], lVar.f24557d);
        if (bVarB.o(serialDescriptor) || eVar != null) {
            bVarB.i(serialDescriptor, 3, kSerializerArr[3], eVar);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
