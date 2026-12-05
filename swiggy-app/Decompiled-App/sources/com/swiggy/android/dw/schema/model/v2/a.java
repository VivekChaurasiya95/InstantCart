package com.swiggy.android.dw.schema.model.v2;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f25991a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f25991a = aVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("bc", aVar, 2);
        l1Var.k("c", false);
        l1Var.k("p", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{c.f26009d[0].getF87262a(), d.f26012a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = c.f26009d;
        boolean z = true;
        int i2 = 0;
        m1 m1Var = null;
        f fVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                m1Var = (m1) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), m1Var);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                fVar = (f) aVarB.x(serialDescriptor, 1, d.f26012a, fVar);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, m1Var, fVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        kotlinx.serialization.h hVar = (kotlinx.serialization.h) c.f26009d[0].getF87262a();
        m1 m1Var = cVar.b;
        f fVar = cVar.f26010c;
        bVarB.C(serialDescriptor, 0, hVar, m1Var);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(fVar, new f())) {
            bVarB.C(serialDescriptor, 1, d.f26012a, fVar);
        }
        bVarB.c(serialDescriptor);
    }
}
