package com.swiggy.android.dw.schema.model.v2;

import com.swiggy.android.dw.schema.properties.c3;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.s5;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u0 f26118a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        u0 u0Var = new u0();
        f26118a = u0Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("svg", u0Var, 5);
        l1Var.k("id", false);
        l1Var.k("vd", true);
        l1Var.k("svg", true);
        l1Var.k("ph", true);
        l1Var.k("ti", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = w0.f26120g;
        return new KSerializer[]{z1.f88597a, i1.f26047a, com.facebook.appevents.j.x((KSerializer) lazyArr[2].getF87262a()), com.facebook.appevents.j.x((KSerializer) lazyArr[3].getF87262a()), com.facebook.appevents.j.x((KSerializer) lazyArr[4].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = w0.f26120g;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        k1 k1Var = null;
        s5 s5Var = null;
        s4 s4Var = null;
        c3 c3Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                strM = aVarB.m(serialDescriptor, 0);
                i2 |= 1;
            } else if (iO == 1) {
                k1Var = (k1) aVarB.x(serialDescriptor, 1, i1.f26047a, k1Var);
                i2 |= 2;
            } else if (iO == 2) {
                s5Var = (s5) aVarB.n(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), s5Var);
                i2 |= 4;
            } else if (iO == 3) {
                s4Var = (s4) aVarB.n(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), s4Var);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                c3Var = (c3) aVarB.n(serialDescriptor, 4, (kotlinx.serialization.b) lazyArr[4].getF87262a(), c3Var);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new w0(i2, strM, k1Var, s5Var, s4Var, c3Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        w0 w0Var = (w0) obj;
        w0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = w0.f26120g;
        String str = w0Var.b;
        c3 c3Var = w0Var.f26124f;
        s4 s4Var = w0Var.f26123e;
        s5 s5Var = w0Var.f26122d;
        k1 k1Var = w0Var.f26121c;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(k1Var, new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151))) {
            bVarB.C(serialDescriptor, 1, i1.f26047a, k1Var);
        }
        if (bVarB.o(serialDescriptor) || s5Var != null) {
            bVarB.i(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), s5Var);
        }
        if (bVarB.o(serialDescriptor) || s4Var != null) {
            bVarB.i(serialDescriptor, 3, (kotlinx.serialization.h) lazyArr[3].getF87262a(), s4Var);
        }
        if (bVarB.o(serialDescriptor) || c3Var != null) {
            bVarB.i(serialDescriptor, 4, (kotlinx.serialization.h) lazyArr[4].getF87262a(), c3Var);
        }
        bVarB.c(serialDescriptor);
    }
}
