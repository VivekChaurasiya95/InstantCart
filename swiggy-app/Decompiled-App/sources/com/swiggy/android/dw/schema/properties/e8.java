package com.swiggy.android.dw.schema.properties;

import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e8 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e8 f26158a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        e8 e8Var = new e8();
        f26158a = e8Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.android.dw.schema.properties.ViewEffect.HolographicEffect", e8Var, 5);
        l1Var.k("hc", false);
        l1Var.k("gi", false);
        l1Var.k("gw", false);
        l1Var.k("ha", false);
        l1Var.k("hs", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        return new KSerializer[]{g8.f26168g[0].getF87262a(), e0Var, e0Var, e0Var, e0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = g8.f26168g;
        int i2 = 0;
        List list = null;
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
                list = (List) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), list);
                i2 |= 1;
            } else if (iO == 1) {
                fS = aVarB.s(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                fS2 = aVarB.s(serialDescriptor, 2);
                i2 |= 4;
            } else if (iO == 3) {
                fS3 = aVarB.s(serialDescriptor, 3);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                fS4 = aVarB.s(serialDescriptor, 4);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new g8(i2, list, fS, fS2, fS3, fS4);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        g8 g8Var = (g8) obj;
        g8Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        bVarB.C(serialDescriptor, 0, (kotlinx.serialization.h) g8.f26168g[0].getF87262a(), g8Var.b);
        bVarB.t(serialDescriptor, 1, g8Var.f26169c);
        bVarB.t(serialDescriptor, 2, g8Var.f26170d);
        bVarB.t(serialDescriptor, 3, g8Var.f26171e);
        bVarB.t(serialDescriptor, 4, g8Var.f26172f);
        bVarB.c(serialDescriptor);
    }
}
