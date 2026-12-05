package com.mixpanel.android.sessionreplay.models;

import com.newrelic.agent.android.util.Constants;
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
public final /* synthetic */ class j implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f23680a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        j jVar = new j();
        f23680a = jVar;
        l1 l1Var = new l1("com.mixpanel.android.sessionreplay.models.SessionEventData.AttributesData", jVar, 6);
        l1Var.k("source", false);
        l1Var.k("texts", false);
        l1Var.k(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, false);
        l1Var.k("removes", false);
        l1Var.k("adds", false);
        l1Var.k("discriminator", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = o.f23687h;
        return new KSerializer[]{o0.f88561a, kSerializerArr[1], kSerializerArr[2], kSerializerArr[3], kSerializerArr[4], z1.f88597a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = o.f23687h;
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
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
                    list = (List) aVarB.x(serialDescriptor, 1, kSerializerArr[1], list);
                    i2 |= 2;
                    break;
                case 2:
                    list2 = (List) aVarB.x(serialDescriptor, 2, kSerializerArr[2], list2);
                    i2 |= 4;
                    break;
                case 3:
                    list3 = (List) aVarB.x(serialDescriptor, 3, kSerializerArr[3], list3);
                    i2 |= 8;
                    break;
                case 4:
                    list4 = (List) aVarB.x(serialDescriptor, 4, kSerializerArr[4], list4);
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
        return new o(i2, iK, list, list2, list3, list4, strM);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = o.f23687h;
        int i2 = oVar.b;
        String str = oVar.f23692g;
        bVarB.u(0, i2, serialDescriptor);
        bVarB.C(serialDescriptor, 1, kSerializerArr[1], oVar.f23688c);
        bVarB.C(serialDescriptor, 2, kSerializerArr[2], oVar.f23689d);
        bVarB.C(serialDescriptor, 3, kSerializerArr[3], oVar.f23690e);
        bVarB.C(serialDescriptor, 4, kSerializerArr[4], oVar.f23691f);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES)) {
            bVarB.z(serialDescriptor, 5, str);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
