package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.schema.properties.Typography;
import com.swiggy.android.dw.schema.properties.c5;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.q1;
import com.swiggy.android.dw.schema.properties.s1;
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
public final /* synthetic */ class y0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y0 f25989a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        y0 y0Var = new y0();
        f25989a = y0Var;
        l1 l1Var = new l1(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, y0Var, 31);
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
        l1Var.k("t", true);
        l1Var.k("tc", true);
        l1Var.k("ts", true);
        l1Var.k("tml", true);
        l1Var.k("ca", true);
        l1Var.k("tst", true);
        l1Var.k("tsu", true);
        l1Var.k("te", true);
        l1Var.k("tiac", true);
        l1Var.k("ty", true);
        l1Var.k("hglt", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = a1.G;
        z1 z1Var = z1.f88597a;
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        c5 c5Var = c5.f26145a;
        return new KSerializer[]{z1Var, e0Var, e0Var, e0Var, e0Var, e0Var, e0Var, hVar, c5Var, c5Var, com.swiggy.android.dw.schema.properties.z0.f26295a, q1.f26244a, e0Var, com.facebook.appevents.j.x((KSerializer) lazyArr[13].getF87262a()), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.n0.f26226c), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.w0.f26276a), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.a.f26128a), lazyArr[17].getF87262a(), com.facebook.appevents.j.x((KSerializer) lazyArr[18].getF87262a()), lazyArr[19].getF87262a(), com.facebook.appevents.j.x(z1Var), z1Var, e0Var, com.facebook.appevents.j.x(kotlinx.serialization.internal.o0.f88561a), com.swiggy.android.dw.schema.properties.d.f26148a, hVar, hVar, hVar, hVar, lazyArr[29].getF87262a(), lazyArr[30].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = a1.G;
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        float fS4 = 0.0f;
        float fS5 = 0.0f;
        float fS6 = 0.0f;
        float fS7 = 0.0f;
        float fS8 = 0.0f;
        com.swiggy.android.dw.schema.properties.b0 b0Var = null;
        s1 s1Var = null;
        List list = null;
        Typography typography = null;
        com.swiggy.android.dw.schema.properties.m0 m0Var = null;
        com.swiggy.android.dw.schema.properties.f fVar = null;
        int i3 = 0;
        com.swiggy.android.dw.schema.properties.y0 y0Var = null;
        com.swiggy.android.dw.schema.properties.c cVar = null;
        List list2 = null;
        Map map = null;
        List list3 = null;
        String str = null;
        Integer num = null;
        boolean z = false;
        boolean z2 = true;
        String strM = null;
        e5 e5Var = null;
        e5 e5Var2 = null;
        String strM2 = null;
        com.swiggy.android.dw.schema.properties.b1 b1Var = null;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        while (z2) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z2 = false;
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 0:
                    i3 |= 1;
                    strM = aVarB.m(serialDescriptor, 0);
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 1:
                    b0Var = b0Var;
                    s1Var = s1Var;
                    i3 |= 2;
                    fS2 = aVarB.s(serialDescriptor, 1);
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 2:
                    b0Var = b0Var;
                    s1Var = s1Var;
                    i3 |= 4;
                    fS3 = aVarB.s(serialDescriptor, 2);
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 3:
                    b0Var = b0Var;
                    s1Var = s1Var;
                    i3 |= 8;
                    fS4 = aVarB.s(serialDescriptor, 3);
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 4:
                    b0Var = b0Var;
                    s1Var = s1Var;
                    i3 |= 16;
                    fS5 = aVarB.s(serialDescriptor, 4);
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 5:
                    b0Var = b0Var;
                    s1Var = s1Var;
                    i3 |= 32;
                    fS6 = aVarB.s(serialDescriptor, 5);
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 6:
                    b0Var = b0Var;
                    s1Var = s1Var;
                    i3 |= 64;
                    fS7 = aVarB.s(serialDescriptor, 6);
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 7:
                    b0Var = b0Var;
                    s1Var = s1Var;
                    z = aVarB.z(serialDescriptor, 7);
                    i3 |= 128;
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 8:
                    b0Var = b0Var;
                    s1Var = s1Var;
                    i3 |= 256;
                    e5Var = (e5) aVarB.x(serialDescriptor, 8, c5.f26145a, e5Var);
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 9:
                    b0Var = b0Var;
                    s1Var = s1Var;
                    i3 |= 512;
                    e5Var2 = (e5) aVarB.x(serialDescriptor, 9, c5.f26145a, e5Var2);
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 10:
                    b0Var = b0Var;
                    s1Var = s1Var;
                    i3 |= 1024;
                    b1Var = (com.swiggy.android.dw.schema.properties.b1) aVarB.x(serialDescriptor, 10, com.swiggy.android.dw.schema.properties.z0.f26295a, b1Var);
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 11:
                    b0Var = b0Var;
                    s1 s1Var2 = (s1) aVarB.x(serialDescriptor, 11, q1.f26244a, s1Var);
                    i3 |= Barcode.FORMAT_PDF417;
                    s1Var = s1Var2;
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 12:
                    s1Var = s1Var;
                    i3 |= 4096;
                    fS = aVarB.s(serialDescriptor, 12);
                    b0Var = b0Var;
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 13:
                    s1Var = s1Var;
                    i3 |= 8192;
                    b0Var = (com.swiggy.android.dw.schema.properties.b0) aVarB.n(serialDescriptor, 13, (kotlinx.serialization.b) lazyArr[13].getF87262a(), b0Var);
                    list = list;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 14:
                    b0Var = b0Var;
                    s1Var = s1Var;
                    m0Var = (com.swiggy.android.dw.schema.properties.m0) aVarB.n(serialDescriptor, 14, com.swiggy.android.dw.schema.properties.n0.f26226c, m0Var);
                    i3 |= 16384;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 15:
                    y0Var = (com.swiggy.android.dw.schema.properties.y0) aVarB.n(serialDescriptor, 15, com.swiggy.android.dw.schema.properties.w0.f26276a, y0Var);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 16:
                    cVar = (com.swiggy.android.dw.schema.properties.c) aVarB.n(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 17:
                    list2 = (List) aVarB.x(serialDescriptor, 17, (kotlinx.serialization.b) lazyArr[17].getF87262a(), list2);
                    i2 = 131072;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 18:
                    map = (Map) aVarB.n(serialDescriptor, 18, (kotlinx.serialization.b) lazyArr[18].getF87262a(), map);
                    i2 = 262144;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    list3 = (List) aVarB.x(serialDescriptor, 19, (kotlinx.serialization.b) lazyArr[19].getF87262a(), list3);
                    i2 = 524288;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 20:
                    str = (String) aVarB.n(serialDescriptor, 20, z1.f88597a, str);
                    i2 = 1048576;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 21:
                    strM2 = aVarB.m(serialDescriptor, 21);
                    i2 = 2097152;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 22:
                    b0Var = b0Var;
                    s1Var = s1Var;
                    i3 |= 4194304;
                    fS8 = aVarB.s(serialDescriptor, 22);
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 23:
                    num = (Integer) aVarB.n(serialDescriptor, 23, kotlinx.serialization.internal.o0.f88561a, num);
                    i2 = 8388608;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 24:
                    fVar = (com.swiggy.android.dw.schema.properties.f) aVarB.x(serialDescriptor, 24, com.swiggy.android.dw.schema.properties.d.f26148a, fVar);
                    i2 = 16777216;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 25:
                    z3 = aVarB.z(serialDescriptor, 25);
                    i2 = 33554432;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 26:
                    z4 = aVarB.z(serialDescriptor, 26);
                    i2 = 67108864;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    z5 = aVarB.z(serialDescriptor, 27);
                    i2 = 134217728;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 28:
                    z6 = aVarB.z(serialDescriptor, 28);
                    i2 = 268435456;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 29:
                    typography = (Typography) aVarB.x(serialDescriptor, 29, (kotlinx.serialization.b) lazyArr[29].getF87262a(), typography);
                    i2 = 536870912;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                case 30:
                    list = (List) aVarB.x(serialDescriptor, 30, (kotlinx.serialization.b) lazyArr[30].getF87262a(), list);
                    i2 = 1073741824;
                    i3 |= i2;
                    s1Var = s1Var;
                    b0Var = b0Var;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        s1 s1Var3 = s1Var;
        List list4 = list;
        e5 e5Var3 = e5Var;
        aVarB.c(serialDescriptor);
        com.swiggy.android.dw.schema.properties.b1 b1Var2 = b1Var;
        Integer num2 = num;
        float f2 = fS7;
        Map map2 = map;
        List list5 = list3;
        e5 e5Var4 = e5Var2;
        String str2 = str;
        return new a1(i3, strM, fS2, fS3, fS4, fS5, fS6, f2, z, e5Var3, e5Var4, b1Var2, s1Var3, fS, b0Var, m0Var, y0Var, cVar, list2, map2, list5, str2, strM2, fS8, num2, fVar, z3, z4, z5, z6, typography, list4);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:101:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:106:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:112:0x0214  */
    /* JADX WARN: Code duplicated, block: B:113:0x0217  */
    /* JADX WARN: Code duplicated, block: B:119:0x0235 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x0237  */
    /* JADX WARN: Code duplicated, block: B:123:0x0246  */
    /* JADX WARN: Code duplicated, block: B:124:0x0249  */
    /* JADX WARN: Code duplicated, block: B:129:0x025e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0261  */
    /* JADX WARN: Code duplicated, block: B:136:0x0276 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0278  */
    /* JADX WARN: Code duplicated, block: B:13:0x0099  */
    /* JADX WARN: Code duplicated, block: B:140:0x0287  */
    /* JADX WARN: Code duplicated, block: B:141:0x028a  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:158:0x02c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:159:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:163:0x02d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:167:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:168:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:173:0x0302  */
    /* JADX WARN: Code duplicated, block: B:174:0x0305  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:54:0x0116  */
    /* JADX WARN: Code duplicated, block: B:60:0x012c  */
    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:67:0x013f  */
    /* JADX WARN: Code duplicated, block: B:73:0x015a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x0169  */
    /* JADX WARN: Code duplicated, block: B:82:0x0186  */
    /* JADX WARN: Code duplicated, block: B:83:0x0189  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:95:0x01bd  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:163:0x02d7
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlinx.serialization.h
    public final void serialize(kotlinx.serialization.encoding.Encoder r34, java.lang.Object r35) {
        /*
            Method dump skipped, instruction units count: 800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.android.dw.schema.model.v1.y0.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
