package com.mixpanel.android.sessionreplay.utils;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f23826a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        c cVar = new c();
        f23826a = cVar;
        l1 l1Var = new l1("com.mixpanel.android.sessionreplay.utils.PayloadInfo", cVar, 6);
        l1Var.k("sessionEvents", false);
        l1Var.k("batchStartTime", false);
        l1Var.k("seq", false);
        l1Var.k("replayId", false);
        l1Var.k("replayLengthMs", false);
        l1Var.k("replayStartTime", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        x xVar = x.f88583a;
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{e.f23827g[0], xVar, o0Var, z1.f88597a, o0Var, xVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = e.f23827g;
        int i2 = 0;
        int iK = 0;
        int iK2 = 0;
        List list = null;
        String strM = null;
        double dC = 0.0d;
        double dC2 = 0.0d;
        boolean z = true;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    list = (List) aVarB.x(serialDescriptor, 0, kSerializerArr[0], list);
                    i2 |= 1;
                    break;
                case 1:
                    dC = aVarB.C(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    iK = aVarB.k(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    strM = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    iK2 = aVarB.k(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    dC2 = aVarB.C(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new e(i2, list, dC, iK, strM, iK2, dC2);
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
        bVarB.C(serialDescriptor, 0, e.f23827g[0], eVar.f23828a);
        bVarB.E(serialDescriptor, 1, eVar.b);
        bVarB.u(2, eVar.f23829c, serialDescriptor);
        bVarB.z(serialDescriptor, 3, eVar.f23830d);
        bVarB.u(4, eVar.f23831e, serialDescriptor);
        bVarB.E(serialDescriptor, 5, eVar.f23832f);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
