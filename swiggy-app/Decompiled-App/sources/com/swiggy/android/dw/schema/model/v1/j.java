package com.swiggy.android.dw.schema.model.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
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
public final /* synthetic */ class j implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f25907a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        j jVar = new j();
        f25907a = jVar;
        l1 l1Var = new l1(FirebaseAnalytics.Param.COUPON, jVar, 21);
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
        l1Var.k("c", true);
        l1Var.k("ana", true);
        l1Var.k("ef", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = l.x;
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        c5 c5Var = c5.f26145a;
        return new KSerializer[]{z1.f88597a, e0Var, e0Var, e0Var, e0Var, e0Var, e0Var, kotlinx.serialization.internal.h.f88527a, c5Var, c5Var, com.swiggy.android.dw.schema.properties.z0.f26295a, q1.f26244a, e0Var, com.facebook.appevents.j.x((KSerializer) lazyArr[13].getF87262a()), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.n0.f26226c), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.w0.f26276a), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.a.f26128a), lazyArr[17].getF87262a(), lazyArr[18].getF87262a(), com.facebook.appevents.j.x((KSerializer) lazyArr[19].getF87262a()), lazyArr[20].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = l.x;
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
        List list2 = null;
        Map map = null;
        List list3 = null;
        boolean z = false;
        boolean z2 = true;
        String strM = null;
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
                    list2 = (List) aVarB.x(serialDescriptor, 18, (kotlinx.serialization.b) lazyArr[18].getF87262a(), list2);
                    i2 = 262144;
                    i3 |= i2;
                    fS = fS;
                    e5Var2 = e5Var2;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    map = (Map) aVarB.n(serialDescriptor, 19, (kotlinx.serialization.b) lazyArr[19].getF87262a(), map);
                    i2 = 524288;
                    i3 |= i2;
                    fS = fS;
                    e5Var2 = e5Var2;
                    break;
                case 20:
                    list3 = (List) aVarB.x(serialDescriptor, 20, (kotlinx.serialization.b) lazyArr[20].getF87262a(), list3);
                    i2 = 1048576;
                    i3 |= i2;
                    fS = fS;
                    e5Var2 = e5Var2;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        com.swiggy.android.dw.schema.properties.b0 b0Var2 = b0Var;
        float f2 = fS;
        aVarB.c(serialDescriptor);
        List list4 = list3;
        List list5 = list2;
        return new l(i3, strM, fS3, fS4, fS5, fS6, fS7, f2, z, e5Var2, e5Var, b1Var, s1Var, fS2, b0Var2, m0Var, y0Var, cVar, list, list5, map, list4);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:101:0x01af  */
    /* JADX WARN: Code duplicated, block: B:106:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:107:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:118:0x020c  */
    /* JADX WARN: Code duplicated, block: B:119:0x020f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0071  */
    /* JADX WARN: Code duplicated, block: B:19:0x0084  */
    /* JADX WARN: Code duplicated, block: B:25:0x0095  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:60:0x0104  */
    /* JADX WARN: Code duplicated, block: B:64:0x0112  */
    /* JADX WARN: Code duplicated, block: B:67:0x0117  */
    /* JADX WARN: Code duplicated, block: B:73:0x0132  */
    /* JADX WARN: Code duplicated, block: B:76:0x013e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0141  */
    /* JADX WARN: Code duplicated, block: B:82:0x015e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0161  */
    /* JADX WARN: Code duplicated, block: B:88:0x0178  */
    /* JADX WARN: Code duplicated, block: B:89:0x017b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0192  */
    /* JADX WARN: Code duplicated, block: B:95:0x0195  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        float f2;
        com.swiggy.android.dw.schema.properties.b0 b0Var;
        com.swiggy.android.dw.schema.properties.m0 m0Var;
        com.swiggy.android.dw.schema.properties.y0 y0Var;
        com.swiggy.android.dw.schema.properties.c cVar;
        List list;
        List list2;
        Map map;
        List list3;
        l lVar = (l) obj;
        lVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = l.x;
        String str = lVar.f25919c;
        List list4 = lVar.w;
        Map map2 = lVar.v;
        List list5 = lVar.u;
        List list6 = lVar.t;
        com.swiggy.android.dw.schema.properties.c cVar2 = lVar.s;
        com.swiggy.android.dw.schema.properties.y0 y0Var2 = lVar.r;
        com.swiggy.android.dw.schema.properties.m0 m0Var2 = lVar.q;
        com.swiggy.android.dw.schema.properties.b0 b0Var2 = lVar.p;
        float f3 = lVar.o;
        int i2 = lVar.n;
        com.swiggy.android.dw.schema.properties.b1 b1Var = lVar.f25929m;
        e5 e5Var = lVar.f25928l;
        e5 e5Var2 = lVar.f25927k;
        boolean z = lVar.f25926j;
        float f4 = lVar.f25925i;
        float f5 = lVar.f25924h;
        float f6 = lVar.f25923g;
        float f7 = lVar.f25922f;
        float f8 = lVar.f25921e;
        float f9 = lVar.f25920d;
        bVarB.z(serialDescriptor, 0, str);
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
                                list = list6;
                                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list2 = list5;
                                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        map = map2;
                                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                        }
                                        if (bVarB.o(serialDescriptor)) {
                                            list3 = list4;
                                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                            }
                                            bVarB.c(serialDescriptor);
                                        }
                                        list3 = list4;
                                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                        bVarB.c(serialDescriptor);
                                    }
                                    map = map2;
                                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                                    if (bVarB.o(serialDescriptor)) {
                                        list3 = list4;
                                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    list3 = list4;
                                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list5;
                                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    map = map2;
                                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        list3 = list4;
                                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    list3 = list4;
                                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                    bVarB.c(serialDescriptor);
                                }
                                map = map2;
                                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            list = list6;
                            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list5;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    map = map2;
                                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        list3 = list4;
                                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    list3 = list4;
                                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                    bVarB.c(serialDescriptor);
                                }
                                map = map2;
                                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list5;
                            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        cVar = cVar2;
                        bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                        if (bVarB.o(serialDescriptor)) {
                            list = list6;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list5;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    map = map2;
                                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        list3 = list4;
                                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    list3 = list4;
                                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                    bVarB.c(serialDescriptor);
                                }
                                map = map2;
                                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list5;
                            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list = list6;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                            list = list6;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list5;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    map = map2;
                                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        list3 = list4;
                                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    list3 = list4;
                                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                    bVarB.c(serialDescriptor);
                                }
                                map = map2;
                                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list5;
                            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list = list6;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    cVar = cVar2;
                    bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                    if (bVarB.o(serialDescriptor)) {
                        list = list6;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list = list6;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                            list = list6;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list5;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    map = map2;
                                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        list3 = list4;
                                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    list3 = list4;
                                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                    bVarB.c(serialDescriptor);
                                }
                                map = map2;
                                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list5;
                            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list = list6;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    cVar = cVar2;
                    bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                    if (bVarB.o(serialDescriptor)) {
                        list = list6;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list = list6;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                        list = list6;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list = list6;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                cVar = cVar2;
                bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                if (bVarB.o(serialDescriptor)) {
                    list = list6;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list = list6;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                            list = list6;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list5;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    map = map2;
                                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        list3 = list4;
                                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    list3 = list4;
                                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                    bVarB.c(serialDescriptor);
                                }
                                map = map2;
                                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list5;
                            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list = list6;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    cVar = cVar2;
                    bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                    if (bVarB.o(serialDescriptor)) {
                        list = list6;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list = list6;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                        list = list6;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list = list6;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                cVar = cVar2;
                bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                if (bVarB.o(serialDescriptor)) {
                    list = list6;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list = list6;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                        list = list6;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list = list6;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                cVar = cVar2;
                bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                if (bVarB.o(serialDescriptor)) {
                    list = list6;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list = list6;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                    list = list6;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list = list6;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            cVar = cVar2;
            bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
            if (bVarB.o(serialDescriptor)) {
                list = list6;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            list = list6;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                list2 = list5;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            list2 = list5;
            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list3 = list4;
                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                }
                bVarB.c(serialDescriptor);
            }
            list3 = list4;
            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                            list = list6;
                            if (!Intrinsics.e(list, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list5;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    map = map2;
                                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        list3 = list4;
                                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    list3 = list4;
                                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                    bVarB.c(serialDescriptor);
                                }
                                map = map2;
                                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list5;
                            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list = list6;
                        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    cVar = cVar2;
                    bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                    if (bVarB.o(serialDescriptor)) {
                        list = list6;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list = list6;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                        list = list6;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list = list6;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                cVar = cVar2;
                bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                if (bVarB.o(serialDescriptor)) {
                    list = list6;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list = list6;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                        list = list6;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list = list6;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                cVar = cVar2;
                bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                if (bVarB.o(serialDescriptor)) {
                    list = list6;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list = list6;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                    list = list6;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list = list6;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            cVar = cVar2;
            bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
            if (bVarB.o(serialDescriptor)) {
                list = list6;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            list = list6;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                list2 = list5;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            list2 = list5;
            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list3 = list4;
                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                }
                bVarB.c(serialDescriptor);
            }
            list3 = list4;
            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                        list = list6;
                        if (!Intrinsics.e(list, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list5;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                map = map2;
                                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    list3 = list4;
                                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list3 = list4;
                                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list5;
                        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list = list6;
                    bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                cVar = cVar2;
                bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                if (bVarB.o(serialDescriptor)) {
                    list = list6;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list = list6;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                    list = list6;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list = list6;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            cVar = cVar2;
            bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
            if (bVarB.o(serialDescriptor)) {
                list = list6;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            list = list6;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                list2 = list5;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            list2 = list5;
            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list3 = list4;
                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                }
                bVarB.c(serialDescriptor);
            }
            list3 = list4;
            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                    list = list6;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list5;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            map = map2;
                            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                list3 = list4;
                                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list3 = list4;
                            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list5;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list = list6;
                bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            cVar = cVar2;
            bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
            if (bVarB.o(serialDescriptor)) {
                list = list6;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            list = list6;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                list2 = list5;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            list2 = list5;
            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list3 = list4;
                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                }
                bVarB.c(serialDescriptor);
            }
            list3 = list4;
            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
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
                list = list6;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list2 = list5;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map = map2;
                        if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            list3 = list4;
                            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list3 = list4;
                        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                list2 = list5;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            list = list6;
            bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
            if (bVarB.o(serialDescriptor)) {
                list2 = list5;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            list2 = list5;
            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list3 = list4;
                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                }
                bVarB.c(serialDescriptor);
            }
            list3 = list4;
            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
            bVarB.c(serialDescriptor);
        }
        cVar = cVar2;
        bVarB.i(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
        if (bVarB.o(serialDescriptor)) {
            list = list6;
            if (!Intrinsics.e(list, EmptyList.f87280a)) {
            }
            if (bVarB.o(serialDescriptor)) {
                list2 = list5;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    map = map2;
                    if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        list3 = list4;
                        if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list3 = list4;
                    bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            list2 = list5;
            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list3 = list4;
                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                }
                bVarB.c(serialDescriptor);
            }
            list3 = list4;
            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
            bVarB.c(serialDescriptor);
        }
        list = list6;
        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), list);
        if (bVarB.o(serialDescriptor)) {
            list2 = list5;
            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
            }
            if (bVarB.o(serialDescriptor)) {
                map = map2;
                if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list3 = list4;
                    if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list3 = list4;
                bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list3 = list4;
                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                }
                bVarB.c(serialDescriptor);
            }
            list3 = list4;
            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
            bVarB.c(serialDescriptor);
        }
        list2 = list5;
        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), list2);
        if (bVarB.o(serialDescriptor)) {
            map = map2;
            if (!Intrinsics.e(map, com.swiggy.android.dw.schema.utils.a.f26303f)) {
            }
            if (bVarB.o(serialDescriptor)) {
                list3 = list4;
                if (!Intrinsics.e(list3, EmptyList.f87280a)) {
                }
                bVarB.c(serialDescriptor);
            }
            list3 = list4;
            bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
            bVarB.c(serialDescriptor);
        }
        map = map2;
        bVarB.i(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), map);
        if (bVarB.o(serialDescriptor)) {
            list3 = list4;
            if (!Intrinsics.e(list3, EmptyList.f87280a)) {
            }
            bVarB.c(serialDescriptor);
        }
        list3 = list4;
        bVarB.C(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), list3);
        bVarB.c(serialDescriptor);
    }
}
