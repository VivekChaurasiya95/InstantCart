package com.swiggy.android.dw.schema.model.v2;

import com.swiggy.android.dw.schema.properties.g3;
import com.swiggy.android.dw.schema.properties.h3;
import com.swiggy.android.dw.schema.properties.i3;
import com.swiggy.android.dw.schema.properties.k3;
import com.swiggy.android.dw.schema.properties.w3;
import com.swiggy.android.dw.schema.properties.x3;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f26126a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        z zVar = new z();
        f26126a = zVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("line", zVar, 5);
        l1Var.k("id", false);
        l1Var.k("vd", true);
        l1Var.k("lt", true);
        l1Var.k("lo", true);
        l1Var.k("lc", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = b0.f26003g;
        return new KSerializer[]{z1.f88597a, i1.f26047a, lazyArr[2].getF87262a(), i3.f26182a, lazyArr[4].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = b0.f26003g;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        k1 k1Var = null;
        x3 x3Var = null;
        k3 k3Var = null;
        h3 h3Var = null;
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
                x3Var = (x3) aVarB.x(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), x3Var);
                i2 |= 4;
            } else if (iO == 3) {
                k3Var = (k3) aVarB.x(serialDescriptor, 3, i3.f26182a, k3Var);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                h3Var = (h3) aVarB.x(serialDescriptor, 4, (kotlinx.serialization.b) lazyArr[4].getF87262a(), h3Var);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new b0(i2, strM, k1Var, x3Var, k3Var, h3Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0083  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        b0 b0Var = (b0) obj;
        b0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = b0.f26003g;
        String str = b0Var.b;
        h3 h3Var = b0Var.f26007f;
        int i2 = b0Var.f26006e;
        x3 x3Var = b0Var.f26005d;
        k1 k1Var = b0Var.f26004c;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(k1Var, new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151))) {
            bVarB.C(serialDescriptor, 1, i1.f26047a, k1Var);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(x3Var, w3.INSTANCE)) {
            bVarB.C(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), x3Var);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 3, i3.f26182a, new k3(i2));
        } else {
            k3.Companion.getClass();
            if (i2 != 0) {
                bVarB.C(serialDescriptor, 3, i3.f26182a, new k3(i2));
            }
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(h3Var, new g3("#000000"))) {
            bVarB.C(serialDescriptor, 4, (kotlinx.serialization.h) lazyArr[4].getF87262a(), h3Var);
        }
        bVarB.c(serialDescriptor);
    }
}
