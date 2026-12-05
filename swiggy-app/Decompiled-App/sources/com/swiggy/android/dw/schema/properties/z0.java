package com.swiggy.android.dw.schema.properties;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z0 f26295a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        z0 z0Var = new z0();
        f26295a = z0Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.android.dw.schema.properties.CornerRadius", z0Var, 4);
        l1Var.k("tl", true);
        l1Var.k("tr", true);
        l1Var.k("br", true);
        l1Var.k("bl", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        return new KSerializer[]{e0Var, e0Var, e0Var, e0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        int i2 = 0;
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        float fS4 = 0.0f;
        boolean z = true;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                fS = aVarB.s(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                fS2 = aVarB.s(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                fS3 = aVarB.s(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                fS4 = aVarB.s(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new b1(fS, fS2, fS3, fS4, i2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        b1 b1Var = (b1) obj;
        b1Var.getClass();
        float f2 = b1Var.f26136d;
        float f3 = b1Var.f26135c;
        float f4 = b1Var.b;
        float f5 = b1Var.f26134a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || Float.compare(f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) != 0) {
            bVarB.t(serialDescriptor, 0, f5);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) != 0) {
            bVarB.t(serialDescriptor, 1, f4);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) != 0) {
            bVarB.t(serialDescriptor, 2, f3);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) != 0) {
            bVarB.t(serialDescriptor, 3, f2);
        }
        bVarB.c(serialDescriptor);
    }
}
