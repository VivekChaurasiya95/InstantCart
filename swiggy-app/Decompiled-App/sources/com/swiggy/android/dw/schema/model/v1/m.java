package com.swiggy.android.dw.schema.model.v1;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f25931a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        m mVar = new m();
        f25931a = mVar;
        l1 l1Var = new l1("com.swiggy.android.dw.schema.model.v1.DynamicWidgetDataModel", mVar, 3);
        l1Var.k("id", true);
        l1Var.k("v", true);
        l1Var.k("c", false);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = o.f25934d;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, lazyArr[2].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = o.f25934d;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        f1 f1Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                strM2 = aVarB.m(serialDescriptor, 1);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                f1Var = (f1) aVarB.x(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), f1Var);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new o(i2, strM, strM2, f1Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        String str = oVar.f25935a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = o.f25934d;
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "root")) {
            bVarB.z(serialDescriptor, 0, str);
        }
        bVarB.z(serialDescriptor, 1, oVar.b);
        bVarB.C(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), oVar.f25936c);
        bVarB.c(serialDescriptor);
    }
}
