package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h2 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h2 f26175a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        h2 h2Var = new h2();
        f26175a = h2Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("com.swiggy.android.dw.schema.properties.ImageHighlightStyle", h2Var, 4);
        l1Var.k("src", false);
        l1Var.k("h", false);
        l1Var.k("vali", true);
        l1Var.k("voff", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        return new KSerializer[]{j2.f26192e[0].getF87262a(), e0Var, p6.f26239a, e0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = j2.f26192e;
        int i2 = 0;
        x2 x2Var = null;
        r6 r6Var = null;
        float fS = 0.0f;
        float fS2 = 0.0f;
        boolean z = true;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                x2Var = (x2) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), x2Var);
                i2 |= 1;
            } else if (iO == 1) {
                fS = aVarB.s(serialDescriptor, 1);
                i2 |= 2;
            } else if (iO == 2) {
                r6Var = (r6) aVarB.x(serialDescriptor, 2, p6.f26239a, r6Var);
                i2 |= 4;
            } else {
                if (iO != 3) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                fS2 = aVarB.s(serialDescriptor, 3);
                i2 |= 8;
            }
        }
        aVarB.c(serialDescriptor);
        return new j2(i2, x2Var, fS, r6Var, fS2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0035  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        j2 j2Var = (j2) obj;
        j2Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        kotlinx.serialization.h hVar = (kotlinx.serialization.h) j2.f26192e[0].getF87262a();
        x2 x2Var = j2Var.f26193a;
        float f2 = j2Var.f26195d;
        int i2 = j2Var.f26194c;
        bVarB.C(serialDescriptor, 0, hVar, x2Var);
        bVarB.t(serialDescriptor, 1, j2Var.b);
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 2, p6.f26239a, new r6(i2));
        } else {
            r6.Companion.getClass();
            if (i2 != 2) {
                bVarB.C(serialDescriptor, 2, p6.f26239a, new r6(i2));
            }
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) != 0) {
            bVarB.t(serialDescriptor, 3, f2);
        }
        bVarB.c(serialDescriptor);
    }
}
