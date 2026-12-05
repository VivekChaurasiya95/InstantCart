package com.swiggy.android.dw.schema.model.v1;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f25930a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        l0 l0Var = new l0();
        f25930a = l0Var;
        l1 l1Var = new l1("com.swiggy.android.dw.schema.model.v1.StackChild", l0Var, 2);
        l1Var.k("c", false);
        l1Var.k("p", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{n0.f25932d[0].getF87262a(), o0.f25937a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = n0.f25932d;
        boolean z = true;
        int i2 = 0;
        f1 f1Var = null;
        q0 q0Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                f1Var = (f1) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), f1Var);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                q0Var = (q0) aVarB.x(serialDescriptor, 1, o0.f25937a, q0Var);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new n0(i2, f1Var, q0Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        n0 n0Var = (n0) obj;
        n0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        kotlinx.serialization.h hVar = (kotlinx.serialization.h) n0.f25932d[0].getF87262a();
        f1 f1Var = n0Var.b;
        q0 q0Var = n0Var.f25933c;
        bVarB.C(serialDescriptor, 0, hVar, f1Var);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(q0Var, new q0())) {
            bVarB.C(serialDescriptor, 1, o0.f25937a, q0Var);
        }
        bVarB.c(serialDescriptor);
    }
}
