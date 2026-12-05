package com.swiggy.android.dw.schema.properties;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v7 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v7 f26275a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        v7 v7Var = new v7();
        f26275a = v7Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("a", v7Var, 1);
        l1Var.k("v", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{kotlinx.serialization.internal.e0.f88518a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        float fS = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z = true;
        int i2 = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else {
                if (iO != 0) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                fS = aVarB.s(serialDescriptor, 0);
                i2 = 1;
            }
        }
        aVarB.c(serialDescriptor);
        return new x7(fS, i2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        x7 x7Var = (x7) obj;
        x7Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.t(serialDescriptor, 0, x7Var.b);
        bVarB.c(serialDescriptor);
    }
}
