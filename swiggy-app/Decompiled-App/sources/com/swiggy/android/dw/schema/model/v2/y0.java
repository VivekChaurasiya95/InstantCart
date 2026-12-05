package com.swiggy.android.dw.schema.model.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.android.dw.schema.properties.Typography;
import com.swiggy.android.dw.schema.properties.c6;
import com.swiggy.android.dw.schema.properties.w5;
import com.swiggy.android.dw.schema.properties.x5;
import java.util.List;
import java.util.Map;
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
public final /* synthetic */ class y0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y0 f26125a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        y0 y0Var = new y0();
        f26125a = y0Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, y0Var, 15);
        l1Var.k("id", false);
        l1Var.k("vd", true);
        l1Var.k("t", true);
        l1Var.k("tc", true);
        l1Var.k("ts", true);
        l1Var.k("tml", true);
        l1Var.k("tmnl", true);
        l1Var.k("ca", true);
        l1Var.k("tst", true);
        l1Var.k("tsu", true);
        l1Var.k("te", true);
        l1Var.k("tiac", true);
        l1Var.k("ty", true);
        l1Var.k("hglt", true);
        l1Var.k("tcor", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = a1.q;
        kotlinx.serialization.internal.o0 o0Var = kotlinx.serialization.internal.o0.f88561a;
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{z1.f88597a, i1.f26047a, com.facebook.appevents.j.x((KSerializer) lazyArr[2].getF87262a()), lazyArr[3].getF87262a(), kotlinx.serialization.internal.e0.f88518a, com.facebook.appevents.j.x(o0Var), com.facebook.appevents.j.x(o0Var), com.swiggy.android.dw.schema.properties.d.f26148a, hVar, hVar, hVar, hVar, lazyArr[12].getF87262a(), lazyArr[13].getF87262a(), lazyArr[14].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr2 = a1.q;
        float fS = 0.0f;
        Map map = null;
        List list = null;
        Typography typography = null;
        boolean z = true;
        com.swiggy.android.dw.schema.properties.f fVar = null;
        int i2 = 0;
        String strM = null;
        k1 k1Var = null;
        c6 c6Var = null;
        x5 x5Var = null;
        Integer num = null;
        Integer num2 = null;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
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
                    c6Var = (c6) aVarB.n(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), c6Var);
                    i2 |= 4;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 3:
                    lazyArr = lazyArr2;
                    x5Var = (x5) aVarB.x(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), x5Var);
                    i2 |= 8;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 4:
                    fS = aVarB.s(serialDescriptor, 4);
                    i2 |= 16;
                    lazyArr2 = lazyArr2;
                    break;
                case 5:
                    lazyArr = lazyArr2;
                    num = (Integer) aVarB.n(serialDescriptor, 5, kotlinx.serialization.internal.o0.f88561a, num);
                    i2 |= 32;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 6:
                    lazyArr = lazyArr2;
                    num2 = (Integer) aVarB.n(serialDescriptor, 6, kotlinx.serialization.internal.o0.f88561a, num2);
                    i2 |= 64;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 7:
                    lazyArr = lazyArr2;
                    fVar = (com.swiggy.android.dw.schema.properties.f) aVarB.x(serialDescriptor, 7, com.swiggy.android.dw.schema.properties.d.f26148a, fVar);
                    i2 |= 128;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 8:
                    z2 = aVarB.z(serialDescriptor, 8);
                    i2 |= 256;
                    lazyArr2 = lazyArr2;
                    break;
                case 9:
                    z3 = aVarB.z(serialDescriptor, 9);
                    i2 |= 512;
                    lazyArr2 = lazyArr2;
                    break;
                case 10:
                    z4 = aVarB.z(serialDescriptor, 10);
                    i2 |= 1024;
                    lazyArr2 = lazyArr2;
                    break;
                case 11:
                    z5 = aVarB.z(serialDescriptor, 11);
                    i2 |= Barcode.FORMAT_PDF417;
                    lazyArr2 = lazyArr2;
                    break;
                case 12:
                    lazyArr = lazyArr2;
                    typography = (Typography) aVarB.x(serialDescriptor, 12, (kotlinx.serialization.b) lazyArr[12].getF87262a(), typography);
                    i2 |= 4096;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 13:
                    lazyArr = lazyArr2;
                    list = (List) aVarB.x(serialDescriptor, 13, (kotlinx.serialization.b) lazyArr[13].getF87262a(), list);
                    i2 |= 8192;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 14:
                    lazyArr = lazyArr2;
                    map = (Map) aVarB.x(serialDescriptor, 14, (kotlinx.serialization.b) lazyArr[14].getF87262a(), map);
                    i2 |= 16384;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new a1(i2, strM, k1Var, c6Var, x5Var, fS, num, num2, fVar, z2, z3, z4, z5, typography, list, map);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:76:0x0171  */
    /* JADX WARN: Code duplicated, block: B:77:0x0174  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        List list;
        Map map;
        a1 a1Var = (a1) obj;
        a1Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = a1.q;
        String str = a1Var.b;
        Map map2 = a1Var.p;
        List list2 = a1Var.o;
        Typography typography = a1Var.n;
        boolean z = a1Var.f26002m;
        boolean z2 = a1Var.f26001l;
        boolean z3 = a1Var.f26000k;
        boolean z4 = a1Var.f25999j;
        int i2 = a1Var.f25998i;
        Integer num = a1Var.f25997h;
        Integer num2 = a1Var.f25996g;
        float f2 = a1Var.f25995f;
        x5 x5Var = a1Var.f25994e;
        c6 c6Var = a1Var.f25993d;
        k1 k1Var = a1Var.f25992c;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(k1Var, new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151))) {
            bVarB.C(serialDescriptor, 1, i1.f26047a, k1Var);
        }
        if (bVarB.o(serialDescriptor) || c6Var != null) {
            bVarB.i(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), c6Var);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(x5Var, new w5("#000000"))) {
            bVarB.C(serialDescriptor, 3, (kotlinx.serialization.h) lazyArr[3].getF87262a(), x5Var);
        }
        if (bVarB.o(serialDescriptor) || Float.compare(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) != 0) {
            bVarB.t(serialDescriptor, 4, f2);
        }
        if (bVarB.o(serialDescriptor) || num2 != null) {
            bVarB.i(serialDescriptor, 5, kotlinx.serialization.internal.o0.f88561a, num2);
        }
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 6, kotlinx.serialization.internal.o0.f88561a, num);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 7, com.swiggy.android.dw.schema.properties.d.f26148a, new com.swiggy.android.dw.schema.properties.f(i2));
        } else {
            com.swiggy.android.dw.schema.properties.f.Companion.getClass();
            if (i2 != 1) {
                bVarB.C(serialDescriptor, 7, com.swiggy.android.dw.schema.properties.d.f26148a, new com.swiggy.android.dw.schema.properties.f(i2));
            }
        }
        if (bVarB.o(serialDescriptor) || z4) {
            bVarB.y(serialDescriptor, 8, z4);
        }
        if (bVarB.o(serialDescriptor) || z3) {
            bVarB.y(serialDescriptor, 9, z3);
        }
        if (bVarB.o(serialDescriptor) || z2) {
            bVarB.y(serialDescriptor, 10, z2);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 11, z);
        }
        if (bVarB.o(serialDescriptor) || typography != Typography.BODY1_REGULAR) {
            bVarB.C(serialDescriptor, 12, (kotlinx.serialization.h) lazyArr[12].getF87262a(), typography);
        }
        if (!bVarB.o(serialDescriptor)) {
            list = list2;
            if (!Intrinsics.e(list, EmptyList.f87280a)) {
            }
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, kotlin.collections.p0.c())) {
                }
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.C(serialDescriptor, 14, (kotlinx.serialization.h) lazyArr[14].getF87262a(), map);
            bVarB.c(serialDescriptor);
        }
        list = list2;
        bVarB.C(serialDescriptor, 13, (kotlinx.serialization.h) lazyArr[13].getF87262a(), list);
        if (bVarB.o(serialDescriptor)) {
            map = map2;
            if (!Intrinsics.e(map, kotlin.collections.p0.c())) {
            }
            bVarB.c(serialDescriptor);
        }
        map = map2;
        bVarB.C(serialDescriptor, 14, (kotlinx.serialization.h) lazyArr[14].getF87262a(), map);
        bVarB.c(serialDescriptor);
    }
}
