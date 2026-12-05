package com.swiggy.android.dw.schema.model.v2;

import com.swiggy.android.dw.schema.properties.a4;
import com.swiggy.android.dw.schema.properties.f4;
import com.swiggy.android.dw.schema.properties.i4;
import com.swiggy.android.dw.schema.properties.k2;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.y3;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f26011a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        c0 c0Var = new c0();
        f26011a = c0Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("lottie", c0Var, 9);
        l1Var.k("id", false);
        l1Var.k("vd", true);
        l1Var.k("src", true);
        l1Var.k("st", true);
        l1Var.k("ph", true);
        l1Var.k("rm", true);
        l1Var.k("sp", true);
        l1Var.k("fbi", true);
        l1Var.k("dd", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = e0.f26014k;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, i1.f26047a, z1Var, k2.f26207a, com.facebook.appevents.j.x((KSerializer) lazyArr[4].getF87262a()), lazyArr[5].getF87262a(), kotlinx.serialization.internal.e0.f88518a, com.facebook.appevents.j.x((KSerializer) lazyArr[7].getF87262a()), com.facebook.appevents.j.x(y3.f26292a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = e0.f26014k;
        float fS = 0.0f;
        a4 a4Var = null;
        boolean z = true;
        s4 s4Var = null;
        int i2 = 0;
        String strM = null;
        k1 k1Var = null;
        String strM2 = null;
        m2 m2Var = null;
        s4 s4Var2 = null;
        i4 i4Var = null;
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
                    k1Var = (k1) aVarB.x(serialDescriptor, 1, i1.f26047a, k1Var);
                    i2 |= 2;
                    break;
                case 2:
                    strM2 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    m2Var = (m2) aVarB.x(serialDescriptor, 3, k2.f26207a, m2Var);
                    i2 |= 8;
                    break;
                case 4:
                    s4Var2 = (s4) aVarB.n(serialDescriptor, 4, (kotlinx.serialization.b) lazyArr[4].getF87262a(), s4Var2);
                    i2 |= 16;
                    break;
                case 5:
                    i4Var = (i4) aVarB.x(serialDescriptor, 5, (kotlinx.serialization.b) lazyArr[5].getF87262a(), i4Var);
                    i2 |= 32;
                    break;
                case 6:
                    fS = aVarB.s(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                case 7:
                    s4Var = (s4) aVarB.n(serialDescriptor, 7, (kotlinx.serialization.b) lazyArr[7].getF87262a(), s4Var);
                    i2 |= 128;
                    break;
                case 8:
                    a4Var = (a4) aVarB.n(serialDescriptor, 8, y3.f26292a, a4Var);
                    i2 |= 256;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new e0(i2, strM, k1Var, strM2, m2Var, s4Var2, i4Var, fS, s4Var, a4Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0087  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        e0 e0Var = (e0) obj;
        e0Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = e0.f26014k;
        String str = e0Var.b;
        a4 a4Var = e0Var.f26022j;
        s4 s4Var = e0Var.f26021i;
        float f2 = e0Var.f26020h;
        i4 i4Var = e0Var.f26019g;
        s4 s4Var2 = e0Var.f26018f;
        int i2 = e0Var.f26017e;
        String str2 = e0Var.f26016d;
        k1 k1Var = e0Var.f26015c;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(k1Var, new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151))) {
            bVarB.C(serialDescriptor, 1, i1.f26047a, k1Var);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, "")) {
            bVarB.z(serialDescriptor, 2, str2);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 3, k2.f26207a, new m2(i2));
        } else {
            m2.Companion.getClass();
            if (i2 != 2) {
                bVarB.C(serialDescriptor, 3, k2.f26207a, new m2(i2));
            }
        }
        if (bVarB.o(serialDescriptor) || s4Var2 != null) {
            bVarB.i(serialDescriptor, 4, (kotlinx.serialization.h) lazyArr[4].getF87262a(), s4Var2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(i4Var, f4.INSTANCE)) {
            bVarB.C(serialDescriptor, 5, (kotlinx.serialization.h) lazyArr[5].getF87262a(), i4Var);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f2, 1.0f) != 0) {
            bVarB.t(serialDescriptor, 6, f2);
        }
        if (bVarB.o(serialDescriptor) || s4Var != null) {
            bVarB.i(serialDescriptor, 7, (kotlinx.serialization.h) lazyArr[7].getF87262a(), s4Var);
        }
        if (bVarB.o(serialDescriptor) || a4Var != null) {
            bVarB.i(serialDescriptor, 8, y3.f26292a, a4Var);
        }
        bVarB.c(serialDescriptor);
    }
}
