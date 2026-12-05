package com.moengage.campaigns.core.internal.model.ulink;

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

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23862a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f23862a = aVar;
        l1 l1Var = new l1("com.moengage.campaigns.core.internal.model.ulink.UniversalClickTrackPayload", aVar, 3);
        l1Var.k("meta_data", false);
        l1Var.k("tracking_data", false);
        l1Var.k("debug_meta", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{n.f23875a, k.f23873a, com.facebook.appevents.j.x(b0.f88607a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        p pVar = null;
        m mVar = null;
        z zVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                pVar = (p) aVarB.x(serialDescriptor, 0, n.f23875a, pVar);
                i2 |= 1;
            } else if (iO == 1) {
                mVar = (m) aVarB.x(serialDescriptor, 1, k.f23873a, mVar);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                zVar = (z) aVarB.n(serialDescriptor, 2, b0.f88607a, zVar);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, pVar, mVar, zVar);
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
        n nVar = n.f23875a;
        p pVar = cVar.f23863a;
        z zVar = cVar.f23864c;
        bVarB.C(serialDescriptor, 0, nVar, pVar);
        bVarB.C(serialDescriptor, 1, k.f23873a, cVar.b);
        if (bVarB.o(serialDescriptor) || zVar != null) {
            bVarB.i(serialDescriptor, 2, b0.f88607a, zVar);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
