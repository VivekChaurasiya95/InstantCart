package com.moengage.core.internal.model.network.config;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f24369a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        i iVar = new i();
        f24369a = iVar;
        l1 l1Var = new l1("com.moengage.core.internal.model.network.config.ConfigResponse", iVar, 40);
        l1Var.k("a_s", true);
        l1Var.k("i_s", true);
        l1Var.k("g_s", true);
        l1Var.k("in_s", true);
        l1Var.k("d_t", true);
        l1Var.k("p_f_s", true);
        l1Var.k("s_log", true);
        l1Var.k("d_s_r_i", true);
        l1Var.k("p_f_t", true);
        l1Var.k("e_b_c", true);
        l1Var.k("m_s_t", true);
        l1Var.k("b_e", true);
        l1Var.k("f_e", true);
        l1Var.k("u_a_c_t", true);
        l1Var.k("b_uid_r", true);
        l1Var.k("dt_s_t", true);
        l1Var.k("s_i_d", true);
        l1Var.k("src_ext", true);
        l1Var.k("log_level", true);
        l1Var.k("b_ua", true);
        l1Var.k("c_s", true);
        l1Var.k("in_st_s", true);
        l1Var.k("pt_w_o", true);
        l1Var.k("w_e", true);
        l1Var.k("b_m_d_s_i", true);
        l1Var.k("gzip", true);
        l1Var.k("r_c_s_i", true);
        l1Var.k("r_a_b_m_r_c", true);
        l1Var.k("a_c_i_s", true);
        l1Var.k("a_c_d_s_i", true);
        l1Var.k("u_i_s", true);
        l1Var.k("ce_kmm", true);
        l1Var.k("cr_trk", true);
        l1Var.k("cr_c_t", true);
        l1Var.k("pg_b_o", true);
        l1Var.k("ac_s", true);
        l1Var.k("b_da", true);
        l1Var.k("dc", true);
        l1Var.k("p_u_a_c_t", true);
        l1Var.k("p_b_ua", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = k.O;
        z1 z1Var = z1.f88597a;
        KSerializer kSerializer = kSerializerArr[11];
        KSerializer kSerializer2 = kSerializerArr[12];
        KSerializer kSerializer3 = kSerializerArr[14];
        KSerializer kSerializer4 = kSerializerArr[17];
        KSerializer kSerializer5 = kSerializerArr[19];
        KSerializer kSerializer6 = kSerializerArr[22];
        KSerializer kSerializer7 = kSerializerArr[23];
        KSerializer kSerializer8 = kSerializerArr[30];
        KSerializer kSerializer9 = kSerializerArr[34];
        KSerializer kSerializer10 = kSerializerArr[36];
        KSerializer kSerializerX = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializer11 = kSerializerArr[39];
        v0 v0Var = v0.f88578a;
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, v0Var, v0Var, o0Var, v0Var, kSerializer, kSerializer2, v0Var, kSerializer3, v0Var, v0Var, kSerializer4, z1Var, kSerializer5, z1Var, z1Var, kSerializer6, kSerializer7, v0Var, z1Var, v0Var, o0Var, z1Var, v0Var, kSerializer8, z1Var, z1Var, v0Var, kSerializer9, z1Var, kSerializer10, kSerializerX, v0Var, kSerializer11};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = k.O;
        long jG = 0;
        long jG2 = 0;
        long jG3 = 0;
        long jG4 = 0;
        long j2 = 0;
        long j3 = 0;
        long jG5 = 0;
        long jG6 = 0;
        long jG7 = 0;
        long jG8 = 0;
        long jG9 = 0;
        Set set = null;
        Set set2 = null;
        Set set3 = null;
        Set set4 = null;
        Set set5 = null;
        Set set6 = null;
        Set set7 = null;
        int i3 = 0;
        int i4 = 0;
        Set set8 = null;
        Map map = null;
        Set set9 = null;
        String str = null;
        Set set10 = null;
        String strM = null;
        String strM2 = null;
        int iK = 0;
        boolean z = true;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        String strM9 = null;
        String strM10 = null;
        int iK2 = 0;
        String strM11 = null;
        String strM12 = null;
        String strM13 = null;
        String strM14 = null;
        String strM15 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    set6 = set6;
                    z = false;
                    set = set;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 0:
                    i3 |= 1;
                    set6 = set6;
                    strM3 = aVarB.m(serialDescriptor, 0);
                    set = set;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 1:
                    set7 = set7;
                    i3 |= 2;
                    set6 = set6;
                    strM5 = aVarB.m(serialDescriptor, 1);
                    set = set;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 2:
                    set = set;
                    set7 = set7;
                    i3 |= 4;
                    set6 = set6;
                    strM8 = aVarB.m(serialDescriptor, 2);
                    set = set;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 3:
                    set = set;
                    set7 = set7;
                    i3 |= 8;
                    set6 = set6;
                    strM9 = aVarB.m(serialDescriptor, 3);
                    set = set;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 4:
                    set = set;
                    set7 = set7;
                    i3 |= 16;
                    set6 = set6;
                    strM12 = aVarB.m(serialDescriptor, 4);
                    set = set;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 5:
                    strM = aVarB.m(serialDescriptor, 5);
                    i3 |= 32;
                    set6 = set6;
                    set = set;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 6:
                    strM2 = aVarB.m(serialDescriptor, 6);
                    i3 |= 64;
                    set6 = set6;
                    set = set;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 7:
                    set = set;
                    set7 = set7;
                    i3 |= 128;
                    set6 = set6;
                    jG = aVarB.g(serialDescriptor, 7);
                    set = set;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 8:
                    set = set;
                    set7 = set7;
                    i3 |= 256;
                    set6 = set6;
                    jG2 = aVarB.g(serialDescriptor, 8);
                    set = set;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 9:
                    iK = aVarB.k(serialDescriptor, 9);
                    i3 |= 512;
                    set6 = set6;
                    set = set;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 10:
                    set = set;
                    set7 = set7;
                    i3 |= 1024;
                    set6 = set6;
                    jG3 = aVarB.g(serialDescriptor, 10);
                    set = set;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 11:
                    set = set;
                    set7 = set7;
                    Set set11 = (Set) aVarB.x(serialDescriptor, 11, kSerializerArr[11], set6);
                    i3 |= Barcode.FORMAT_PDF417;
                    set6 = set11;
                    set = set;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 12:
                    set6 = set6;
                    set = set;
                    i3 |= 4096;
                    set7 = (Set) aVarB.x(serialDescriptor, 12, kSerializerArr[12], set7);
                    set = set;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 13:
                    set6 = set6;
                    set7 = set7;
                    i3 |= 8192;
                    jG4 = aVarB.g(serialDescriptor, 13);
                    set6 = set6;
                    set7 = set7;
                    break;
                case 14:
                    set6 = set6;
                    set7 = set7;
                    set4 = (Set) aVarB.x(serialDescriptor, 14, kSerializerArr[14], set4);
                    i3 |= 16384;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 15:
                    set6 = set6;
                    set7 = set7;
                    long jG10 = aVarB.g(serialDescriptor, 15);
                    i3 |= MessageValidator.MAX_MESSAGE_LEN;
                    j2 = jG10;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 16:
                    set6 = set6;
                    set7 = set7;
                    long jG11 = aVarB.g(serialDescriptor, 16);
                    i3 |= Streams.DEFAULT_BUFFER_SIZE;
                    j3 = jG11;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 17:
                    set3 = (Set) aVarB.x(serialDescriptor, 17, kSerializerArr[17], set3);
                    i2 = 131072;
                    i3 |= i2;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 18:
                    strM4 = aVarB.m(serialDescriptor, 18);
                    i2 = 262144;
                    i3 |= i2;
                    set6 = set6;
                    set7 = set7;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    set2 = (Set) aVarB.x(serialDescriptor, 19, kSerializerArr[19], set2);
                    i2 = 524288;
                    i3 |= i2;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 20:
                    strM6 = aVarB.m(serialDescriptor, 20);
                    i2 = 1048576;
                    i3 |= i2;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 21:
                    strM7 = aVarB.m(serialDescriptor, 21);
                    i2 = 2097152;
                    i3 |= i2;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 22:
                    set = (Set) aVarB.x(serialDescriptor, 22, kSerializerArr[22], set);
                    i2 = 4194304;
                    i3 |= i2;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 23:
                    set5 = (Set) aVarB.x(serialDescriptor, 23, kSerializerArr[23], set5);
                    i2 = 8388608;
                    i3 |= i2;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 24:
                    set6 = set6;
                    set7 = set7;
                    i3 |= 16777216;
                    jG5 = aVarB.g(serialDescriptor, 24);
                    set6 = set6;
                    set7 = set7;
                    break;
                case 25:
                    strM10 = aVarB.m(serialDescriptor, 25);
                    i2 = 33554432;
                    i3 |= i2;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 26:
                    set6 = set6;
                    set7 = set7;
                    i3 |= 67108864;
                    jG6 = aVarB.g(serialDescriptor, 26);
                    set6 = set6;
                    set7 = set7;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    iK2 = aVarB.k(serialDescriptor, 27);
                    i2 = 134217728;
                    i3 |= i2;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 28:
                    strM11 = aVarB.m(serialDescriptor, 28);
                    i2 = 268435456;
                    i3 |= i2;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 29:
                    set6 = set6;
                    set7 = set7;
                    i3 |= 536870912;
                    jG7 = aVarB.g(serialDescriptor, 29);
                    set6 = set6;
                    set7 = set7;
                    break;
                case 30:
                    set8 = (Set) aVarB.x(serialDescriptor, 30, kSerializerArr[30], set8);
                    i2 = 1073741824;
                    i3 |= i2;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 31:
                    strM13 = aVarB.m(serialDescriptor, 31);
                    i2 = Integer.MIN_VALUE;
                    i3 |= i2;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 32:
                    set6 = set6;
                    set7 = set7;
                    strM14 = aVarB.m(serialDescriptor, 32);
                    i4 |= 1;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 33:
                    set6 = set6;
                    set7 = set7;
                    i4 |= 2;
                    jG8 = aVarB.g(serialDescriptor, 33);
                    set6 = set6;
                    set7 = set7;
                    break;
                case 34:
                    set6 = set6;
                    set7 = set7;
                    map = (Map) aVarB.x(serialDescriptor, 34, kSerializerArr[34], map);
                    i4 |= 4;
                    set6 = set6;
                    set7 = set7;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    set6 = set6;
                    set7 = set7;
                    strM15 = aVarB.m(serialDescriptor, 35);
                    i4 |= 8;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 36:
                    set6 = set6;
                    set7 = set7;
                    set9 = (Set) aVarB.x(serialDescriptor, 36, kSerializerArr[36], set9);
                    i4 |= 16;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 37:
                    set6 = set6;
                    set7 = set7;
                    str = (String) aVarB.n(serialDescriptor, 37, z1.f88597a, str);
                    i4 |= 32;
                    set6 = set6;
                    set7 = set7;
                    break;
                case 38:
                    set6 = set6;
                    set7 = set7;
                    i4 |= 64;
                    jG9 = aVarB.g(serialDescriptor, 38);
                    set6 = set6;
                    set7 = set7;
                    break;
                case 39:
                    set6 = set6;
                    set7 = set7;
                    set10 = (Set) aVarB.x(serialDescriptor, 39, kSerializerArr[39], set10);
                    i4 |= 128;
                    set6 = set6;
                    set7 = set7;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        Set set12 = set;
        aVarB.c(serialDescriptor);
        Set set13 = set10;
        return new k(i3, i4, strM3, strM5, strM8, strM9, strM12, strM, strM2, jG, jG2, iK, jG3, set6, set7, jG4, set4, j2, j3, set3, strM4, set2, strM6, strM7, set12, set5, jG5, strM10, jG6, iK2, strM11, jG7, set8, strM13, strM14, jG8, map, strM15, set9, str, jG9, set13);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x026f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0272  */
    /* JADX WARN: Code duplicated, block: B:141:0x028b  */
    /* JADX WARN: Code duplicated, block: B:142:0x028e  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:150:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:154:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:160:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:162:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:166:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:171:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:172:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:178:0x030f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0315  */
    /* JADX WARN: Code duplicated, block: B:183:0x0322  */
    /* JADX WARN: Code duplicated, block: B:184:0x0325  */
    /* JADX WARN: Code duplicated, block: B:189:0x033c  */
    /* JADX WARN: Code duplicated, block: B:190:0x033f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0352  */
    /* JADX WARN: Code duplicated, block: B:196:0x0355  */
    /* JADX WARN: Code duplicated, block: B:202:0x0369  */
    /* JADX WARN: Code duplicated, block: B:204:0x0370  */
    /* JADX WARN: Code duplicated, block: B:207:0x037d  */
    /* JADX WARN: Code duplicated, block: B:208:0x0380  */
    /* JADX WARN: Code duplicated, block: B:213:0x0399  */
    /* JADX WARN: Code duplicated, block: B:214:0x039c  */
    /* JADX WARN: Code duplicated, block: B:219:0x03af  */
    /* JADX WARN: Code duplicated, block: B:220:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:226:0x03cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:227:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:231:0x03de  */
    /* JADX WARN: Code duplicated, block: B:233:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:236:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:237:0x03f2  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:227:0x03ce
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlinx.serialization.h
    public final void serialize(kotlinx.serialization.encoding.Encoder r56, java.lang.Object r57) {
        /*
            Method dump skipped, instruction units count: 1033
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moengage.core.internal.model.network.config.i.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
