package com.swiggy.android.dw.schema.model.v2;

import com.swiggy.android.dw.schema.properties.f5;
import com.swiggy.android.dw.schema.properties.h5;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r0 f26098a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        r0 r0Var = new r0();
        f26098a = r0Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("stack", r0Var, 5);
        l1Var.k("id", false);
        l1Var.k("vd", true);
        l1Var.k("c", true);
        l1Var.k("o", true);
        l1Var.k("ca", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{z1.f88597a, i1.f26047a, t0.f26111h[2].getF87262a(), f5.f26161a, com.swiggy.android.dw.schema.properties.d.f26148a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = t0.f26111h;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        k1 k1Var = null;
        List list = null;
        h5 h5Var = null;
        com.swiggy.android.dw.schema.properties.f fVar = null;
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
                list = (List) aVarB.x(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), list);
                i2 |= 4;
            } else if (iO == 3) {
                h5Var = (h5) aVarB.x(serialDescriptor, 3, f5.f26161a, h5Var);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                fVar = (com.swiggy.android.dw.schema.properties.f) aVarB.x(serialDescriptor, 4, com.swiggy.android.dw.schema.properties.d.f26148a, fVar);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new t0(i2, strM, k1Var, list, h5Var, fVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        t0 t0Var = (t0) obj;
        t0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = t0.f26111h;
        String str = t0Var.f26112c;
        int i2 = t0Var.f26116g;
        int i3 = t0Var.f26115f;
        List list = t0Var.f26114e;
        k1 k1Var = t0Var.f26113d;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(k1Var, new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151))) {
            bVarB.C(serialDescriptor, 1, i1.f26047a, k1Var);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), list);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 3, f5.f26161a, new h5(i3));
        } else {
            h5.Companion.getClass();
            if (i3 != 1) {
                bVarB.C(serialDescriptor, 3, f5.f26161a, new h5(i3));
            }
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 4, com.swiggy.android.dw.schema.properties.d.f26148a, new com.swiggy.android.dw.schema.properties.f(i2));
        } else {
            com.swiggy.android.dw.schema.properties.f.Companion.getClass();
            if (i2 != 1) {
                bVarB.C(serialDescriptor, 4, com.swiggy.android.dw.schema.properties.d.f26148a, new com.swiggy.android.dw.schema.properties.f(i2));
            }
        }
        bVarB.c(serialDescriptor);
    }
}
