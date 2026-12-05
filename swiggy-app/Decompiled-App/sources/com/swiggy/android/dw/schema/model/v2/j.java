package com.swiggy.android.dw.schema.model.v2;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f26048a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        j jVar = new j();
        f26048a = jVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.android.dw.schema.model.v2.DynamicWidgetDataModel", jVar, 6);
        l1Var.k("id", true);
        l1Var.k("v", true);
        l1Var.k("sv", true);
        l1Var.k("c", false);
        l1Var.k("sm", true);
        l1Var.k("th", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = l.f26063g;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, kotlinx.serialization.internal.o0.f88561a, lazyArr[3].getF87262a(), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.model.v2.state.a.f26102a), com.facebook.appevents.j.x(q1.f26091a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = l.f26063g;
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        m1 m1Var = null;
        com.swiggy.android.dw.schema.model.v2.state.c cVar = null;
        s1 s1Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    iK = aVarB.k(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    m1Var = (m1) aVarB.x(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), m1Var);
                    i2 |= 8;
                    break;
                case 4:
                    cVar = (com.swiggy.android.dw.schema.model.v2.state.c) aVarB.n(serialDescriptor, 4, com.swiggy.android.dw.schema.model.v2.state.a.f26102a, cVar);
                    i2 |= 16;
                    break;
                case 5:
                    s1Var = (s1) aVarB.n(serialDescriptor, 5, q1.f26091a, s1Var);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new l(i2, strM, strM2, iK, m1Var, cVar, s1Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        String str = lVar.f26064a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = l.f26063g;
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "root")) {
            bVarB.z(serialDescriptor, 0, str);
        }
        String str2 = lVar.b;
        s1 s1Var = lVar.f26068f;
        com.swiggy.android.dw.schema.model.v2.state.c cVar = lVar.f26067e;
        bVarB.z(serialDescriptor, 1, str2);
        bVarB.u(2, lVar.f26065c, serialDescriptor);
        bVarB.C(serialDescriptor, 3, (kotlinx.serialization.h) lazyArr[3].getF87262a(), lVar.f26066d);
        if (bVarB.o(serialDescriptor) || cVar != null) {
            bVarB.i(serialDescriptor, 4, com.swiggy.android.dw.schema.model.v2.state.a.f26102a, cVar);
        }
        if (bVarB.o(serialDescriptor) || s1Var != null) {
            bVarB.i(serialDescriptor, 5, q1.f26091a, s1Var);
        }
        bVarB.c(serialDescriptor);
    }
}
