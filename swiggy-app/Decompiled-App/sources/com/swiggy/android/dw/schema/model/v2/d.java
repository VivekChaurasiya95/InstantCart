package com.swiggy.android.dw.schema.model.v2;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f26012a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f26012a = dVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("box-props", dVar, 1);
        l1Var.k("la", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{com.swiggy.android.dw.schema.properties.d.f26148a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        com.swiggy.android.dw.schema.properties.f fVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else {
                if (iO != 0) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                fVar = (com.swiggy.android.dw.schema.properties.f) aVarB.x(serialDescriptor, 0, com.swiggy.android.dw.schema.properties.d.f26148a, fVar);
                i2 = 1;
            }
        }
        aVarB.c(serialDescriptor);
        return new f(i2, fVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        int i2 = fVar.b;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 0, com.swiggy.android.dw.schema.properties.d.f26148a, new com.swiggy.android.dw.schema.properties.f(i2));
        } else {
            com.swiggy.android.dw.schema.properties.f.Companion.getClass();
            if (i2 != 1) {
                bVarB.C(serialDescriptor, 0, com.swiggy.android.dw.schema.properties.d.f26148a, new com.swiggy.android.dw.schema.properties.f(i2));
            }
        }
        bVarB.c(serialDescriptor);
    }
}
