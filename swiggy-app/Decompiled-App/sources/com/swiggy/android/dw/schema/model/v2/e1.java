package com.swiggy.android.dw.schema.model.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.properties.b5;
import com.swiggy.android.dw.schema.properties.b7;
import com.swiggy.android.dw.schema.properties.j7;
import com.swiggy.android.dw.schema.properties.k2;
import com.swiggy.android.dw.schema.properties.k7;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.m7;
import com.swiggy.android.dw.schema.properties.x2;
import com.swiggy.android.dw.schema.properties.x6;
import com.swiggy.android.dw.schema.properties.y6;
import com.swiggy.android.dw.schema.properties.z6;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e1 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1 f26023a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        e1 e1Var = new e1();
        f26023a = e1Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1(CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO, e1Var, 14);
        l1Var.k("id", false);
        l1Var.k("vd", true);
        l1Var.k("src", true);
        l1Var.k("th", true);
        l1Var.k("thst", true);
        l1Var.k("rm", true);
        l1Var.k("st", true);
        l1Var.k("ppuc", true);
        l1Var.k("muuc", true);
        l1Var.k("sbuc", true);
        l1Var.k("imol", true);
        l1Var.k("tdd", true);
        l1Var.k("sob", true);
        l1Var.k("pb", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = g1.p;
        k7 k7Var = k7.f26209a;
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{z1.f88597a, i1.f26047a, com.facebook.appevents.j.x((KSerializer) lazyArr[2].getF87262a()), com.facebook.appevents.j.x((KSerializer) lazyArr[3].getF87262a()), k2.f26207a, lazyArr[5].getF87262a(), z6.f26298a, k7Var, k7Var, k7Var, hVar, kotlinx.serialization.internal.e0.f88518a, hVar, com.facebook.appevents.j.x((KSerializer) lazyArr[13].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr2 = g1.p;
        float fS = 0.0f;
        b5 b5Var = null;
        m7 m7Var = null;
        m7 m7Var2 = null;
        boolean z = true;
        m7 m7Var3 = null;
        int i2 = 0;
        String strM = null;
        k1 k1Var = null;
        j7 j7Var = null;
        x2 x2Var = null;
        m2 m2Var = null;
        y6 y6Var = null;
        b7 b7Var = null;
        boolean z2 = false;
        boolean z3 = false;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    lazyArr2 = lazyArr2;
                    break;
                case 0:
                    lazyArr = lazyArr2;
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 1:
                    lazyArr = lazyArr2;
                    k1Var = (k1) aVarB.x(serialDescriptor, 1, i1.f26047a, k1Var);
                    i2 |= 2;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 2:
                    lazyArr = lazyArr2;
                    j7Var = (j7) aVarB.n(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), j7Var);
                    i2 |= 4;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 3:
                    lazyArr = lazyArr2;
                    x2Var = (x2) aVarB.n(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), x2Var);
                    i2 |= 8;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 4:
                    lazyArr = lazyArr2;
                    m2Var = (m2) aVarB.x(serialDescriptor, 4, k2.f26207a, m2Var);
                    i2 |= 16;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 5:
                    lazyArr = lazyArr2;
                    y6Var = (y6) aVarB.x(serialDescriptor, 5, (kotlinx.serialization.b) lazyArr[5].getF87262a(), y6Var);
                    i2 |= 32;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 6:
                    lazyArr = lazyArr2;
                    b7Var = (b7) aVarB.x(serialDescriptor, 6, z6.f26298a, b7Var);
                    i2 |= 64;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 7:
                    lazyArr = lazyArr2;
                    m7Var3 = (m7) aVarB.x(serialDescriptor, 7, k7.f26209a, m7Var3);
                    i2 |= 128;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 8:
                    lazyArr = lazyArr2;
                    m7Var2 = (m7) aVarB.x(serialDescriptor, 8, k7.f26209a, m7Var2);
                    i2 |= 256;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 9:
                    lazyArr = lazyArr2;
                    m7Var = (m7) aVarB.x(serialDescriptor, 9, k7.f26209a, m7Var);
                    i2 |= 512;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 10:
                    z2 = aVarB.z(serialDescriptor, 10);
                    i2 |= 1024;
                    lazyArr2 = lazyArr2;
                    break;
                case 11:
                    fS = aVarB.s(serialDescriptor, 11);
                    i2 |= Barcode.FORMAT_PDF417;
                    lazyArr2 = lazyArr2;
                    break;
                case 12:
                    z3 = aVarB.z(serialDescriptor, 12);
                    i2 |= 4096;
                    lazyArr2 = lazyArr2;
                    break;
                case 13:
                    lazyArr = lazyArr2;
                    b5Var = (b5) aVarB.n(serialDescriptor, 13, (kotlinx.serialization.b) lazyArr[13].getF87262a(), b5Var);
                    i2 |= 8192;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new g1(i2, strM, k1Var, j7Var, x2Var, m2Var, y6Var, b7Var, m7Var3, m7Var2, m7Var, z2, fS, z3, b5Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e6  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        g1 g1Var = (g1) obj;
        g1Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = g1.p;
        String str = g1Var.b;
        b5 b5Var = g1Var.o;
        boolean z = g1Var.n;
        float f2 = g1Var.f26036m;
        boolean z2 = g1Var.f26035l;
        m7 m7Var = g1Var.f26034k;
        m7 m7Var2 = g1Var.f26033j;
        m7 m7Var3 = g1Var.f26032i;
        int i2 = g1Var.f26031h;
        y6 y6Var = g1Var.f26030g;
        int i3 = g1Var.f26029f;
        x2 x2Var = g1Var.f26028e;
        j7 j7Var = g1Var.f26027d;
        k1 k1Var = g1Var.f26026c;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(k1Var, new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151))) {
            bVarB.C(serialDescriptor, 1, i1.f26047a, k1Var);
        }
        if (bVarB.o(serialDescriptor) || j7Var != null) {
            bVarB.i(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), j7Var);
        }
        if (bVarB.o(serialDescriptor) || x2Var != null) {
            bVarB.i(serialDescriptor, 3, (kotlinx.serialization.h) lazyArr[3].getF87262a(), x2Var);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 4, k2.f26207a, new m2(i3));
        } else {
            m2.Companion.getClass();
            if (i3 != 2) {
                bVarB.C(serialDescriptor, 4, k2.f26207a, new m2(i3));
            }
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(y6Var, x6.INSTANCE)) {
            bVarB.C(serialDescriptor, 5, (kotlinx.serialization.h) lazyArr[5].getF87262a(), y6Var);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 6, z6.f26298a, new b7(i2));
        } else {
            b7.Companion.getClass();
            if (i2 != 1) {
                bVarB.C(serialDescriptor, 6, z6.f26298a, new b7(i2));
            }
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(m7Var3, new m7())) {
            bVarB.C(serialDescriptor, 7, k7.f26209a, m7Var3);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(m7Var2, new m7())) {
            bVarB.C(serialDescriptor, 8, k7.f26209a, m7Var2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(m7Var, new m7())) {
            bVarB.C(serialDescriptor, 9, k7.f26209a, m7Var);
        }
        if (bVarB.o(serialDescriptor) || !z2) {
            bVarB.y(serialDescriptor, 10, z2);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) != 0) {
            bVarB.t(serialDescriptor, 11, f2);
        }
        if (bVarB.o(serialDescriptor) || !z) {
            bVarB.y(serialDescriptor, 12, z);
        }
        if (bVarB.o(serialDescriptor) || b5Var != null) {
            bVarB.i(serialDescriptor, 13, (kotlinx.serialization.h) lazyArr[13].getF87262a(), b5Var);
        }
        bVarB.c(serialDescriptor);
    }
}
