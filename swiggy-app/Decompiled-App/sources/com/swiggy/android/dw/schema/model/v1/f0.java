package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.schema.properties.a4;
import com.swiggy.android.dw.schema.properties.c5;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.i4;
import com.swiggy.android.dw.schema.properties.k2;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.q1;
import com.swiggy.android.dw.schema.properties.s1;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.y3;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f25881a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        f0 f0Var = new f0();
        f25881a = f0Var;
        l1 l1Var = new l1("lottie", f0Var, 27);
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
        Lazy[] lazyArr = h0.C;
        z1 z1Var = z1.f88597a;
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        c5 c5Var = c5.f26145a;
        return new KSerializer[]{z1Var, e0Var, e0Var, e0Var, e0Var, e0Var, e0Var, kotlinx.serialization.internal.h.f88527a, c5Var, c5Var, com.swiggy.android.dw.schema.properties.z0.f26295a, q1.f26244a, e0Var, com.facebook.appevents.j.x((KSerializer) lazyArr[13].getF87262a()), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.n0.f26226c), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.w0.f26276a), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.a.f26128a), lazyArr[17].getF87262a(), com.facebook.appevents.j.x((KSerializer) lazyArr[18].getF87262a()), lazyArr[19].getF87262a(), z1Var, k2.f26207a, com.facebook.appevents.j.x((KSerializer) lazyArr[22].getF87262a()), lazyArr[23].getF87262a(), e0Var, com.facebook.appevents.j.x((KSerializer) lazyArr[25].getF87262a()), com.facebook.appevents.j.x(y3.f26292a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        int i3;
        s1 s1Var;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = h0.C;
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        float fS4 = 0.0f;
        float fS5 = 0.0f;
        float fS6 = 0.0f;
        float fS7 = 0.0f;
        float fS8 = 0.0f;
        com.swiggy.android.dw.schema.properties.b0 b0Var = null;
        s1 s1Var2 = null;
        a4 a4Var = null;
        s4 s4Var = null;
        com.swiggy.android.dw.schema.properties.m0 m0Var = null;
        i4 i4Var = null;
        int i4 = 0;
        com.swiggy.android.dw.schema.properties.y0 y0Var = null;
        com.swiggy.android.dw.schema.properties.c cVar = null;
        List list = null;
        Map map = null;
        List list2 = null;
        m2 m2Var = null;
        s4 s4Var2 = null;
        boolean z = false;
        boolean z2 = true;
        String strM = null;
        e5 e5Var = null;
        String strM2 = null;
        e5 e5Var2 = null;
        com.swiggy.android.dw.schema.properties.b1 b1Var = null;
        while (z2) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z2 = false;
                    s1Var2 = s1Var2;
                    a4Var = a4Var;
                    break;
                case 0:
                    s1Var = s1Var2;
                    strM = aVarB.m(serialDescriptor, 0);
                    i4 |= 1;
                    s1Var2 = s1Var;
                    b0Var = b0Var;
                    a4Var = a4Var;
                    break;
                case 1:
                    b0Var = b0Var;
                    a4Var = a4Var;
                    fS2 = aVarB.s(serialDescriptor, 1);
                    i4 |= 2;
                    b0Var = b0Var;
                    a4Var = a4Var;
                    break;
                case 2:
                    b0Var = b0Var;
                    a4Var = a4Var;
                    fS3 = aVarB.s(serialDescriptor, 2);
                    i4 |= 4;
                    b0Var = b0Var;
                    a4Var = a4Var;
                    break;
                case 3:
                    b0Var = b0Var;
                    a4Var = a4Var;
                    fS4 = aVarB.s(serialDescriptor, 3);
                    i4 |= 8;
                    b0Var = b0Var;
                    a4Var = a4Var;
                    break;
                case 4:
                    b0Var = b0Var;
                    a4Var = a4Var;
                    fS5 = aVarB.s(serialDescriptor, 4);
                    i4 |= 16;
                    b0Var = b0Var;
                    a4Var = a4Var;
                    break;
                case 5:
                    b0Var = b0Var;
                    a4Var = a4Var;
                    fS6 = aVarB.s(serialDescriptor, 5);
                    i4 |= 32;
                    b0Var = b0Var;
                    a4Var = a4Var;
                    break;
                case 6:
                    b0Var = b0Var;
                    a4Var = a4Var;
                    fS7 = aVarB.s(serialDescriptor, 6);
                    i4 |= 64;
                    b0Var = b0Var;
                    a4Var = a4Var;
                    break;
                case 7:
                    b0Var = b0Var;
                    a4Var = a4Var;
                    z = aVarB.z(serialDescriptor, 7);
                    i4 |= 128;
                    b0Var = b0Var;
                    a4Var = a4Var;
                    break;
                case 8:
                    s1Var = s1Var2;
                    e5Var = (e5) aVarB.x(serialDescriptor, 8, c5.f26145a, e5Var);
                    i4 |= 256;
                    s1Var2 = s1Var;
                    b0Var = b0Var;
                    a4Var = a4Var;
                    break;
                case 9:
                    s1Var = s1Var2;
                    e5Var2 = (e5) aVarB.x(serialDescriptor, 9, c5.f26145a, e5Var2);
                    i4 |= 512;
                    s1Var2 = s1Var;
                    b0Var = b0Var;
                    a4Var = a4Var;
                    break;
                case 10:
                    s1Var = s1Var2;
                    b1Var = (com.swiggy.android.dw.schema.properties.b1) aVarB.x(serialDescriptor, 10, com.swiggy.android.dw.schema.properties.z0.f26295a, b1Var);
                    i4 |= 1024;
                    s1Var2 = s1Var;
                    b0Var = b0Var;
                    a4Var = a4Var;
                    break;
                case 11:
                    a4Var = a4Var;
                    b0Var = b0Var;
                    s1Var2 = (s1) aVarB.x(serialDescriptor, 11, q1.f26244a, s1Var2);
                    i4 |= Barcode.FORMAT_PDF417;
                    b0Var = b0Var;
                    a4Var = a4Var;
                    break;
                case 12:
                    a4Var = a4Var;
                    fS = aVarB.s(serialDescriptor, 12);
                    i4 |= 4096;
                    b0Var = b0Var;
                    a4Var = a4Var;
                    break;
                case 13:
                    b0Var = (com.swiggy.android.dw.schema.properties.b0) aVarB.n(serialDescriptor, 13, (kotlinx.serialization.b) lazyArr[13].getF87262a(), b0Var);
                    i4 |= 8192;
                    s1Var2 = s1Var2;
                    a4Var = a4Var;
                    break;
                case 14:
                    b0Var = b0Var;
                    s1Var2 = s1Var2;
                    m0Var = (com.swiggy.android.dw.schema.properties.m0) aVarB.n(serialDescriptor, 14, com.swiggy.android.dw.schema.properties.n0.f26226c, m0Var);
                    i4 |= 16384;
                    s1Var2 = s1Var2;
                    b0Var = b0Var;
                    break;
                case 15:
                    y0Var = (com.swiggy.android.dw.schema.properties.y0) aVarB.n(serialDescriptor, 15, com.swiggy.android.dw.schema.properties.w0.f26276a, y0Var);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i4 |= i2;
                    s1Var2 = s1Var2;
                    b0Var = b0Var;
                    break;
                case 16:
                    cVar = (com.swiggy.android.dw.schema.properties.c) aVarB.n(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i4 |= i2;
                    s1Var2 = s1Var2;
                    b0Var = b0Var;
                    break;
                case 17:
                    list = (List) aVarB.x(serialDescriptor, 17, (kotlinx.serialization.b) lazyArr[17].getF87262a(), list);
                    i2 = 131072;
                    i4 |= i2;
                    s1Var2 = s1Var2;
                    b0Var = b0Var;
                    break;
                case 18:
                    map = (Map) aVarB.n(serialDescriptor, 18, (kotlinx.serialization.b) lazyArr[18].getF87262a(), map);
                    i2 = 262144;
                    i4 |= i2;
                    s1Var2 = s1Var2;
                    b0Var = b0Var;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    list2 = (List) aVarB.x(serialDescriptor, 19, (kotlinx.serialization.b) lazyArr[19].getF87262a(), list2);
                    i2 = 524288;
                    i4 |= i2;
                    s1Var2 = s1Var2;
                    b0Var = b0Var;
                    break;
                case 20:
                    strM2 = aVarB.m(serialDescriptor, 20);
                    i3 = 1048576;
                    i4 |= i3;
                    b0Var = b0Var;
                    break;
                case 21:
                    m2Var = (m2) aVarB.x(serialDescriptor, 21, k2.f26207a, m2Var);
                    i2 = 2097152;
                    i4 |= i2;
                    s1Var2 = s1Var2;
                    b0Var = b0Var;
                    break;
                case 22:
                    s4Var2 = (s4) aVarB.n(serialDescriptor, 22, (kotlinx.serialization.b) lazyArr[22].getF87262a(), s4Var2);
                    i2 = 4194304;
                    i4 |= i2;
                    s1Var2 = s1Var2;
                    b0Var = b0Var;
                    break;
                case 23:
                    i4Var = (i4) aVarB.x(serialDescriptor, 23, (kotlinx.serialization.b) lazyArr[23].getF87262a(), i4Var);
                    i2 = 8388608;
                    i4 |= i2;
                    s1Var2 = s1Var2;
                    b0Var = b0Var;
                    break;
                case 24:
                    fS8 = aVarB.s(serialDescriptor, 24);
                    i3 = 16777216;
                    i4 |= i3;
                    b0Var = b0Var;
                    break;
                case 25:
                    s4Var = (s4) aVarB.n(serialDescriptor, 25, (kotlinx.serialization.b) lazyArr[25].getF87262a(), s4Var);
                    i2 = 33554432;
                    i4 |= i2;
                    s1Var2 = s1Var2;
                    b0Var = b0Var;
                    break;
                case 26:
                    a4Var = (a4) aVarB.n(serialDescriptor, 26, y3.f26292a, a4Var);
                    i2 = 67108864;
                    i4 |= i2;
                    s1Var2 = s1Var2;
                    b0Var = b0Var;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        s1 s1Var3 = s1Var2;
        a4 a4Var2 = a4Var;
        e5 e5Var3 = e5Var;
        aVarB.c(serialDescriptor);
        com.swiggy.android.dw.schema.properties.b1 b1Var2 = b1Var;
        s4 s4Var3 = s4Var2;
        float f2 = fS7;
        Map map2 = map;
        List list3 = list2;
        e5 e5Var4 = e5Var2;
        m2 m2Var2 = m2Var;
        return new h0(i4, strM, fS2, fS3, fS4, fS5, fS6, f2, z, e5Var3, e5Var4, b1Var2, s1Var3, fS, b0Var, m0Var, y0Var, cVar, list, map2, list3, strM2, m2Var2, s4Var3, i4Var, fS8, s4Var, a4Var2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:102:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:113:0x0205  */
    /* JADX WARN: Code duplicated, block: B:114:0x0208  */
    /* JADX WARN: Code duplicated, block: B:119:0x0225  */
    /* JADX WARN: Code duplicated, block: B:120:0x0228  */
    /* JADX WARN: Code duplicated, block: B:125:0x023d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0240  */
    /* JADX WARN: Code duplicated, block: B:133:0x025d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x025f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0274  */
    /* JADX WARN: Code duplicated, block: B:138:0x0277  */
    /* JADX WARN: Code duplicated, block: B:13:0x008a  */
    /* JADX WARN: Code duplicated, block: B:143:0x0294  */
    /* JADX WARN: Code duplicated, block: B:144:0x0297  */
    /* JADX WARN: Code duplicated, block: B:150:0x02ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:155:0x02c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:19:0x009c  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:55:0x0107  */
    /* JADX WARN: Code duplicated, block: B:61:0x011d  */
    /* JADX WARN: Code duplicated, block: B:65:0x012b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0130  */
    /* JADX WARN: Code duplicated, block: B:74:0x014b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0157  */
    /* JADX WARN: Code duplicated, block: B:78:0x015a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0177  */
    /* JADX WARN: Code duplicated, block: B:84:0x017a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0191  */
    /* JADX WARN: Code duplicated, block: B:90:0x0194  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ae  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:144:0x0297
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlinx.serialization.h
    public final void serialize(kotlinx.serialization.encoding.Encoder r30, java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.android.dw.schema.model.v1.f0.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
