package com.swiggy.android.dw.schema.properties;

import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f26163a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        g0 g0Var = new g0();
        f26163a = g0Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("lingra", g0Var, 3);
        l1Var.k("w", true);
        l1Var.k("cl", false);
        l1Var.k("an", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{kotlinx.serialization.internal.e0.f88518a, i0.f26179d[1].getF87262a(), kotlinx.serialization.internal.o0.f88561a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = i0.f26179d;
        float fS = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                fS = aVarB.s(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                list = (List) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), list);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                iK = aVarB.k(serialDescriptor, 2);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new i0(fS, i2, iK, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        i0 i0Var = (i0) obj;
        i0Var.getClass();
        float f2 = i0Var.f26180a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = i0.f26179d;
        if (bVarB.o(serialDescriptor) || Float.compare(f2, 1.0f) != 0) {
            bVarB.t(serialDescriptor, 0, f2);
        }
        kotlinx.serialization.h hVar = (kotlinx.serialization.h) lazyArr[1].getF87262a();
        List list = i0Var.b;
        int i2 = i0Var.f26181c;
        bVarB.C(serialDescriptor, 1, hVar, list);
        if (bVarB.o(serialDescriptor) || i2 != 0) {
            bVarB.u(2, i2, serialDescriptor);
        }
        bVarB.c(serialDescriptor);
    }
}
