package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j6 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j6 f26198a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        j6 j6Var = new j6();
        f26198a = j6Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.android.dw.schema.properties.TextHighlightStyle", j6Var, 4);
        l1Var.k("tc", true);
        l1Var.k("ty", true);
        l1Var.k("tst", true);
        l1Var.k("tsu", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = l6.f26215e;
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{kotlinx.serialization.internal.z1.f88597a, lazyArr[1].getF87262a(), hVar, hVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = l6.f26215e;
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        String strM = null;
        Typography typography = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                typography = (Typography) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), typography);
                i2 |= 2;
            } else if (iO == 2) {
                z2 = aVarB.z(serialDescriptor, 2);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                z3 = aVarB.z(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new l6(i2, strM, typography, z2, z3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        l6 l6Var = (l6) obj;
        l6Var.getClass();
        boolean z = l6Var.f26218d;
        boolean z2 = l6Var.f26217c;
        Typography typography = l6Var.b;
        String str = l6Var.f26216a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = l6.f26215e;
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "#000000")) {
            bVarB.z(serialDescriptor, 0, str);
        }
        if (bVarB.o(serialDescriptor) || typography != Typography.BODY1_REGULAR) {
            bVarB.C(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), typography);
        }
        if (bVarB.o(serialDescriptor) || z2) {
            bVarB.y(serialDescriptor, 2, z2);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 3, z);
        }
        bVarB.c(serialDescriptor);
    }
}
