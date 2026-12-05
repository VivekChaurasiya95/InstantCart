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
public final /* synthetic */ class i0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f25906a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        i0 i0Var = new i0();
        f25906a = i0Var;
        l1 l1Var = new l1("rating", i0Var, 23);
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
        l1Var.k("ti", true);
        l1Var.k("ratv", true);
        l1Var.k("ratt", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = k0.y;
        z1 z1Var = z1.f88597a;
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        c5 c5Var = c5.f26145a;
        return new KSerializer[]{z1Var, e0Var, e0Var, e0Var, e0Var, e0Var, e0Var, kotlinx.serialization.internal.h.f88527a, c5Var, c5Var, com.swiggy.android.dw.schema.properties.z0.f26295a, q1.f26244a, e0Var, com.facebook.appevents.j.x((KSerializer) lazyArr[13].getF87262a()), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.n0.f26226c), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.w0.f26276a), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.a.f26128a), lazyArr[17].getF87262a(), com.facebook.appevents.j.x((KSerializer) lazyArr[18].getF87262a()), lazyArr[19].getF87262a(), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), kotlinx.serialization.internal.o0.f88561a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        e5 e5Var;
        int i2;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = k0.y;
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
        e5 e5Var3 = null;
        int i3 = 0;
        com.swiggy.android.dw.schema.properties.y0 y0Var = null;
        com.swiggy.android.dw.schema.properties.c cVar = null;
        List list = null;
        Map map = null;
        List list2 = null;
        String str = null;
        String str2 = null;
        boolean z = false;
        boolean z2 = true;
        String strM = null;
        int iK = 0;
        while (z2) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    b0Var = b0Var;
                    z2 = false;
                    e5Var3 = e5Var3;
                    b0Var = b0Var;
                    break;
                case 0:
                    e5Var = e5Var2;
                    strM = aVarB.m(serialDescriptor, 0);
                    i3 |= 1;
                    e5Var3 = e5Var3;
                    e5Var2 = e5Var;
                    b0Var = b0Var;
                    break;
                case 1:
                    e5Var = e5Var2;
                    fS2 = aVarB.s(serialDescriptor, 1);
                    i3 |= 2;
                    e5Var2 = e5Var;
                    b0Var = b0Var;
                    break;
                case 2:
                    e5Var = e5Var2;
                    fS3 = aVarB.s(serialDescriptor, 2);
                    i3 |= 4;
                    e5Var2 = e5Var;
                    b0Var = b0Var;
                    break;
                case 3:
                    e5Var = e5Var2;
                    fS4 = aVarB.s(serialDescriptor, 3);
                    i3 |= 8;
                    e5Var2 = e5Var;
                    b0Var = b0Var;
                    break;
                case 4:
                    e5Var = e5Var2;
                    fS5 = aVarB.s(serialDescriptor, 4);
                    i3 |= 16;
                    e5Var2 = e5Var;
                    b0Var = b0Var;
                    break;
                case 5:
                    e5Var = e5Var2;
                    fS6 = aVarB.s(serialDescriptor, 5);
                    i3 |= 32;
                    e5Var2 = e5Var;
                    b0Var = b0Var;
                    break;
                case 6:
                    e5Var = e5Var2;
                    fS7 = aVarB.s(serialDescriptor, 6);
                    i3 |= 64;
                    e5Var2 = e5Var;
                    b0Var = b0Var;
                    break;
                case 7:
                    e5Var = e5Var2;
                    z = aVarB.z(serialDescriptor, 7);
                    i3 |= 128;
                    e5Var2 = e5Var;
                    b0Var = b0Var;
                    break;
                case 8:
                    e5Var = e5Var2;
                    e5Var3 = (e5) aVarB.x(serialDescriptor, 8, c5.f26145a, e5Var3);
                    i3 |= 256;
                    e5Var2 = e5Var;
                    b0Var = b0Var;
                    break;
                case 9:
                    b0Var = b0Var;
                    e5Var2 = (e5) aVarB.x(serialDescriptor, 9, c5.f26145a, e5Var2);
                    i3 |= 512;
                    e5Var3 = e5Var3;
                    b0Var = b0Var;
                    break;
                case 10:
                    e5Var2 = e5Var2;
                    e5Var3 = e5Var3;
                    b1Var = (com.swiggy.android.dw.schema.properties.b1) aVarB.x(serialDescriptor, 10, com.swiggy.android.dw.schema.properties.z0.f26295a, b1Var);
                    i3 |= 1024;
                    e5Var3 = e5Var3;
                    e5Var2 = e5Var2;
                    break;
                case 11:
                    e5Var2 = e5Var2;
                    e5Var3 = e5Var3;
                    s1Var = (s1) aVarB.x(serialDescriptor, 11, q1.f26244a, s1Var);
                    i3 |= Barcode.FORMAT_PDF417;
                    e5Var3 = e5Var3;
                    e5Var2 = e5Var2;
                    break;
                case 12:
                    e5Var2 = e5Var2;
                    fS = aVarB.s(serialDescriptor, 12);
                    i3 |= 4096;
                    e5Var2 = e5Var2;
                    break;
                case 13:
                    e5Var2 = e5Var2;
                    e5Var3 = e5Var3;
                    b0Var = (com.swiggy.android.dw.schema.properties.b0) aVarB.n(serialDescriptor, 13, (kotlinx.serialization.b) lazyArr[13].getF87262a(), b0Var);
                    i3 |= 8192;
                    e5Var3 = e5Var3;
                    e5Var2 = e5Var2;
                    break;
                case 14:
                    e5Var2 = e5Var2;
                    e5Var3 = e5Var3;
                    m0Var = (com.swiggy.android.dw.schema.properties.m0) aVarB.n(serialDescriptor, 14, com.swiggy.android.dw.schema.properties.n0.f26226c, m0Var);
                    i3 |= 16384;
                    e5Var3 = e5Var3;
                    e5Var2 = e5Var2;
                    break;
                case 15:
                    y0Var = (com.swiggy.android.dw.schema.properties.y0) aVarB.n(serialDescriptor, 15, com.swiggy.android.dw.schema.properties.w0.f26276a, y0Var);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    e5Var3 = e5Var3;
                    e5Var2 = e5Var2;
                    break;
                case 16:
                    cVar = (com.swiggy.android.dw.schema.properties.c) aVarB.n(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    e5Var3 = e5Var3;
                    e5Var2 = e5Var2;
                    break;
                case 17:
                    list = (List) aVarB.x(serialDescriptor, 17, (kotlinx.serialization.b) lazyArr[17].getF87262a(), list);
                    i2 = 131072;
                    i3 |= i2;
                    e5Var3 = e5Var3;
                    e5Var2 = e5Var2;
                    break;
                case 18:
                    map = (Map) aVarB.n(serialDescriptor, 18, (kotlinx.serialization.b) lazyArr[18].getF87262a(), map);
                    i2 = 262144;
                    i3 |= i2;
                    e5Var3 = e5Var3;
                    e5Var2 = e5Var2;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    list2 = (List) aVarB.x(serialDescriptor, 19, (kotlinx.serialization.b) lazyArr[19].getF87262a(), list2);
                    i2 = 524288;
                    i3 |= i2;
                    e5Var3 = e5Var3;
                    e5Var2 = e5Var2;
                    break;
                case 20:
                    str = (String) aVarB.n(serialDescriptor, 20, z1.f88597a, str);
                    i2 = 1048576;
                    i3 |= i2;
                    e5Var3 = e5Var3;
                    e5Var2 = e5Var2;
                    break;
                case 21:
                    str2 = (String) aVarB.n(serialDescriptor, 21, z1.f88597a, str2);
                    i2 = 2097152;
                    i3 |= i2;
                    e5Var3 = e5Var3;
                    e5Var2 = e5Var2;
                    break;
                case 22:
                    iK = aVarB.k(serialDescriptor, 22);
                    i3 |= 4194304;
                    e5Var3 = e5Var3;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        com.swiggy.android.dw.schema.properties.b0 b0Var2 = b0Var;
        e5 e5Var4 = e5Var3;
        aVarB.c(serialDescriptor);
        List list3 = list2;
        String str3 = str;
        String str4 = str2;
        float f2 = fS7;
        Map map2 = map;
        return new k0(i3, strM, fS2, fS3, fS4, fS5, fS6, f2, z, e5Var4, e5Var2, b1Var, s1Var, fS, b0Var2, m0Var, y0Var, cVar, list, map2, list3, str3, str4, iK);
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
    /* JADX WARN: Code duplicated, block: B:124:0x0227 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x0229  */
    /* JADX WARN: Code duplicated, block: B:128:0x0238  */
    /* JADX WARN: Code duplicated, block: B:129:0x023b  */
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
        int i2;
        k0 k0Var = (k0) obj;
        k0Var.getClass();
        int i3 = k0Var.x;
        String str = k0Var.w;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = k0.y;
        String str2 = k0Var.b;
        String str3 = k0Var.v;
        List list3 = k0Var.u;
        Map map2 = k0Var.t;
        List list4 = k0Var.s;
        com.swiggy.android.dw.schema.properties.c cVar2 = k0Var.r;
        com.swiggy.android.dw.schema.properties.y0 y0Var2 = k0Var.q;
        com.swiggy.android.dw.schema.properties.m0 m0Var2 = k0Var.p;
        com.swiggy.android.dw.schema.properties.b0 b0Var2 = k0Var.o;
        float f3 = k0Var.n;
        int i4 = k0Var.f25918m;
        com.swiggy.android.dw.schema.properties.b1 b1Var = k0Var.f25917l;
        e5 e5Var = k0Var.f25916k;
        e5 e5Var2 = k0Var.f25915j;
        boolean z = k0Var.f25914i;
        float f4 = k0Var.f25913h;
        float f5 = k0Var.f25912g;
        float f6 = k0Var.f25911f;
        float f7 = k0Var.f25910e;
        float f8 = k0Var.f25909d;
        float f9 = k0Var.f25908c;
        bVarB.z(serialDescriptor, 0, str2);
        if (!bVarB.o(serialDescriptor)) {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (Float.compare(f9, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) != 0) {
            }
            if (bVarB.o(serialDescriptor) || Float.compare(f8, f2) != 0) {
                bVarB.t(serialDescriptor, 2, f8);
            }
            if (bVarB.o(serialDescriptor) || Float.compare(f7, 16.0f) != 0) {
                bVarB.t(serialDescriptor, 3, f7);
            }
            if (bVarB.o(serialDescriptor) || Float.compare(f6, 16.0f) != 0) {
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
                bVarB.C(serialDescriptor, 11, q1.f26244a, new s1(i4));
            } else {
                b8 b8Var = com.swiggy.android.dw.schema.utils.a.f26299a;
                if (i4 != 0) {
                    bVarB.C(serialDescriptor, 11, q1.f26244a, new s1(i4));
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
                                        if (bVarB.o(serialDescriptor) || str3 != null) {
                                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                        }
                                        if (bVarB.o(serialDescriptor) || str != null) {
                                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                        }
                                        if (bVarB.o(serialDescriptor)) {
                                            i2 = i3;
                                            if (i2 != 1) {
                                            }
                                            bVarB.c(serialDescriptor);
                                        }
                                        i2 = i3;
                                        bVarB.u(22, i2, serialDescriptor);
                                        bVarB.c(serialDescriptor);
                                    }
                                    list2 = list3;
                                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        i2 = i3;
                                        if (i2 != 1) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    i2 = i3;
                                    bVarB.u(22, i2, serialDescriptor);
                                    bVarB.c(serialDescriptor);
                                }
                                map = map2;
                                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                                if (bVarB.o(serialDescriptor)) {
                                    list2 = list3;
                                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        i2 = i3;
                                        if (i2 != 1) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    i2 = i3;
                                    bVarB.u(22, i2, serialDescriptor);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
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
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        i2 = i3;
                                        if (i2 != 1) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    i2 = i3;
                                    bVarB.u(22, i2, serialDescriptor);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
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
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        i2 = i3;
                                        if (i2 != 1) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    i2 = i3;
                                    bVarB.u(22, i2, serialDescriptor);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        i2 = i3;
                                        if (i2 != 1) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    i2 = i3;
                                    bVarB.u(22, i2, serialDescriptor);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        i2 = i3;
                                        if (i2 != 1) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    i2 = i3;
                                    bVarB.u(22, i2, serialDescriptor);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        i2 = i3;
                                        if (i2 != 1) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    i2 = i3;
                                    bVarB.u(22, i2, serialDescriptor);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            } else {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            }
            if (bVarB.o(serialDescriptor)) {
                i2 = i3;
                if (i2 != 1) {
                }
                bVarB.c(serialDescriptor);
            }
            i2 = i3;
            bVarB.u(22, i2, serialDescriptor);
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
            bVarB.C(serialDescriptor, 11, q1.f26244a, new s1(i4));
        } else {
            b8 b8Var17 = com.swiggy.android.dw.schema.utils.a.f26299a;
            if (i4 != 0) {
                bVarB.C(serialDescriptor, 11, q1.f26244a, new s1(i4));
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
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    } else {
                                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    } else {
                                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                    }
                                    if (bVarB.o(serialDescriptor)) {
                                        i2 = i3;
                                        if (i2 != 1) {
                                        }
                                        bVarB.c(serialDescriptor);
                                    }
                                    i2 = i3;
                                    bVarB.u(22, i2, serialDescriptor);
                                    bVarB.c(serialDescriptor);
                                }
                                list2 = list3;
                                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            map = map2;
                            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                            if (bVarB.o(serialDescriptor)) {
                                list2 = list3;
                                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            } else {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            }
            if (bVarB.o(serialDescriptor)) {
                i2 = i3;
                if (i2 != 1) {
                }
                bVarB.c(serialDescriptor);
            }
            i2 = i3;
            bVarB.u(22, i2, serialDescriptor);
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
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                } else {
                                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                } else {
                                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                                }
                                if (bVarB.o(serialDescriptor)) {
                                    i2 = i3;
                                    if (i2 != 1) {
                                    }
                                    bVarB.c(serialDescriptor);
                                }
                                i2 = i3;
                                bVarB.u(22, i2, serialDescriptor);
                                bVarB.c(serialDescriptor);
                            }
                            list2 = list3;
                            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        map = map2;
                        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                        if (bVarB.o(serialDescriptor)) {
                            list2 = list3;
                            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            } else {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            }
            if (bVarB.o(serialDescriptor)) {
                i2 = i3;
                if (i2 != 1) {
                }
                bVarB.c(serialDescriptor);
            }
            i2 = i3;
            bVarB.u(22, i2, serialDescriptor);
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
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            } else {
                                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            } else {
                                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                            }
                            if (bVarB.o(serialDescriptor)) {
                                i2 = i3;
                                if (i2 != 1) {
                                }
                                bVarB.c(serialDescriptor);
                            }
                            i2 = i3;
                            bVarB.u(22, i2, serialDescriptor);
                            bVarB.c(serialDescriptor);
                        }
                        list2 = list3;
                        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    map = map2;
                    bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                    if (bVarB.o(serialDescriptor)) {
                        list2 = list3;
                        if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            } else {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            }
            if (bVarB.o(serialDescriptor)) {
                i2 = i3;
                if (i2 != 1) {
                }
                bVarB.c(serialDescriptor);
            }
            i2 = i3;
            bVarB.u(22, i2, serialDescriptor);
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
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        } else {
                            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        } else {
                            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                        }
                        if (bVarB.o(serialDescriptor)) {
                            i2 = i3;
                            if (i2 != 1) {
                            }
                            bVarB.c(serialDescriptor);
                        }
                        i2 = i3;
                        bVarB.u(22, i2, serialDescriptor);
                        bVarB.c(serialDescriptor);
                    }
                    list2 = list3;
                    bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                map = map2;
                bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
                if (bVarB.o(serialDescriptor)) {
                    list2 = list3;
                    if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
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
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            } else {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            }
            if (bVarB.o(serialDescriptor)) {
                i2 = i3;
                if (i2 != 1) {
                }
                bVarB.c(serialDescriptor);
            }
            i2 = i3;
            bVarB.u(22, i2, serialDescriptor);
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
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    } else {
                        bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    } else {
                        bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                    }
                    if (bVarB.o(serialDescriptor)) {
                        i2 = i3;
                        if (i2 != 1) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    i2 = i3;
                    bVarB.u(22, i2, serialDescriptor);
                    bVarB.c(serialDescriptor);
                }
                list2 = list3;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
                bVarB.c(serialDescriptor);
            }
            map = map2;
            bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                list2 = list3;
                if (!Intrinsics.e(list2, EmptyList.f87280a)) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            } else {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            }
            if (bVarB.o(serialDescriptor)) {
                i2 = i3;
                if (i2 != 1) {
                }
                bVarB.c(serialDescriptor);
            }
            i2 = i3;
            bVarB.u(22, i2, serialDescriptor);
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
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                } else {
                    bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                } else {
                    bVarB.i(serialDescriptor, 21, z1.f88597a, str);
                }
                if (bVarB.o(serialDescriptor)) {
                    i2 = i3;
                    if (i2 != 1) {
                    }
                    bVarB.c(serialDescriptor);
                }
                i2 = i3;
                bVarB.u(22, i2, serialDescriptor);
                bVarB.c(serialDescriptor);
            }
            list2 = list3;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            } else {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            }
            if (bVarB.o(serialDescriptor)) {
                i2 = i3;
                if (i2 != 1) {
                }
                bVarB.c(serialDescriptor);
            }
            i2 = i3;
            bVarB.u(22, i2, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
        map = map2;
        bVarB.i(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
        if (bVarB.o(serialDescriptor)) {
            list2 = list3;
            if (!Intrinsics.e(list2, EmptyList.f87280a)) {
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            } else {
                bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            } else {
                bVarB.i(serialDescriptor, 21, z1.f88597a, str);
            }
            if (bVarB.o(serialDescriptor)) {
                i2 = i3;
                if (i2 != 1) {
                }
                bVarB.c(serialDescriptor);
            }
            i2 = i3;
            bVarB.u(22, i2, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
        list2 = list3;
        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list2);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
        } else {
            bVarB.i(serialDescriptor, 20, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
        } else {
            bVarB.i(serialDescriptor, 21, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor)) {
            i2 = i3;
            if (i2 != 1) {
            }
            bVarB.c(serialDescriptor);
        }
        i2 = i3;
        bVarB.u(22, i2, serialDescriptor);
        bVarB.c(serialDescriptor);
    }
}
