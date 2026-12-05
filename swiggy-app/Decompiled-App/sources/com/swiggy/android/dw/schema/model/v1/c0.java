package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.schema.properties.c5;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.i3;
import com.swiggy.android.dw.schema.properties.k3;
import com.swiggy.android.dw.schema.properties.q1;
import com.swiggy.android.dw.schema.properties.s1;
import com.swiggy.android.dw.schema.properties.x3;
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
public final /* synthetic */ class c0 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f25857a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        c0 c0Var = new c0();
        f25857a = c0Var;
        l1 l1Var = new l1("line", c0Var, 23);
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
        l1Var.k("lt", true);
        l1Var.k("lo", true);
        l1Var.k("lc", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = e0.y;
        z1 z1Var = z1.f88597a;
        kotlinx.serialization.internal.e0 e0Var = kotlinx.serialization.internal.e0.f88518a;
        c5 c5Var = c5.f26145a;
        return new KSerializer[]{z1Var, e0Var, e0Var, e0Var, e0Var, e0Var, e0Var, kotlinx.serialization.internal.h.f88527a, c5Var, c5Var, com.swiggy.android.dw.schema.properties.z0.f26295a, q1.f26244a, e0Var, com.facebook.appevents.j.x((KSerializer) lazyArr[13].getF87262a()), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.n0.f26226c), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.w0.f26276a), com.facebook.appevents.j.x(com.swiggy.android.dw.schema.properties.a.f26128a), lazyArr[17].getF87262a(), com.facebook.appevents.j.x((KSerializer) lazyArr[18].getF87262a()), lazyArr[19].getF87262a(), lazyArr[20].getF87262a(), i3.f26182a, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        e5 e5Var;
        int i2;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = e0.y;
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
        x3 x3Var = null;
        k3 k3Var = null;
        boolean z = false;
        boolean z2 = true;
        String strM = null;
        String strM2 = null;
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
                    x3Var = (x3) aVarB.x(serialDescriptor, 20, (kotlinx.serialization.b) lazyArr[20].getF87262a(), x3Var);
                    i2 = 1048576;
                    i3 |= i2;
                    e5Var3 = e5Var3;
                    e5Var2 = e5Var2;
                    break;
                case 21:
                    k3Var = (k3) aVarB.x(serialDescriptor, 21, i3.f26182a, k3Var);
                    i2 = 2097152;
                    i3 |= i2;
                    e5Var3 = e5Var3;
                    e5Var2 = e5Var2;
                    break;
                case 22:
                    strM2 = aVarB.m(serialDescriptor, 22);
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
        x3 x3Var2 = x3Var;
        k3 k3Var2 = k3Var;
        float f2 = fS7;
        Map map2 = map;
        return new e0(i3, strM, fS2, fS3, fS4, fS5, fS6, f2, z, e5Var4, e5Var2, b1Var, s1Var, fS, b0Var2, m0Var, y0Var, cVar, list, map2, list3, x3Var2, k3Var2, strM2);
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
    /* JADX WARN: Code duplicated, block: B:118:0x0214  */
    /* JADX WARN: Code duplicated, block: B:119:0x0217  */
    /* JADX WARN: Code duplicated, block: B:125:0x0235  */
    /* JADX WARN: Code duplicated, block: B:128:0x023d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0251  */
    /* JADX WARN: Code duplicated, block: B:132:0x0254  */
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
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Iterative traversal limit reached: limit: 615, visitor: jadx.core.dex.visitors.regions.IfRegionVisitor$RemoveRedundantElseVisitor, blocks count: 123
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:51)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:46)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // kotlinx.serialization.h
    public final void serialize(kotlinx.serialization.encoding.Encoder r26, java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.android.dw.schema.model.v1.c0.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
