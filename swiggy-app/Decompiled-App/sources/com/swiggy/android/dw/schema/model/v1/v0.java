package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.c5;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.q1;
import com.swiggy.android.dw.schema.properties.s1;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.s5;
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
public final /* synthetic */ class v0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v0 f25976a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        v0 v0Var = new v0();
        f25976a = v0Var;
        l1 l1Var = new l1("svg", v0Var, 23);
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
        l1Var.k("svg", true);
        l1Var.k("ph", true);
        l1Var.k("ti", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = x0.y;
        z1 z1Var = z1.f88597a;
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        c5 c5Var = c5.f26145a;
        return new KSerializer[]{z1Var, e0Var, e0Var, e0Var, e0Var, e0Var, e0Var, kotlinx.serialization.internal.h.f88527a, c5Var, c5Var, com.swiggy.android.dw.schema.properties.z0.f26295a, q1.f26244a, e0Var, com.facebook.appevents.j.x((KSerializer) lazyArr[13].getF87262a()), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.n0.f26226c), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.w0.f26276a), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.a.f26128a), lazyArr[17].getF87262a(), com.facebook.appevents.j.x((KSerializer) lazyArr[18].getF87262a()), lazyArr[19].getF87262a(), com.facebook.appevents.j.x((KSerializer) lazyArr[20].getF87262a()), com.facebook.appevents.j.x((KSerializer) lazyArr[21].getF87262a()), com.facebook.appevents.j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        e5 e5Var;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = x0.y;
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
        e5 e5Var2 = null;
        com.swiggy.android.dw.schema.properties.m0 m0Var = null;
        String str = null;
        int i3 = 0;
        com.swiggy.android.dw.schema.properties.y0 y0Var = null;
        com.swiggy.android.dw.schema.properties.c cVar = null;
        List list = null;
        Map map = null;
        List list2 = null;
        s5 s5Var = null;
        s4 s4Var = null;
        boolean z = false;
        boolean z2 = true;
        String strM = null;
        e5 e5Var3 = null;
        while (z2) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z2 = false;
                    e5Var2 = e5Var2;
                    b0Var = b0Var;
                    break;
                case 0:
                    e5Var = e5Var2;
                    strM = aVarB.m(serialDescriptor, 0);
                    i3 |= 1;
                    e5Var2 = e5Var;
                    b1Var = b1Var;
                    b0Var = b0Var;
                    break;
                case 1:
                    b0Var = b0Var;
                    b1Var = b1Var;
                    fS2 = aVarB.s(serialDescriptor, 1);
                    i3 |= 2;
                    b1Var = b1Var;
                    b0Var = b0Var;
                    break;
                case 2:
                    b0Var = b0Var;
                    b1Var = b1Var;
                    fS3 = aVarB.s(serialDescriptor, 2);
                    i3 |= 4;
                    b1Var = b1Var;
                    b0Var = b0Var;
                    break;
                case 3:
                    b0Var = b0Var;
                    b1Var = b1Var;
                    fS4 = aVarB.s(serialDescriptor, 3);
                    i3 |= 8;
                    b1Var = b1Var;
                    b0Var = b0Var;
                    break;
                case 4:
                    b0Var = b0Var;
                    b1Var = b1Var;
                    fS5 = aVarB.s(serialDescriptor, 4);
                    i3 |= 16;
                    b1Var = b1Var;
                    b0Var = b0Var;
                    break;
                case 5:
                    b0Var = b0Var;
                    b1Var = b1Var;
                    fS6 = aVarB.s(serialDescriptor, 5);
                    i3 |= 32;
                    b1Var = b1Var;
                    b0Var = b0Var;
                    break;
                case 6:
                    b0Var = b0Var;
                    b1Var = b1Var;
                    fS7 = aVarB.s(serialDescriptor, 6);
                    i3 |= 64;
                    b1Var = b1Var;
                    b0Var = b0Var;
                    break;
                case 7:
                    b0Var = b0Var;
                    b1Var = b1Var;
                    z = aVarB.z(serialDescriptor, 7);
                    i3 |= 128;
                    b1Var = b1Var;
                    b0Var = b0Var;
                    break;
                case 8:
                    e5Var = e5Var2;
                    e5Var3 = (e5) aVarB.x(serialDescriptor, 8, c5.f26145a, e5Var3);
                    i3 |= 256;
                    e5Var2 = e5Var;
                    b1Var = b1Var;
                    b0Var = b0Var;
                    break;
                case 9:
                    b0Var = b0Var;
                    b1Var = b1Var;
                    e5Var2 = (e5) aVarB.x(serialDescriptor, 9, c5.f26145a, e5Var2);
                    i3 |= 512;
                    b1Var = b1Var;
                    b0Var = b0Var;
                    break;
                case 10:
                    b1Var = (com.swiggy.android.dw.schema.properties.b1) aVarB.x(serialDescriptor, 10, com.swiggy.android.dw.schema.properties.z0.f26295a, b1Var);
                    i3 |= 1024;
                    e5Var2 = e5Var2;
                    b0Var = b0Var;
                    break;
                case 11:
                    b1Var = b1Var;
                    e5Var2 = e5Var2;
                    s1Var = (s1) aVarB.x(serialDescriptor, 11, q1.f26244a, s1Var);
                    i3 |= Barcode.FORMAT_PDF417;
                    e5Var2 = e5Var2;
                    b1Var = b1Var;
                    break;
                case 12:
                    b1Var = b1Var;
                    fS = aVarB.s(serialDescriptor, 12);
                    i3 |= 4096;
                    b1Var = b1Var;
                    break;
                case 13:
                    b1Var = b1Var;
                    e5Var2 = e5Var2;
                    b0Var = (com.swiggy.android.dw.schema.properties.b0) aVarB.n(serialDescriptor, 13, (kotlinx.serialization.b) lazyArr[13].getF87262a(), b0Var);
                    i3 |= 8192;
                    e5Var2 = e5Var2;
                    b1Var = b1Var;
                    break;
                case 14:
                    b1Var = b1Var;
                    e5Var2 = e5Var2;
                    m0Var = (com.swiggy.android.dw.schema.properties.m0) aVarB.n(serialDescriptor, 14, com.swiggy.android.dw.schema.properties.n0.f26226c, m0Var);
                    i3 |= 16384;
                    e5Var2 = e5Var2;
                    b1Var = b1Var;
                    break;
                case 15:
                    y0Var = (com.swiggy.android.dw.schema.properties.y0) aVarB.n(serialDescriptor, 15, com.swiggy.android.dw.schema.properties.w0.f26276a, y0Var);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    e5Var2 = e5Var2;
                    b1Var = b1Var;
                    break;
                case 16:
                    cVar = (com.swiggy.android.dw.schema.properties.c) aVarB.n(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    e5Var2 = e5Var2;
                    b1Var = b1Var;
                    break;
                case 17:
                    list = (List) aVarB.x(serialDescriptor, 17, (kotlinx.serialization.b) lazyArr[17].getF87262a(), list);
                    i2 = 131072;
                    i3 |= i2;
                    e5Var2 = e5Var2;
                    b1Var = b1Var;
                    break;
                case 18:
                    map = (Map) aVarB.n(serialDescriptor, 18, (kotlinx.serialization.b) lazyArr[18].getF87262a(), map);
                    i2 = 262144;
                    i3 |= i2;
                    e5Var2 = e5Var2;
                    b1Var = b1Var;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    list2 = (List) aVarB.x(serialDescriptor, 19, (kotlinx.serialization.b) lazyArr[19].getF87262a(), list2);
                    i2 = 524288;
                    i3 |= i2;
                    e5Var2 = e5Var2;
                    b1Var = b1Var;
                    break;
                case 20:
                    s5Var = (s5) aVarB.n(serialDescriptor, 20, (kotlinx.serialization.b) lazyArr[20].getF87262a(), s5Var);
                    i2 = 1048576;
                    i3 |= i2;
                    e5Var2 = e5Var2;
                    b1Var = b1Var;
                    break;
                case 21:
                    s4Var = (s4) aVarB.n(serialDescriptor, 21, (kotlinx.serialization.b) lazyArr[21].getF87262a(), s4Var);
                    i2 = 2097152;
                    i3 |= i2;
                    e5Var2 = e5Var2;
                    b1Var = b1Var;
                    break;
                case 22:
                    str = (String) aVarB.n(serialDescriptor, 22, z1.f88597a, str);
                    i2 = 4194304;
                    i3 |= i2;
                    e5Var2 = e5Var2;
                    b1Var = b1Var;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        com.swiggy.android.dw.schema.properties.b0 b0Var2 = b0Var;
        e5 e5Var4 = e5Var2;
        e5 e5Var5 = e5Var3;
        aVarB.c(serialDescriptor);
        List list3 = list2;
        s5 s5Var2 = s5Var;
        s4 s4Var2 = s4Var;
        float f2 = fS7;
        Map map2 = map;
        return new x0(i3, strM, fS2, fS3, fS4, fS5, fS6, f2, z, e5Var5, e5Var4, b1Var, s1Var, fS, b0Var2, m0Var, y0Var, cVar, list, map2, list3, s5Var2, s4Var2, str);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:101:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:119:0x0215 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x0217  */
    /* JADX WARN: Code duplicated, block: B:124:0x022d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x022f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0245 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x0247  */
    /* JADX WARN: Code duplicated, block: B:13:0x0079  */
    /* JADX WARN: Code duplicated, block: B:19:0x008c  */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00af  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:60:0x010c  */
    /* JADX WARN: Code duplicated, block: B:64:0x011a  */
    /* JADX WARN: Code duplicated, block: B:67:0x011f  */
    /* JADX WARN: Code duplicated, block: B:73:0x013a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0146  */
    /* JADX WARN: Code duplicated, block: B:77:0x0149  */
    /* JADX WARN: Code duplicated, block: B:82:0x0166  */
    /* JADX WARN: Code duplicated, block: B:83:0x0169  */
    /* JADX WARN: Code duplicated, block: B:88:0x0180  */
    /* JADX WARN: Code duplicated, block: B:89:0x0183  */
    /* JADX WARN: Code duplicated, block: B:94:0x019a  */
    /* JADX WARN: Code duplicated, block: B:95:0x019d  */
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
        x0 x0Var = (x0) obj;
        x0Var.getClass();
        String str = x0Var.x;
        s4 s4Var = x0Var.w;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = x0.y;
        String str2 = x0Var.b;
        s5 s5Var = x0Var.v;
        List list3 = x0Var.u;
        Map map2 = x0Var.t;
        List list4 = x0Var.s;
        com.swiggy.android.dw.schema.properties.c cVar2 = x0Var.r;
        com.swiggy.android.dw.schema.properties.y0 y0Var2 = x0Var.q;
        com.swiggy.android.dw.schema.properties.m0 m0Var2 = x0Var.p;
        com.swiggy.android.dw.schema.properties.b0 b0Var2 = x0Var.o;
        float f3 = x0Var.n;
        int i2 = x0Var.f25988m;
        com.swiggy.android.dw.schema.properties.b1 b1Var = x0Var.f25987l;
        e5 e5Var = x0Var.f25986k;
        e5 e5Var2 = x0Var.f25985j;
        boolean z = x0Var.f25984i;
        float f4 = x0Var.f25983h;
        float f5 = x0Var.f25982g;
        float f6 = x0Var.f25981f;
        float f7 = x0Var.f25980e;
        float f8 = x0Var.f25979d;
        float f9 = x0Var.f25978c;
        bVarB.z(serialDescriptor, 0, str2);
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
                                        if (bVarB.o(serialDescriptor) || s5Var != null) {
                                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                        }
                                        if (bVarB.o(serialDescriptor) || s4Var != null) {
                                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                        }
                                        if (bVarB.o(serialDescriptor) || str != null) {
                                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    list2 = list3;
                                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                map = map2;
                                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                                if (bVarB.o(serialDescriptor)) {
                                    list2 = list3;
                                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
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
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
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
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            } else {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            }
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
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            } else {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            }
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
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                } else {
                                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                } else {
                                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                                }
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            } else {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            }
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
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            } else {
                                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            } else {
                                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                            }
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            } else {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            }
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
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        } else {
                            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        } else {
                            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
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
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            } else {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            }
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
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    } else {
                        bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    } else {
                        bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                    }
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            } else {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            }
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
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                } else {
                    bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                } else {
                    bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 22, z1.f88597a, str);
                }
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            } else {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            }
            bVarB.c(serialDescriptor);
        }
        map = map2;
        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
        if (bVarB.o(serialDescriptor)) {
            list2 = list3;
            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            } else {
                bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            } else {
                bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str);
            }
            bVarB.c(serialDescriptor);
        }
        list2 = list3;
        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
        } else {
            bVarB.i(serialDescriptor, 20, (kotlinx.serialization.h) lazyArr[20].getF87262a(), s5Var);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
        } else {
            bVarB.i(serialDescriptor, 21, (kotlinx.serialization.h) lazyArr[21].getF87262a(), s4Var);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
        } else {
            bVarB.i(serialDescriptor, 22, z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }
}
