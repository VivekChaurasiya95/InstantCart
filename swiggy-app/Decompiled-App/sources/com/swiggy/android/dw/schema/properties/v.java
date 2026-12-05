package com.swiggy.android.dw.schema.properties;

import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f26272a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        v vVar = new v();
        f26272a = vVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("lingrav2", vVar, 2);
        l1Var.k("cl", true);
        l1Var.k("an", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{x.f26284d[0].getF87262a(), kotlinx.serialization.internal.o0.f88561a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = x.f26284d;
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                list = (List) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), list);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                iK = aVarB.k(serialDescriptor, 1);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new x(i2, iK, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        x xVar = (x) obj;
        xVar.getClass();
        int i2 = xVar.f26285c;
        List list = xVar.b;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = x.f26284d;
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 0, (kotlinx.serialization.h) lazyArr[0].getF87262a(), list);
        }
        if (bVarB.o(serialDescriptor) || i2 != 90) {
            bVarB.u(1, i2, serialDescriptor);
        }
        bVarB.c(serialDescriptor);
    }
}
