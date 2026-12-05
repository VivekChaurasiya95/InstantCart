package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.schema.properties.Icon;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.c5;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.q1;
import com.swiggy.android.dw.schema.properties.s1;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f25938a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        p pVar = new p();
        f25938a = pVar;
        l1 l1Var = new l1("icon", pVar, 22);
        l1Var.k("id", false);
        l1Var.k(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, true);
        l1Var.k("y", true);
        l1Var.k("w", true);
        l1Var.k("h", true);
        l1Var.k("mw", true);
        l1Var.k("mh", true);
        l1Var.k("iv", true);
        l1Var.k("p", true);
        l1Var.k("m", true);
        l1Var.k("cr", true);
        l1Var.k("e", true);
        l1Var.k("a", true);
        l1Var.k("b", true);
        l1Var.k("br", true);
        l1Var.k("ct", true);
        l1Var.k("a11y", true);
        l1Var.k("bh", true);
        l1Var.k("ana", true);
        l1Var.k("ef", true);
        l1Var.k("i", true);
        l1Var.k("ti", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = r.x;
        z1 z1Var = z1.f88597a;
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        c5 c5Var = c5.f26145a;
        return new KSerializer[]{z1Var, e0Var, e0Var, e0Var, e0Var, e0Var, e0Var, kotlinx.serialization.internal.h.f88527a, c5Var, c5Var, com.swiggy.android.dw.schema.properties.z0.f26295a, q1.f26244a, e0Var, com.facebook.appevents.j.x((KSerializer) lazyArr[13].getF87262a()), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.n0.f26226c), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.w0.f26276a), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.a.f26128a), lazyArr[17].getF87262a(), com.facebook.appevents.j.x((KSerializer) lazyArr[18].getF87262a()), lazyArr[19].getF87262a(), com.facebook.appevents.j.x((KSerializer) lazyArr[20].getF87262a()), z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = r.x;
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        float fS4 = 0.0f;
        float fS5 = 0.0f;
        float fS6 = 0.0f;
        float fS7 = 0.0f;
        com.swiggy.android.dw.schema.properties.b0 b0Var = null;
        s1 s1Var = null;
        com.swiggy.android.dw.schema.properties.b1 b1Var = null;
        e5 e5Var = null;
        com.swiggy.android.dw.schema.properties.m0 m0Var = null;
        e5 e5Var2 = null;
        int i3 = 0;
        com.swiggy.android.dw.schema.properties.y0 y0Var = null;
        com.swiggy.android.dw.schema.properties.c cVar = null;
        List list = null;
        Map map = null;
        List list2 = null;
        Icon icon = null;
        boolean z = false;
        boolean z2 = true;
        String strM = null;
        String strM2 = null;
        while (z2) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z2 = false;
                    fS = fS;
                    b0Var = b0Var;
                    break;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i3 |= 1;
                    e5Var2 = e5Var2;
                    fS = fS;
                    b0Var = b0Var;
                    break;
                case 1:
                    fS3 = aVarB.s(serialDescriptor, 1);
                    i3 |= 2;
                    e5Var2 = e5Var2;
                    b0Var = b0Var;
                    break;
                case 2:
                    fS4 = aVarB.s(serialDescriptor, 2);
                    i3 |= 4;
                    e5Var2 = e5Var2;
                    b0Var = b0Var;
                    break;
                case 3:
                    fS5 = aVarB.s(serialDescriptor, 3);
                    i3 |= 8;
                    e5Var2 = e5Var2;
                    b0Var = b0Var;
                    break;
                case 4:
                    fS6 = aVarB.s(serialDescriptor, 4);
                    i3 |= 16;
                    e5Var2 = e5Var2;
                    b0Var = b0Var;
                    break;
                case 5:
                    fS7 = aVarB.s(serialDescriptor, 5);
                    i3 |= 32;
                    e5Var2 = e5Var2;
                    b0Var = b0Var;
                    break;
                case 6:
                    fS = aVarB.s(serialDescriptor, 6);
                    i3 |= 64;
                    e5Var2 = e5Var2;
                    b0Var = b0Var;
                    break;
                case 7:
                    z = aVarB.z(serialDescriptor, 7);
                    i3 |= 128;
                    e5Var2 = e5Var2;
                    b0Var = b0Var;
                    break;
                case 8:
                    e5Var2 = (e5) aVarB.x(serialDescriptor, 8, c5.f26145a, e5Var2);
                    i3 |= 256;
                    fS = fS;
                    b0Var = b0Var;
                    break;
                case 9:
                    e5Var2 = e5Var2;
                    fS = fS;
                    e5Var = (e5) aVarB.x(serialDescriptor, 9, c5.f26145a, e5Var);
                    i3 |= 512;
                    fS = fS;
                    e5Var2 = e5Var2;
                    break;
                case 10:
                    e5Var2 = e5Var2;
                    fS = fS;
                    b1Var = (com.swiggy.android.dw.schema.properties.b1) aVarB.x(serialDescriptor, 10, com.swiggy.android.dw.schema.properties.z0.f26295a, b1Var);
                    i3 |= 1024;
                    fS = fS;
                    e5Var2 = e5Var2;
                    break;
                case 11:
                    e5Var2 = e5Var2;
                    fS = fS;
                    s1Var = (s1) aVarB.x(serialDescriptor, 11, q1.f26244a, s1Var);
                    i3 |= Barcode.FORMAT_PDF417;
                    fS = fS;
                    e5Var2 = e5Var2;
                    break;
                case 12:
                    e5Var2 = e5Var2;
                    fS2 = aVarB.s(serialDescriptor, 12);
                    i3 |= 4096;
                    e5Var2 = e5Var2;
                    break;
                case 13:
                    e5Var2 = e5Var2;
                    fS = fS;
                    b0Var = (com.swiggy.android.dw.schema.properties.b0) aVarB.n(serialDescriptor, 13, (kotlinx.serialization.b) lazyArr[13].getF87262a(), b0Var);
                    i3 |= 8192;
                    fS = fS;
                    e5Var2 = e5Var2;
                    break;
                case 14:
                    e5Var2 = e5Var2;
                    fS = fS;
                    m0Var = (com.swiggy.android.dw.schema.properties.m0) aVarB.n(serialDescriptor, 14, com.swiggy.android.dw.schema.properties.n0.f26226c, m0Var);
                    i3 |= 16384;
                    fS = fS;
                    e5Var2 = e5Var2;
                    break;
                case 15:
                    y0Var = (com.swiggy.android.dw.schema.properties.y0) aVarB.n(serialDescriptor, 15, com.swiggy.android.dw.schema.properties.w0.f26276a, y0Var);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    fS = fS;
                    e5Var2 = e5Var2;
                    break;
                case 16:
                    cVar = (com.swiggy.android.dw.schema.properties.c) aVarB.n(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    fS = fS;
                    e5Var2 = e5Var2;
                    break;
                case 17:
                    list = (List) aVarB.x(serialDescriptor, 17, (kotlinx.serialization.b) lazyArr[17].getF87262a(), list);
                    i2 = 131072;
                    i3 |= i2;
                    fS = fS;
                    e5Var2 = e5Var2;
                    break;
                case 18:
                    map = (Map) aVarB.n(serialDescriptor, 18, (kotlinx.serialization.b) lazyArr[18].getF87262a(), map);
                    i2 = 262144;
                    i3 |= i2;
                    fS = fS;
                    e5Var2 = e5Var2;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    list2 = (List) aVarB.x(serialDescriptor, 19, (kotlinx.serialization.b) lazyArr[19].getF87262a(), list2);
                    i2 = 524288;
                    i3 |= i2;
                    fS = fS;
                    e5Var2 = e5Var2;
                    break;
                case 20:
                    icon = (Icon) aVarB.n(serialDescriptor, 20, (kotlinx.serialization.b) lazyArr[20].getF87262a(), icon);
                    i2 = 1048576;
                    i3 |= i2;
                    fS = fS;
                    e5Var2 = e5Var2;
                    break;
                case 21:
                    strM2 = aVarB.m(serialDescriptor, 21);
                    i3 |= 2097152;
                    fS = fS;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        com.swiggy.android.dw.schema.properties.b0 b0Var2 = b0Var;
        float f2 = fS;
        aVarB.c(serialDescriptor);
        Icon icon2 = icon;
        Map map2 = map;
        return new r(i3, strM, fS3, fS4, fS5, fS6, fS7, f2, z, e5Var2, e5Var, b1Var, s1Var, fS2, b0Var2, m0Var, y0Var, cVar, list, map2, list2, icon2, strM2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:101:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:113:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:119:0x0211 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x0213  */
    /* JADX WARN: Code duplicated, block: B:123:0x0228  */
    /* JADX WARN: Code duplicated, block: B:124:0x022b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0075  */
    /* JADX WARN: Code duplicated, block: B:19:0x0088  */
    /* JADX WARN: Code duplicated, block: B:25:0x0099  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:60:0x0108  */
    /* JADX WARN: Code duplicated, block: B:64:0x0116  */
    /* JADX WARN: Code duplicated, block: B:67:0x011b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0136  */
    /* JADX WARN: Code duplicated, block: B:76:0x0142  */
    /* JADX WARN: Code duplicated, block: B:77:0x0145  */
    /* JADX WARN: Code duplicated, block: B:82:0x0162  */
    /* JADX WARN: Code duplicated, block: B:83:0x0165  */
    /* JADX WARN: Code duplicated, block: B:88:0x017c  */
    /* JADX WARN: Code duplicated, block: B:89:0x017f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0196  */
    /* JADX WARN: Code duplicated, block: B:95:0x0199  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        float f2;
        com.swiggy.android.dw.schema.properties.b0 b0Var;
        com.swiggy.android.dw.schema.properties.m0 m0Var;
        com.swiggy.android.dw.schema.properties.y0 y0Var;
        com.swiggy.android.dw.schema.properties.c cVar;
        List list;
        Map map;
        List list2;
        String str;
        r rVar = (r) obj;
        rVar.getClass();
        String str2 = rVar.w;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = r.x;
        String str3 = rVar.b;
        Icon icon = rVar.v;
        List list3 = rVar.u;
        Map map2 = rVar.t;
        List list4 = rVar.s;
        com.swiggy.android.dw.schema.properties.c cVar2 = rVar.r;
        com.swiggy.android.dw.schema.properties.y0 y0Var2 = rVar.q;
        com.swiggy.android.dw.schema.properties.m0 m0Var2 = rVar.p;
        com.swiggy.android.dw.schema.properties.b0 b0Var2 = rVar.o;
        float f3 = rVar.n;
        int i2 = rVar.f25949m;
        com.swiggy.android.dw.schema.properties.b1 b1Var = rVar.f25948l;
        e5 e5Var = rVar.f25947k;
        e5 e5Var2 = rVar.f25946j;
        boolean z = rVar.f25945i;
        float f4 = rVar.f25944h;
        float f5 = rVar.f25943g;
        float f6 = rVar.f25942f;
        float f7 = rVar.f25941e;
        float f8 = rVar.f25940d;
        float f9 = rVar.f25939c;
        bVarB.z(serialDescriptor, 0, str3);
        if (!bVarB.o(serialDescriptor)) {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (Float.compare(f9, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) != 0) {
            }
            if (bVarB.o(serialDescriptor) || Float.compare(f8, f2) != 0) {
                bVarB.t(serialDescriptor, 2, f8);
            }
            if (bVarB.o(serialDescriptor) || Float.compare(f7, -2.0f) != 0) {
                bVarB.t(serialDescriptor, 3, f7);
            }
            if (bVarB.o(serialDescriptor) || Float.compare(f6, -2.0f) != 0) {
                bVarB.t(serialDescriptor, 4, f6);
            }
            if (bVarB.o(serialDescriptor) || Float.compare(f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) != 0) {
                bVarB.t(serialDescriptor, 5, f5);
            }
            if (bVarB.o(serialDescriptor) || Float.compare(f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) != 0) {
                bVarB.t(serialDescriptor, 6, f4);
            }
            if (bVarB.o(serialDescriptor) || !z) {
                bVarB.y(serialDescriptor, 7, z);
            }
            if (bVarB.o(serialDescriptor) || !Intrinsics.e(e5Var2, com.swiggy.android.dw.schema.utils.a.f26300c)) {
                bVarB.C(serialDescriptor, 8, c5.f26145a, e5Var2);
            }
            if (bVarB.o(serialDescriptor) || !Intrinsics.e(e5Var, com.swiggy.android.dw.schema.utils.a.f26301d)) {
                bVarB.C(serialDescriptor, 9, c5.f26145a, e5Var);
            }
            if (bVarB.o(serialDescriptor) || !Intrinsics.e(b1Var, com.swiggy.android.dw.schema.utils.a.f26302e)) {
                bVarB.C(serialDescriptor, 10, com.swiggy.android.dw.schema.properties.z0.f26295a, b1Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.C(serialDescriptor, 11, q1.f26244a, new s1(i2));
            } else {
                b8 b8Var = com.swiggy.android.dw.schema.utils.a.f26299a;
                if (i2 != 0) {
                    bVarB.C(serialDescriptor, 11, q1.f26244a, new s1(i2));
                }
            }
            if (bVarB.o(serialDescriptor) || Float.compare(f3, 1.0f) != 0) {
                bVarB.t(serialDescriptor, 12, f3);
            }
            if (bVarB.o(serialDescriptor)) {
                b8 b8Var2 = com.swiggy.android.dw.schema.utils.a.f26299a;
                b0Var = b0Var2;
                if (!Intrinsics.e(b0Var, null)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    b8 b8Var3 = com.swiggy.android.dw.schema.utils.a.f26299a;
                    m0Var = m0Var2;
                    if (!Intrinsics.e(m0Var, null)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        b8 b8Var4 = com.swiggy.android.dw.schema.utils.a.f26299a;
                        y0Var = y0Var2;
                        if (!Intrinsics.e(y0Var, null)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            b8 b8Var5 = com.swiggy.android.dw.schema.utils.a.f26299a;
                            cVar = cVar2;
                            if (!Intrinsics.e(cVar, null)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list = list4;
                                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    map = map2;
                                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        list2 = list3;
                                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                        }
                                        if (bVarB.o(serialDescriptor) || icon != null) {
                                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                        }
                                        if (bVarB.o(serialDescriptor)) {
                                            str = str2;
                                            if (!Intrinsics.e(str, "#000000")) {
                                            }
                                            bVarB.c(serialDescriptor);
                                        }
                                        str = str2;
                                        bVarB.z(serialDescriptor, 21, str);
                                        bVarB.c(serialDescriptor);
                                    }
                                    list2 = list3;
                                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        str = str2;
                                        if (!Intrinsics.e(str, "#000000")) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    str = str2;
                                    bVarB.z(serialDescriptor, 21, str);
                                    bVarB.c(serialDescriptor);
                                }
                                map = map2;
                                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                                if (bVarB.o(serialDescriptor)) {
                                    list2 = list3;
                                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        str = str2;
                                        if (!Intrinsics.e(str, "#000000")) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    str = str2;
                                    bVarB.z(serialDescriptor, 21, str);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list = list4;
                            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list2 = list3;
                                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        str = str2;
                                        if (!Intrinsics.e(str, "#000000")) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    str = str2;
                                    bVarB.z(serialDescriptor, 21, str);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        cVar = cVar2;
                        bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                        if (bVarB.o(serialDescriptor)) {
                            list = list4;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list2 = list3;
                                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        str = str2;
                                        if (!Intrinsics.e(str, "#000000")) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    str = str2;
                                    bVarB.z(serialDescriptor, 21, str);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list = list4;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    y0Var = y0Var2;
                    bVarB.i(serialDescriptor, 15, com.swiggy.android.dw.schema.properties.w0.f26276a, y0Var);
                    if (bVarB.o(serialDescriptor)) {
                        b8 b8Var6 = com.swiggy.android.dw.schema.utils.a.f26299a;
                        cVar = cVar2;
                        if (!Intrinsics.e(cVar, null)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list = list4;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list2 = list3;
                                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        str = str2;
                                        if (!Intrinsics.e(str, "#000000")) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    str = str2;
                                    bVarB.z(serialDescriptor, 21, str);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list = list4;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    cVar = cVar2;
                    bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                    if (bVarB.o(serialDescriptor)) {
                        list = list4;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list = list4;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                m0Var = m0Var2;
                bVarB.i(serialDescriptor, 14, com.swiggy.android.dw.schema.properties.n0.f26226c, m0Var);
                if (bVarB.o(serialDescriptor)) {
                    b8 b8Var7 = com.swiggy.android.dw.schema.utils.a.f26299a;
                    y0Var = y0Var2;
                    if (!Intrinsics.e(y0Var, null)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        b8 b8Var8 = com.swiggy.android.dw.schema.utils.a.f26299a;
                        cVar = cVar2;
                        if (!Intrinsics.e(cVar, null)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list = list4;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list2 = list3;
                                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        str = str2;
                                        if (!Intrinsics.e(str, "#000000")) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    str = str2;
                                    bVarB.z(serialDescriptor, 21, str);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list = list4;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    cVar = cVar2;
                    bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                    if (bVarB.o(serialDescriptor)) {
                        list = list4;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list = list4;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                y0Var = y0Var2;
                bVarB.i(serialDescriptor, 15, com.swiggy.android.dw.schema.properties.w0.f26276a, y0Var);
                if (bVarB.o(serialDescriptor)) {
                    b8 b8Var9 = com.swiggy.android.dw.schema.utils.a.f26299a;
                    cVar = cVar2;
                    if (!Intrinsics.e(cVar, null)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list4;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list = list4;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                cVar = cVar2;
                bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                if (bVarB.o(serialDescriptor)) {
                    list = list4;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list = list4;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            b0Var = b0Var2;
            bVarB.i(serialDescriptor, 13, (kotlinx.serialization.h) lazyArr[13].getF87262a(), b0Var);
            if (bVarB.o(serialDescriptor)) {
                b8 b8Var10 = com.swiggy.android.dw.schema.utils.a.f26299a;
                m0Var = m0Var2;
                if (!Intrinsics.e(m0Var, null)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    b8 b8Var11 = com.swiggy.android.dw.schema.utils.a.f26299a;
                    y0Var = y0Var2;
                    if (!Intrinsics.e(y0Var, null)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        b8 b8Var12 = com.swiggy.android.dw.schema.utils.a.f26299a;
                        cVar = cVar2;
                        if (!Intrinsics.e(cVar, null)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list = list4;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list2 = list3;
                                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        str = str2;
                                        if (!Intrinsics.e(str, "#000000")) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    str = str2;
                                    bVarB.z(serialDescriptor, 21, str);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list = list4;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    cVar = cVar2;
                    bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                    if (bVarB.o(serialDescriptor)) {
                        list = list4;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list = list4;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                y0Var = y0Var2;
                bVarB.i(serialDescriptor, 15, com.swiggy.android.dw.schema.properties.w0.f26276a, y0Var);
                if (bVarB.o(serialDescriptor)) {
                    b8 b8Var13 = com.swiggy.android.dw.schema.utils.a.f26299a;
                    cVar = cVar2;
                    if (!Intrinsics.e(cVar, null)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list4;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list = list4;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                cVar = cVar2;
                bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                if (bVarB.o(serialDescriptor)) {
                    list = list4;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list = list4;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            m0Var = m0Var2;
            bVarB.i(serialDescriptor, 14, com.swiggy.android.dw.schema.properties.n0.f26226c, m0Var);
            if (bVarB.o(serialDescriptor)) {
                b8 b8Var14 = com.swiggy.android.dw.schema.utils.a.f26299a;
                y0Var = y0Var2;
                if (!Intrinsics.e(y0Var, null)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    b8 b8Var15 = com.swiggy.android.dw.schema.utils.a.f26299a;
                    cVar = cVar2;
                    if (!Intrinsics.e(cVar, null)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list4;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list = list4;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                cVar = cVar2;
                bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                if (bVarB.o(serialDescriptor)) {
                    list = list4;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list = list4;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            y0Var = y0Var2;
            bVarB.i(serialDescriptor, 15, com.swiggy.android.dw.schema.properties.w0.f26276a, y0Var);
            if (bVarB.o(serialDescriptor)) {
                b8 b8Var16 = com.swiggy.android.dw.schema.utils.a.f26299a;
                cVar = cVar2;
                if (!Intrinsics.e(cVar, null)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list4;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list = list4;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            cVar = cVar2;
            bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
            if (bVarB.o(serialDescriptor)) {
                list = list4;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            list = list4;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            }
            if (bVarB.o(serialDescriptor)) {
                str = str2;
                if (!Intrinsics.e(str, "#000000")) {
                }
                bVarB.c(serialDescriptor);
            }
            str = str2;
            bVarB.z(serialDescriptor, 21, str);
            bVarB.c(serialDescriptor);
        }
        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        bVarB.t(serialDescriptor, 1, f9);
        if (bVarB.o(serialDescriptor)) {
            bVarB.t(serialDescriptor, 2, f8);
        } else {
            bVarB.t(serialDescriptor, 2, f8);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.t(serialDescriptor, 3, f7);
        } else {
            bVarB.t(serialDescriptor, 3, f7);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.t(serialDescriptor, 4, f6);
        } else {
            bVarB.t(serialDescriptor, 4, f6);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.t(serialDescriptor, 5, f5);
        } else {
            bVarB.t(serialDescriptor, 5, f5);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.t(serialDescriptor, 6, f4);
        } else {
            bVarB.t(serialDescriptor, 6, f4);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.y(serialDescriptor, 7, z);
        } else {
            bVarB.y(serialDescriptor, 7, z);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 8, c5.f26145a, e5Var2);
        } else {
            bVarB.C(serialDescriptor, 8, c5.f26145a, e5Var2);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 9, c5.f26145a, e5Var);
        } else {
            bVarB.C(serialDescriptor, 9, c5.f26145a, e5Var);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 10, com.swiggy.android.dw.schema.properties.z0.f26295a, b1Var);
        } else {
            bVarB.C(serialDescriptor, 10, com.swiggy.android.dw.schema.properties.z0.f26295a, b1Var);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.C(serialDescriptor, 11, q1.f26244a, new s1(i2));
        } else {
            b8 b8Var17 = com.swiggy.android.dw.schema.utils.a.f26299a;
            if (i2 != 0) {
                bVarB.C(serialDescriptor, 11, q1.f26244a, new s1(i2));
            }
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.t(serialDescriptor, 12, f3);
        } else {
            bVarB.t(serialDescriptor, 12, f3);
        }
        if (bVarB.o(serialDescriptor)) {
            b8 b8Var18 = com.swiggy.android.dw.schema.utils.a.f26299a;
            b0Var = b0Var2;
            if (!Intrinsics.e(b0Var, null)) {
            }
            if (bVarB.o(serialDescriptor)) {
                b8 b8Var19 = com.swiggy.android.dw.schema.utils.a.f26299a;
                m0Var = m0Var2;
                if (!Intrinsics.e(m0Var, null)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    b8 b8Var110 = com.swiggy.android.dw.schema.utils.a.f26299a;
                    y0Var = y0Var2;
                    if (!Intrinsics.e(y0Var, null)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        b8 b8Var111 = com.swiggy.android.dw.schema.utils.a.f26299a;
                        cVar = cVar2;
                        if (!Intrinsics.e(cVar, null)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list = list4;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list2 = list3;
                                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        str = str2;
                                        if (!Intrinsics.e(str, "#000000")) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    str = str2;
                                    bVarB.z(serialDescriptor, 21, str);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list = list4;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    cVar = cVar2;
                    bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                    if (bVarB.o(serialDescriptor)) {
                        list = list4;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list = list4;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                y0Var = y0Var2;
                bVarB.i(serialDescriptor, 15, com.swiggy.android.dw.schema.properties.w0.f26276a, y0Var);
                if (bVarB.o(serialDescriptor)) {
                    b8 b8Var112 = com.swiggy.android.dw.schema.utils.a.f26299a;
                    cVar = cVar2;
                    if (!Intrinsics.e(cVar, null)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list4;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list = list4;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                cVar = cVar2;
                bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                if (bVarB.o(serialDescriptor)) {
                    list = list4;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list = list4;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            m0Var = m0Var2;
            bVarB.i(serialDescriptor, 14, com.swiggy.android.dw.schema.properties.n0.f26226c, m0Var);
            if (bVarB.o(serialDescriptor)) {
                b8 b8Var113 = com.swiggy.android.dw.schema.utils.a.f26299a;
                y0Var = y0Var2;
                if (!Intrinsics.e(y0Var, null)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    b8 b8Var114 = com.swiggy.android.dw.schema.utils.a.f26299a;
                    cVar = cVar2;
                    if (!Intrinsics.e(cVar, null)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list4;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list = list4;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                cVar = cVar2;
                bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                if (bVarB.o(serialDescriptor)) {
                    list = list4;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list = list4;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            y0Var = y0Var2;
            bVarB.i(serialDescriptor, 15, com.swiggy.android.dw.schema.properties.w0.f26276a, y0Var);
            if (bVarB.o(serialDescriptor)) {
                b8 b8Var115 = com.swiggy.android.dw.schema.utils.a.f26299a;
                cVar = cVar2;
                if (!Intrinsics.e(cVar, null)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list4;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list = list4;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            cVar = cVar2;
            bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
            if (bVarB.o(serialDescriptor)) {
                list = list4;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            list = list4;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            }
            if (bVarB.o(serialDescriptor)) {
                str = str2;
                if (!Intrinsics.e(str, "#000000")) {
                }
                bVarB.c(serialDescriptor);
            }
            str = str2;
            bVarB.z(serialDescriptor, 21, str);
            bVarB.c(serialDescriptor);
        }
        b0Var = b0Var2;
        bVarB.i(serialDescriptor, 13, (kotlinx.serialization.h) lazyArr[13].getF87262a(), b0Var);
        if (bVarB.o(serialDescriptor)) {
            b8 b8Var116 = com.swiggy.android.dw.schema.utils.a.f26299a;
            m0Var = m0Var2;
            if (!Intrinsics.e(m0Var, null)) {
            }
            if (bVarB.o(serialDescriptor)) {
                b8 b8Var117 = com.swiggy.android.dw.schema.utils.a.f26299a;
                y0Var = y0Var2;
                if (!Intrinsics.e(y0Var, null)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    b8 b8Var118 = com.swiggy.android.dw.schema.utils.a.f26299a;
                    cVar = cVar2;
                    if (!Intrinsics.e(cVar, null)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list = list4;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    str = str2;
                                    if (!Intrinsics.e(str, "#000000")) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                str = str2;
                                bVarB.z(serialDescriptor, 21, str);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list = list4;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                cVar = cVar2;
                bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                if (bVarB.o(serialDescriptor)) {
                    list = list4;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list = list4;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            y0Var = y0Var2;
            bVarB.i(serialDescriptor, 15, com.swiggy.android.dw.schema.properties.w0.f26276a, y0Var);
            if (bVarB.o(serialDescriptor)) {
                b8 b8Var119 = com.swiggy.android.dw.schema.utils.a.f26299a;
                cVar = cVar2;
                if (!Intrinsics.e(cVar, null)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list4;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list = list4;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            cVar = cVar2;
            bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
            if (bVarB.o(serialDescriptor)) {
                list = list4;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            list = list4;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            }
            if (bVarB.o(serialDescriptor)) {
                str = str2;
                if (!Intrinsics.e(str, "#000000")) {
                }
                bVarB.c(serialDescriptor);
            }
            str = str2;
            bVarB.z(serialDescriptor, 21, str);
            bVarB.c(serialDescriptor);
        }
        m0Var = m0Var2;
        bVarB.i(serialDescriptor, 14, com.swiggy.android.dw.schema.properties.n0.f26226c, m0Var);
        if (bVarB.o(serialDescriptor)) {
            b8 b8Var1110 = com.swiggy.android.dw.schema.utils.a.f26299a;
            y0Var = y0Var2;
            if (!Intrinsics.e(y0Var, null)) {
            }
            if (bVarB.o(serialDescriptor)) {
                b8 b8Var1111 = com.swiggy.android.dw.schema.utils.a.f26299a;
                cVar = cVar2;
                if (!Intrinsics.e(cVar, null)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list4;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                str = str2;
                                if (!Intrinsics.e(str, "#000000")) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            str = str2;
                            bVarB.z(serialDescriptor, 21, str);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list = list4;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            cVar = cVar2;
            bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
            if (bVarB.o(serialDescriptor)) {
                list = list4;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            list = list4;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            }
            if (bVarB.o(serialDescriptor)) {
                str = str2;
                if (!Intrinsics.e(str, "#000000")) {
                }
                bVarB.c(serialDescriptor);
            }
            str = str2;
            bVarB.z(serialDescriptor, 21, str);
            bVarB.c(serialDescriptor);
        }
        y0Var = y0Var2;
        bVarB.i(serialDescriptor, 15, com.swiggy.android.dw.schema.properties.w0.f26276a, y0Var);
        if (bVarB.o(serialDescriptor)) {
            b8 b8Var1112 = com.swiggy.android.dw.schema.utils.a.f26299a;
            cVar = cVar2;
            if (!Intrinsics.e(cVar, null)) {
            }
            if (bVarB.o(serialDescriptor)) {
                list = list4;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            str = str2;
                            if (!Intrinsics.e(str, "#000000")) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        str = str2;
                        bVarB.z(serialDescriptor, 21, str);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            list = list4;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            }
            if (bVarB.o(serialDescriptor)) {
                str = str2;
                if (!Intrinsics.e(str, "#000000")) {
                }
                bVarB.c(serialDescriptor);
            }
            str = str2;
            bVarB.z(serialDescriptor, 21, str);
            bVarB.c(serialDescriptor);
        }
        cVar = cVar2;
        bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
        if (bVarB.o(serialDescriptor)) {
            list = list4;
            if (!Intrinsics.e(list, EmptyList.f87280a)) {
            }
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str = str2;
                        if (!Intrinsics.e(str, "#000000")) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str = str2;
                    bVarB.z(serialDescriptor, 21, str);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            }
            if (bVarB.o(serialDescriptor)) {
                str = str2;
                if (!Intrinsics.e(str, "#000000")) {
                }
                bVarB.c(serialDescriptor);
            }
            str = str2;
            bVarB.z(serialDescriptor, 21, str);
            bVarB.c(serialDescriptor);
        }
        list = list4;
        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
        if (bVarB.o(serialDescriptor)) {
            map = map2;
            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
            }
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "#000000")) {
                    }
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 21, str);
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            }
            if (bVarB.o(serialDescriptor)) {
                str = str2;
                if (!Intrinsics.e(str, "#000000")) {
                }
                bVarB.c(serialDescriptor);
            }
            str = str2;
            bVarB.z(serialDescriptor, 21, str);
            bVarB.c(serialDescriptor);
        }
        map = map2;
        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
        if (bVarB.o(serialDescriptor)) {
            list2 = list3;
            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
            }
            if (bVarB.o(serialDescriptor)) {
                str = str2;
                if (!Intrinsics.e(str, "#000000")) {
                }
                bVarB.c(serialDescriptor);
            }
            str = str2;
            bVarB.z(serialDescriptor, 21, str);
            bVarB.c(serialDescriptor);
        }
        list2 = list3;
        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
        } else {
            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), icon);
        }
        if (bVarB.o(serialDescriptor)) {
            str = str2;
            if (!Intrinsics.e(str, "#000000")) {
            }
            bVarB.c(serialDescriptor);
        }
        str = str2;
        bVarB.z(serialDescriptor, 21, str);
        bVarB.c(serialDescriptor);
    }
}
