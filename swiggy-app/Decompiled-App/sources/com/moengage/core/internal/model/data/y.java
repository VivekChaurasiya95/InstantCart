package com.moengage.core.internal.model.data;

import in.juspay.hyper.constants.Labels;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f24295a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        y yVar = new y();
        f24295a = yVar;
        l1 l1Var = new l1("com.moengage.core.internal.model.data.ReportPayload", yVar, 4);
        l1Var.k("viewsCount", false);
        l1Var.k("viewsInfo", false);
        l1Var.k("meta", true);
        l1Var.k(Labels.Device.IDENTIFIERS, true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{o0.f88561a, a0.f24223e[1], com.facebook.appevents.j.x(b0.f24228a), com.facebook.appevents.j.x(b.f24227a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = a0.f24223e;
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        List list = null;
        d0 d0Var = null;
        d dVar = null;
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
                d0Var = (d0) aVarB.n(serialDescriptor, 2, b0.f24228a, d0Var);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                dVar = (d) aVarB.n(serialDescriptor, 3, b.f24227a, dVar);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new a0(i2, iK, list, d0Var, dVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        a0 a0Var = (a0) obj;
        a0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = a0.f24223e;
        int i2 = a0Var.f24224a;
        d dVar = a0Var.f24226d;
        d0 d0Var = a0Var.f24225c;
        bVarB.u(0, i2, serialDescriptor);
        bVarB.C(serialDescriptor, 1, kSerializerArr[1], a0Var.b);
        if (bVarB.o(serialDescriptor) || d0Var != null) {
            bVarB.i(serialDescriptor, 2, b0.f24228a, d0Var);
        }
        if (bVarB.o(serialDescriptor) || dVar != null) {
            bVarB.i(serialDescriptor, 3, b.f24227a, dVar);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
