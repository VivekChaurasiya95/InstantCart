package com.moengage.core.internal.model.network.data;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f24398a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        f fVar = new f();
        f24398a = fVar;
        l1 l1Var = new l1("com.moengage.core.internal.model.network.data.DeviceMeta", fVar, 4);
        l1Var.k("bid", false);
        l1Var.k("request_time", false);
        l1Var.k("dev_pref", false);
        l1Var.k("integrations", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerX = com.facebook.appevents.j.x(h.f24399e[3]);
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, i.f24403a, kSerializerX};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = h.f24399e;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        k kVar = null;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                strM2 = aVarB.m(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                kVar = (k) aVarB.x(serialDescriptor, 2, i.f24403a, kVar);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                list = (List) aVarB.n(serialDescriptor, 3, kSerializerArr[3], list);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new h(i2, strM, strM2, kVar, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        h hVar = (h) obj;
        hVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = h.f24399e;
        bVarB.z(serialDescriptor, 0, hVar.f24400a);
        bVarB.z(serialDescriptor, 1, hVar.b);
        bVarB.C(serialDescriptor, 2, i.f24403a, hVar.f24401c);
        bVarB.i(serialDescriptor, 3, kSerializerArr[3], hVar.f24402d);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
