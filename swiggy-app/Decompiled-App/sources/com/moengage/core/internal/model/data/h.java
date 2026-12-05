package com.moengage.core.internal.model.data;

import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogSubCategory;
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
public final /* synthetic */ class h implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f24263a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        h hVar = new h();
        f24263a = hVar;
        l1 l1Var = new l1("com.moengage.core.internal.model.data.BatchPayload", hVar, 5);
        l1Var.k("viewsCount", false);
        l1Var.k("viewsInfo", false);
        l1Var.k("meta", false);
        l1Var.k(Labels.Device.IDENTIFIERS, true);
        l1Var.k(LogSubCategory.Context.DEVICE, true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{o0.f88561a, j.f24264f[1], e.f24246a, com.facebook.appevents.j.x(b.f24227a), com.facebook.appevents.j.x(q.f24280a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = j.f24264f;
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        List list = null;
        g gVar = null;
        d dVar = null;
        s sVar = null;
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
                gVar = (g) aVarB.x(serialDescriptor, 2, e.f24246a, gVar);
                i2 |= 4;
            } else if (iO == 3) {
                dVar = (d) aVarB.n(serialDescriptor, 3, b.f24227a, dVar);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                sVar = (s) aVarB.n(serialDescriptor, 4, q.f24280a, sVar);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new j(i2, iK, list, gVar, dVar, sVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        j jVar = (j) obj;
        jVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = j.f24264f;
        int i2 = jVar.f24265a;
        s sVar = jVar.f24268e;
        d dVar = jVar.f24267d;
        bVarB.u(0, i2, serialDescriptor);
        bVarB.C(serialDescriptor, 1, kSerializerArr[1], jVar.b);
        bVarB.C(serialDescriptor, 2, e.f24246a, jVar.f24266c);
        if (bVarB.o(serialDescriptor) || dVar != null) {
            bVarB.i(serialDescriptor, 3, b.f24227a, dVar);
        }
        if (bVarB.o(serialDescriptor) || sVar != null) {
            bVarB.i(serialDescriptor, 4, q.f24280a, sVar);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
