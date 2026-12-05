package com.swiggy.app.core.deviceid.lib.info;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d2 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d2 f26400a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d2 d2Var = new d2();
        f26400a = d2Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.app.core.deviceid.lib.info.SensorsInfo", d2Var, 2);
        l1Var.k("hasProximitySensor", true);
        l1Var.k("sensorList", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{com.facebook.appevents.j.x(kotlinx.serialization.internal.h.f88527a), f2.f26404c[1]};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = f2.f26404c;
        boolean z = true;
        int i2 = 0;
        Boolean bool = null;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                bool = (Boolean) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.h.f88527a, bool);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                list = (List) aVarB.x(serialDescriptor, 1, kSerializerArr[1], list);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new f2(i2, bool, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f2 f2Var = (f2) obj;
        f2Var.getClass();
        Boolean bool = f2Var.f26405a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = f2.f26404c;
        if (bVarB.o(serialDescriptor) || bool != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.h.f88527a, bool);
        }
        bVarB.C(serialDescriptor, 1, kSerializerArr[1], f2Var.b);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return kotlinx.serialization.internal.m1.f88555a;
    }
}
