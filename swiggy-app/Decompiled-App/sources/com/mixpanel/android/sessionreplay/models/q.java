package com.mixpanel.android.sessionreplay.models;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
public final /* synthetic */ class q implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f23693a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        q qVar = new q();
        f23693a = qVar;
        l1 l1Var = new l1("com.mixpanel.android.sessionreplay.models.SessionEventData.DetailedData", qVar, 6);
        l1Var.k("source", false);
        l1Var.k("type", false);
        l1Var.k("id", false);
        l1Var.k(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, false);
        l1Var.k("y", false);
        l1Var.k("discriminator", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{o0Var, o0Var, o0Var, o0Var, o0Var, z1.f88597a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        String strM = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iK = aVarB.k(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    iK2 = aVarB.k(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    iK3 = aVarB.k(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    iK4 = aVarB.k(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    iK5 = aVarB.k(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    strM = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new s(i2, iK, iK2, iK3, iK4, iK5, strM);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        s sVar = (s) obj;
        sVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        int i2 = sVar.b;
        String str = sVar.f23698g;
        bVarB.u(0, i2, serialDescriptor);
        bVarB.u(1, sVar.f23694c, serialDescriptor);
        bVarB.u(2, sVar.f23695d, serialDescriptor);
        bVarB.u(3, sVar.f23696e, serialDescriptor);
        bVarB.u(4, sVar.f23697f, serialDescriptor);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "detailed")) {
            bVarB.z(serialDescriptor, 5, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
