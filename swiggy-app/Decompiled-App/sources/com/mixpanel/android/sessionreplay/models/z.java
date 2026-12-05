package com.mixpanel.android.sessionreplay.models;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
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
public final /* synthetic */ class z implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f23704a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        z zVar = new z();
        f23704a = zVar;
        l1 l1Var = new l1("com.mixpanel.android.sessionreplay.models.SessionEventData.PositionData", zVar, 3);
        l1Var.k("source", false);
        l1Var.k("positions", false);
        l1Var.k("discriminator", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{o0.f88561a, b0.f23650e[1], z1.f88597a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = b0.f23650e;
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        List list = null;
        String strM = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                iK = aVarB.k(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                list = (List) aVarB.x(serialDescriptor, 1, kSerializerArr[1], list);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                strM = aVarB.m(serialDescriptor, 2);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new b0(strM, i2, iK, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        b0 b0Var = (b0) obj;
        b0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = b0.f23650e;
        int i2 = b0Var.b;
        String str = b0Var.f23652d;
        bVarB.u(0, i2, serialDescriptor);
        bVarB.C(serialDescriptor, 1, kSerializerArr[1], b0Var.f23651c);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "position")) {
            bVarB.z(serialDescriptor, 2, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
