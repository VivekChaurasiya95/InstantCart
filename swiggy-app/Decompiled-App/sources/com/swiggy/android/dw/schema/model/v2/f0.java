package com.swiggy.android.dw.schema.model.v2;

import com.swiggy.android.dw.schema.properties.x7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f26024a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        f0 f0Var = new f0();
        f26024a = f0Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("rating", f0Var, 5);
        l1Var.k("id", false);
        l1Var.k("vd", true);
        l1Var.k("ti", true);
        l1Var.k("ratv", true);
        l1Var.k("ratt", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, i1.f26047a, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), kotlinx.serialization.internal.o0.f88561a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        int iK = 0;
        String strM = null;
        k1 k1Var = null;
        String str = null;
        String str2 = null;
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
                str = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str);
                i2 |= 4;
            } else if (iO == 3) {
                str2 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str2);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                iK = aVarB.k(serialDescriptor, 4);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new h0(i2, strM, k1Var, str, str2, iK);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        h0 h0Var = (h0) obj;
        h0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        String str = h0Var.b;
        int i2 = h0Var.f26040f;
        String str2 = h0Var.f26039e;
        String str3 = h0Var.f26038d;
        k1 k1Var = h0Var.f26037c;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(k1Var, new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new x7(16.0f), new x7(16.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097139))) {
            bVarB.C(serialDescriptor, 1, i1.f26047a, k1Var);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || i2 != 1) {
            bVarB.u(4, i2, serialDescriptor);
        }
        bVarB.c(serialDescriptor);
    }
}
