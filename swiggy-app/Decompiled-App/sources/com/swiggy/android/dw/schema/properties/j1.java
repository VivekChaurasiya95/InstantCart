package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j1 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j1 f26191a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        j1 j1Var = new j1();
        f26191a = j1Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("imd", j1Var, 2);
        l1Var.k("id", false);
        l1Var.k("src", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{kotlinx.serialization.internal.z1.f88597a, l1.f26212d[1].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = l1.f26212d;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        x2 x2Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                x2Var = (x2) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), x2Var);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new l1(i2, strM, x2Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        l1 l1Var = (l1) obj;
        l1Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = l1.f26212d;
        bVarB.z(serialDescriptor, 0, l1Var.b);
        bVarB.C(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), l1Var.f26213c);
        bVarB.c(serialDescriptor);
    }
}
