package com.moengage.core.internal.model.network.data;

import com.moengage.core.internal.model.data.b0;
import com.moengage.core.internal.model.data.d0;
import in.juspay.hyper.constants.Labels;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f24405a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        l lVar = new l();
        f24405a = lVar;
        l1 l1Var = new l1("com.moengage.core.internal.model.network.data.ReportAddPayload", lVar, 5);
        l1Var.k("viewsCount", false);
        l1Var.k("viewsInfo", false);
        l1Var.k("meta", false);
        l1Var.k(Labels.Device.IDENTIFIERS, true);
        l1Var.k("query_params", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{o0.f88561a, n.f24406f[1], b0.f24228a, com.facebook.appevents.j.x(com.moengage.core.internal.model.data.b.f24227a), kotlinx.serialization.json.b0.f88607a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = n.f24406f;
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        List list = null;
        d0 d0Var = null;
        com.moengage.core.internal.model.data.d dVar = null;
        z zVar = null;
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
            } else if (iO == 2) {
                d0Var = (d0) aVarB.x(serialDescriptor, 2, b0.f24228a, d0Var);
                i2 |= 4;
            } else if (iO == 3) {
                dVar = (com.moengage.core.internal.model.data.d) aVarB.n(serialDescriptor, 3, com.moengage.core.internal.model.data.b.f24227a, dVar);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                zVar = (z) aVarB.x(serialDescriptor, 4, kotlinx.serialization.json.b0.f88607a, zVar);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new n(i2, iK, list, d0Var, dVar, zVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        n nVar = (n) obj;
        nVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = n.f24406f;
        int i2 = nVar.f24407a;
        com.moengage.core.internal.model.data.d dVar = nVar.f24409d;
        bVarB.u(0, i2, serialDescriptor);
        bVarB.C(serialDescriptor, 1, kSerializerArr[1], nVar.b);
        bVarB.C(serialDescriptor, 2, b0.f24228a, nVar.f24408c);
        if (bVarB.o(serialDescriptor) || dVar != null) {
            bVarB.i(serialDescriptor, 3, com.moengage.core.internal.model.data.b.f24227a, dVar);
        }
        bVarB.C(serialDescriptor, 4, kotlinx.serialization.json.b0.f88607a, nVar.f24410e);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
