package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.schema.properties.b5;
import com.swiggy.android.dw.schema.properties.b7;
import com.swiggy.android.dw.schema.properties.c5;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.j7;
import com.swiggy.android.dw.schema.properties.k2;
import com.swiggy.android.dw.schema.properties.k7;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.m7;
import com.swiggy.android.dw.schema.properties.q1;
import com.swiggy.android.dw.schema.properties.s1;
import com.swiggy.android.dw.schema.properties.x2;
import com.swiggy.android.dw.schema.properties.y6;
import com.swiggy.android.dw.schema.properties.z6;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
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
public final /* synthetic */ class b1 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b1 f25854a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b1 b1Var = new b1();
        f25854a = b1Var;
        l1 l1Var = new l1(CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO, b1Var, 32);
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
        Lazy[] lazyArr = d1.H;
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        c5 c5Var = c5.f26145a;
        k7 k7Var = k7.f26209a;
        return new KSerializer[]{z1.f88597a, e0Var, e0Var, e0Var, e0Var, e0Var, e0Var, hVar, c5Var, c5Var, com.swiggy.android.dw.schema.properties.z0.f26295a, q1.f26244a, e0Var, com.facebook.appevents.j.x((KSerializer) lazyArr[13].getF87262a()), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.n0.f26226c), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.w0.f26276a), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.a.f26128a), lazyArr[17].getF87262a(), com.facebook.appevents.j.x((KSerializer) lazyArr[18].getF87262a()), lazyArr[19].getF87262a(), com.facebook.appevents.j.x((KSerializer) lazyArr[20].getF87262a()), com.facebook.appevents.j.x((KSerializer) lazyArr[21].getF87262a()), k2.f26207a, lazyArr[23].getF87262a(), z6.f26298a, k7Var, k7Var, k7Var, hVar, e0Var, hVar, com.facebook.appevents.j.x((KSerializer) lazyArr[31].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        int i3;
        int i4;
        int i5;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = d1.H;
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        float fS4 = 0.0f;
        float fS5 = 0.0f;
        float fS6 = 0.0f;
        float fS7 = 0.0f;
        float fS8 = 0.0f;
        m7 m7Var = null;
        m7 m7Var2 = null;
        b7 b7Var = null;
        y6 y6Var = null;
        b5 b5Var = null;
        m2 m2Var = null;
        m7 m7Var3 = null;
        com.swiggy.android.dw.schema.properties.y0 y0Var = null;
        com.swiggy.android.dw.schema.properties.c cVar = null;
        List list = null;
        Map map = null;
        List list2 = null;
        j7 j7Var = null;
        x2 x2Var = null;
        boolean z = false;
        boolean z2 = true;
        String strM = null;
        e5 e5Var = null;
        e5 e5Var2 = null;
        com.swiggy.android.dw.schema.properties.b1 b1Var = null;
        s1 s1Var = null;
        com.swiggy.android.dw.schema.properties.b0 b0Var = null;
        int i6 = 0;
        com.swiggy.android.dw.schema.properties.m0 m0Var = null;
        boolean z3 = false;
        boolean z4 = false;
        while (z2) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    i2 = i6;
                    z2 = false;
                    m7Var2 = m7Var2;
                    i6 = i2;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 0:
                    i2 = i6 | 1;
                    strM = aVarB.m(serialDescriptor, 0);
                    m7Var2 = m7Var2;
                    i6 = i2;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 1:
                    m7Var = m7Var;
                    y0Var = y0Var;
                    cVar = cVar;
                    i2 = i6 | 2;
                    fS2 = aVarB.s(serialDescriptor, 1);
                    m7Var2 = m7Var2;
                    i6 = i2;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 2:
                    i2 = i6 | 4;
                    fS3 = aVarB.s(serialDescriptor, 2);
                    m7Var2 = m7Var2;
                    i6 = i2;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 3:
                    i2 = i6 | 8;
                    fS4 = aVarB.s(serialDescriptor, 3);
                    m7Var2 = m7Var2;
                    i6 = i2;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 4:
                    i2 = i6 | 16;
                    fS5 = aVarB.s(serialDescriptor, 4);
                    m7Var2 = m7Var2;
                    i6 = i2;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 5:
                    i2 = i6 | 32;
                    fS6 = aVarB.s(serialDescriptor, 5);
                    m7Var2 = m7Var2;
                    i6 = i2;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 6:
                    i2 = i6 | 64;
                    fS7 = aVarB.s(serialDescriptor, 6);
                    m7Var2 = m7Var2;
                    i6 = i2;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 7:
                    z = aVarB.z(serialDescriptor, 7);
                    i3 = i6 | 128;
                    m7Var2 = m7Var2;
                    y0Var = y0Var;
                    i6 = i3;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 8:
                    m7Var = m7Var;
                    y0Var = y0Var;
                    cVar = cVar;
                    i6 |= 256;
                    m7Var2 = m7Var2;
                    e5Var = (e5) aVarB.x(serialDescriptor, 8, c5.f26145a, e5Var);
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 9:
                    m7Var = m7Var;
                    y0Var = y0Var;
                    cVar = cVar;
                    i6 |= 512;
                    m7Var2 = m7Var2;
                    e5Var2 = (e5) aVarB.x(serialDescriptor, 9, c5.f26145a, e5Var2);
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 10:
                    m7Var = m7Var;
                    y0Var = y0Var;
                    cVar = cVar;
                    i6 |= 1024;
                    m7Var2 = m7Var2;
                    b1Var = (com.swiggy.android.dw.schema.properties.b1) aVarB.x(serialDescriptor, 10, com.swiggy.android.dw.schema.properties.z0.f26295a, b1Var);
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 11:
                    s1 s1Var2 = (s1) aVarB.x(serialDescriptor, 11, q1.f26244a, s1Var);
                    i3 = i6 | Barcode.FORMAT_PDF417;
                    s1Var = s1Var2;
                    m7Var2 = m7Var2;
                    y0Var = y0Var;
                    i6 = i3;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 12:
                    i2 = i6 | 4096;
                    fS = aVarB.s(serialDescriptor, 12);
                    m7Var2 = m7Var2;
                    i6 = i2;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 13:
                    m7Var = m7Var;
                    y0Var = y0Var;
                    cVar = cVar;
                    i6 |= 8192;
                    m7Var2 = m7Var2;
                    b0Var = (com.swiggy.android.dw.schema.properties.b0) aVarB.n(serialDescriptor, 13, (kotlinx.serialization.b) lazyArr[13].getF87262a(), b0Var);
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 14:
                    m7Var = m7Var;
                    cVar = cVar;
                    y0Var = y0Var;
                    i4 = i6 | 16384;
                    m0Var = (com.swiggy.android.dw.schema.properties.m0) aVarB.n(serialDescriptor, 14, com.swiggy.android.dw.schema.properties.n0.f26226c, m0Var);
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 15:
                    m7Var = m7Var;
                    cVar = cVar;
                    y0Var = (com.swiggy.android.dw.schema.properties.y0) aVarB.n(serialDescriptor, 15, com.swiggy.android.dw.schema.properties.w0.f26276a, y0Var);
                    i6 |= MessageValidator.MAX_MESSAGE_LEN;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 16:
                    y0Var = y0Var;
                    m7Var = m7Var;
                    com.swiggy.android.dw.schema.properties.c cVar2 = (com.swiggy.android.dw.schema.properties.c) aVarB.n(serialDescriptor, 16, com.swiggy.android.dw.schema.properties.a.f26128a, cVar);
                    i6 |= Streams.DEFAULT_BUFFER_SIZE;
                    cVar = cVar2;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 17:
                    list = (List) aVarB.x(serialDescriptor, 17, (kotlinx.serialization.b) lazyArr[17].getF87262a(), list);
                    i5 = 131072;
                    i4 = i6 | i5;
                    m7Var = m7Var;
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 18:
                    map = (Map) aVarB.n(serialDescriptor, 18, (kotlinx.serialization.b) lazyArr[18].getF87262a(), map);
                    i5 = 262144;
                    i4 = i6 | i5;
                    m7Var = m7Var;
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    list2 = (List) aVarB.x(serialDescriptor, 19, (kotlinx.serialization.b) lazyArr[19].getF87262a(), list2);
                    i5 = 524288;
                    i4 = i6 | i5;
                    m7Var = m7Var;
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 20:
                    j7Var = (j7) aVarB.n(serialDescriptor, 20, (kotlinx.serialization.b) lazyArr[20].getF87262a(), j7Var);
                    i5 = 1048576;
                    i4 = i6 | i5;
                    m7Var = m7Var;
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 21:
                    x2Var = (x2) aVarB.n(serialDescriptor, 21, (kotlinx.serialization.b) lazyArr[21].getF87262a(), x2Var);
                    i5 = 2097152;
                    i4 = i6 | i5;
                    m7Var = m7Var;
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 22:
                    m2Var = (m2) aVarB.x(serialDescriptor, 22, k2.f26207a, m2Var);
                    i5 = 4194304;
                    i4 = i6 | i5;
                    m7Var = m7Var;
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 23:
                    y6Var = (y6) aVarB.x(serialDescriptor, 23, (kotlinx.serialization.b) lazyArr[23].getF87262a(), y6Var);
                    i5 = 8388608;
                    i4 = i6 | i5;
                    m7Var = m7Var;
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 24:
                    b7Var = (b7) aVarB.x(serialDescriptor, 24, z6.f26298a, b7Var);
                    i5 = 16777216;
                    i4 = i6 | i5;
                    m7Var = m7Var;
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 25:
                    m7Var2 = (m7) aVarB.x(serialDescriptor, 25, k7.f26209a, m7Var2);
                    i5 = 33554432;
                    i4 = i6 | i5;
                    m7Var = m7Var;
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 26:
                    m7Var = (m7) aVarB.x(serialDescriptor, 26, k7.f26209a, m7Var);
                    i5 = 67108864;
                    i4 = i6 | i5;
                    m7Var = m7Var;
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    m7Var3 = (m7) aVarB.x(serialDescriptor, 27, k7.f26209a, m7Var3);
                    i5 = 134217728;
                    i4 = i6 | i5;
                    m7Var = m7Var;
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 28:
                    z3 = aVarB.z(serialDescriptor, 28);
                    i5 = 268435456;
                    i4 = i6 | i5;
                    m7Var = m7Var;
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 29:
                    y0Var = y0Var;
                    cVar = cVar;
                    m7Var = m7Var;
                    fS8 = aVarB.s(serialDescriptor, 29);
                    i6 |= 536870912;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 30:
                    z4 = aVarB.z(serialDescriptor, 30);
                    i5 = 1073741824;
                    i4 = i6 | i5;
                    m7Var = m7Var;
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                case 31:
                    b5Var = (b5) aVarB.n(serialDescriptor, 31, (kotlinx.serialization.b) lazyArr[31].getF87262a(), b5Var);
                    i5 = Integer.MIN_VALUE;
                    i4 = i6 | i5;
                    m7Var = m7Var;
                    i6 = i4;
                    y0Var = y0Var;
                    m7Var = m7Var;
                    cVar = cVar;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        com.swiggy.android.dw.schema.properties.y0 y0Var2 = y0Var;
        com.swiggy.android.dw.schema.properties.c cVar3 = cVar;
        int i7 = i6;
        m7 m7Var4 = m7Var2;
        e5 e5Var3 = e5Var;
        aVarB.c(serialDescriptor);
        e5 e5Var4 = e5Var2;
        com.swiggy.android.dw.schema.properties.b1 b1Var2 = b1Var;
        j7 j7Var2 = j7Var;
        x2 x2Var2 = x2Var;
        return new d1(i7, strM, fS2, fS3, fS4, fS5, fS6, fS7, z, e5Var3, e5Var4, b1Var2, s1Var, fS, b0Var, m0Var, y0Var2, cVar3, list, map, list2, j7Var2, x2Var2, m2Var, y6Var, b7Var, m7Var4, m7Var, m7Var3, z3, fS8, z4, b5Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:102:0x01da  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:108:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:113:0x0217  */
    /* JADX WARN: Code duplicated, block: B:114:0x021a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0238 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x023a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0250 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x0252  */
    /* JADX WARN: Code duplicated, block: B:129:0x0267  */
    /* JADX WARN: Code duplicated, block: B:130:0x026a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0286  */
    /* JADX WARN: Code duplicated, block: B:137:0x0289  */
    /* JADX WARN: Code duplicated, block: B:142:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:149:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:150:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:155:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:156:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:161:0x0300  */
    /* JADX WARN: Code duplicated, block: B:162:0x0303  */
    /* JADX WARN: Code duplicated, block: B:167:0x031d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0320  */
    /* JADX WARN: Code duplicated, block: B:173:0x0330  */
    /* JADX WARN: Code duplicated, block: B:174:0x0333  */
    /* JADX WARN: Code duplicated, block: B:179:0x0347  */
    /* JADX WARN: Code duplicated, block: B:180:0x034a  */
    /* JADX WARN: Code duplicated, block: B:186:0x035b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:187:0x035d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0142  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:186:0x035b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlinx.serialization.h
    public final void serialize(kotlinx.serialization.encoding.Encoder r35, java.lang.Object r36) {
        /*
            Method dump skipped, instruction units count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.android.dw.schema.model.v1.b1.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
