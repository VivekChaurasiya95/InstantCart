package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n4 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n4 f26229a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        n4 n4Var = new n4();
        f26229a = n4Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("n", n4Var, 1);
        l1Var.k("src", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{p4.f26237c[0].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = p4.f26237c;
        boolean z = true;
        int i2 = 0;
        x2 x2Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else {
                if (iO != 0) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                x2Var = (x2) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), x2Var);
                i2 = 1;
            }
        }
        aVarB.c(serialDescriptor);
        return new p4(i2, x2Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        p4 p4Var = (p4) obj;
        p4Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.C(serialDescriptor, 0, (kotlinx.serialization.h) p4.f26237c[0].getF87262a(), p4Var.b);
        bVarB.c(serialDescriptor);
    }
}
