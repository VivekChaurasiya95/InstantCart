package com.moengage.core.internal.model.network.config;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.json.b0;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f24367a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        f fVar = new f();
        f24367a = fVar;
        l1 l1Var = new l1("com.moengage.core.internal.model.network.config.ConfigPayload", fVar, 2);
        l1Var.k("query_params", false);
        l1Var.k("meta", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{b0.f88607a, com.facebook.appevents.j.x(c.f24365a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        z zVar = null;
        e eVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                zVar = (z) aVarB.x(serialDescriptor, 0, b0.f88607a, zVar);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                eVar = (e) aVarB.n(serialDescriptor, 1, c.f24365a, eVar);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new h(i2, zVar, eVar);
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
        b0 b0Var = b0.f88607a;
        z zVar = hVar.f24368a;
        e eVar = hVar.b;
        bVarB.C(serialDescriptor, 0, b0Var, zVar);
        if (bVarB.o(serialDescriptor) || eVar != null) {
            bVarB.i(serialDescriptor, 1, c.f24365a, eVar);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
