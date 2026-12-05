package com.swiggy.app.core.deviceid.lib;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.app.core.deviceid.lib.info.a0;
import com.swiggy.app.core.deviceid.lib.info.c1;
import com.swiggy.app.core.deviceid.lib.info.d2;
import com.swiggy.app.core.deviceid.lib.info.e0;
import com.swiggy.app.core.deviceid.lib.info.e1;
import com.swiggy.app.core.deviceid.lib.info.f2;
import com.swiggy.app.core.deviceid.lib.info.g0;
import com.swiggy.app.core.deviceid.lib.info.g2;
import com.swiggy.app.core.deviceid.lib.info.h0;
import com.swiggy.app.core.deviceid.lib.info.i1;
import com.swiggy.app.core.deviceid.lib.info.i2;
import com.swiggy.app.core.deviceid.lib.info.j0;
import com.swiggy.app.core.deviceid.lib.info.j2;
import com.swiggy.app.core.deviceid.lib.info.k0;
import com.swiggy.app.core.deviceid.lib.info.k1;
import com.swiggy.app.core.deviceid.lib.info.l2;
import com.swiggy.app.core.deviceid.lib.info.m0;
import com.swiggy.app.core.deviceid.lib.info.n0;
import com.swiggy.app.core.deviceid.lib.info.n1;
import com.swiggy.app.core.deviceid.lib.info.o1;
import com.swiggy.app.core.deviceid.lib.info.p;
import com.swiggy.app.core.deviceid.lib.info.p0;
import com.swiggy.app.core.deviceid.lib.info.q0;
import com.swiggy.app.core.deviceid.lib.info.q1;
import com.swiggy.app.core.deviceid.lib.info.r;
import com.swiggy.app.core.deviceid.lib.info.r1;
import com.swiggy.app.core.deviceid.lib.info.t1;
import com.swiggy.app.core.deviceid.lib.info.u1;
import com.swiggy.app.core.deviceid.lib.info.w0;
import com.swiggy.app.core.deviceid.lib.info.w1;
import com.swiggy.app.core.deviceid.lib.info.x1;
import com.swiggy.app.core.deviceid.lib.info.y;
import com.swiggy.app.core.deviceid.lib.info.y0;
import com.swiggy.app.core.deviceid.lib.info.z1;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.v0;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26354a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f26354a = aVar;
        l1 l1Var = new l1("com.swiggy.app.core.deviceid.lib.DeviceId", aVar, 22);
        l1Var.k("timestamp", false);
        l1Var.k("injectedSignals", false);
        l1Var.k("generatedSignals", false);
        l1Var.k("codecInfo", false);
        l1Var.k("batteryInfo", false);
        l1Var.k("cameraInfo", false);
        l1Var.k("cpuInfo", false);
        l1Var.k("devicePersonalizationInfo", false);
        l1Var.k("deviceSecurityInfo", false);
        l1Var.k("fingerPrintSensorInfo", false);
        l1Var.k("gpuInfo", false);
        l1Var.k("inputDevicesInfo", false);
        l1Var.k("locationInfo", false);
        l1Var.k("memoryInfo", false);
        l1Var.k("networkInfo", false);
        l1Var.k("osBuildInfo", false);
        l1Var.k("packageManagerInfo", false);
        l1Var.k("sensorsInfo", false);
        l1Var.k("settingsInfo", false);
        l1Var.k("systemInfo", false);
        l1Var.k("screenInfo", false);
        l1Var.k("fjsSignalsInfo", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = c.w;
        return new KSerializer[]{v0.f88578a, kSerializerArr[1], kSerializerArr[2], y.f26513a, com.swiggy.app.core.deviceid.lib.info.d.f26398a, p.f26465a, e0.f26401a, h0.f26411a, k0.f26436a, n0.f26455a, w0.f26499a, c1.f26396a, i1.f26417a, com.swiggy.app.core.deviceid.lib.info.l1.f26444a, o1.f26462a, r1.f26477a, u1.f26496a, d2.f26400a, g2.f26410a, j2.f26435a, x1.f26512a, q0.f26468a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        int i3;
        p0 p0Var;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = c.w;
        long jG = 0;
        y0 y0Var = null;
        p0 p0Var2 = null;
        com.swiggy.app.core.deviceid.lib.info.v0 v0Var = null;
        e1 e1Var = null;
        i2 i2Var = null;
        z1 z1Var = null;
        l2 l2Var = null;
        int i4 = 0;
        k1 k1Var = null;
        n1 n1Var = null;
        q1 q1Var = null;
        t1 t1Var = null;
        w1 w1Var = null;
        f2 f2Var = null;
        int i5 = 1;
        boolean z = true;
        Map map = null;
        Map map2 = null;
        a0 a0Var = null;
        com.swiggy.app.core.deviceid.lib.info.l lVar = null;
        r rVar = null;
        g0 g0Var = null;
        j0 j0Var = null;
        m0 m0Var = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    i3 = i5;
                    z = false;
                    p0Var2 = p0Var2;
                    y0Var = y0Var;
                    i5 = i3;
                    v0Var = v0Var;
                    break;
                case 0:
                    i3 = i5;
                    jG = aVarB.g(serialDescriptor, 0);
                    i4 |= 1;
                    p0Var2 = p0Var2;
                    y0Var = y0Var;
                    i5 = i3;
                    v0Var = v0Var;
                    break;
                case 1:
                    i3 = i5;
                    map = (Map) aVarB.x(serialDescriptor, i3, kSerializerArr[i5], map);
                    i4 |= 2;
                    map2 = map2;
                    p0Var2 = p0Var2;
                    y0Var = y0Var;
                    i5 = i3;
                    v0Var = v0Var;
                    break;
                case 2:
                    p0Var = p0Var2;
                    map2 = (Map) aVarB.x(serialDescriptor, 2, kSerializerArr[2], map2);
                    i4 |= 4;
                    p0Var2 = p0Var;
                    y0Var = y0Var;
                    v0Var = v0Var;
                    break;
                case 3:
                    p0Var = p0Var2;
                    a0Var = (a0) aVarB.x(serialDescriptor, 3, y.f26513a, a0Var);
                    i4 |= 8;
                    p0Var2 = p0Var;
                    y0Var = y0Var;
                    v0Var = v0Var;
                    break;
                case 4:
                    p0Var = p0Var2;
                    lVar = (com.swiggy.app.core.deviceid.lib.info.l) aVarB.x(serialDescriptor, 4, com.swiggy.app.core.deviceid.lib.info.d.f26398a, lVar);
                    i4 |= 16;
                    p0Var2 = p0Var;
                    y0Var = y0Var;
                    v0Var = v0Var;
                    break;
                case 5:
                    p0Var = p0Var2;
                    rVar = (r) aVarB.x(serialDescriptor, 5, p.f26465a, rVar);
                    i4 |= 32;
                    p0Var2 = p0Var;
                    y0Var = y0Var;
                    v0Var = v0Var;
                    break;
                case 6:
                    p0Var = p0Var2;
                    g0Var = (g0) aVarB.x(serialDescriptor, 6, e0.f26401a, g0Var);
                    i4 |= 64;
                    p0Var2 = p0Var;
                    y0Var = y0Var;
                    v0Var = v0Var;
                    break;
                case 7:
                    p0Var = p0Var2;
                    j0Var = (j0) aVarB.x(serialDescriptor, 7, h0.f26411a, j0Var);
                    i4 |= 128;
                    p0Var2 = p0Var;
                    y0Var = y0Var;
                    v0Var = v0Var;
                    break;
                case 8:
                    p0Var = p0Var2;
                    m0Var = (m0) aVarB.x(serialDescriptor, 8, k0.f26436a, m0Var);
                    i4 |= 256;
                    p0Var2 = p0Var;
                    y0Var = y0Var;
                    v0Var = v0Var;
                    break;
                case 9:
                    v0Var = v0Var;
                    y0Var = y0Var;
                    p0Var2 = (p0) aVarB.x(serialDescriptor, 9, n0.f26455a, p0Var2);
                    i4 |= 512;
                    y0Var = y0Var;
                    v0Var = v0Var;
                    break;
                case 10:
                    v0Var = v0Var;
                    y0Var = (y0) aVarB.x(serialDescriptor, 10, w0.f26499a, y0Var);
                    i4 |= 1024;
                    p0Var2 = p0Var2;
                    v0Var = v0Var;
                    break;
                case 11:
                    y0Var = y0Var;
                    p0Var2 = p0Var2;
                    e1Var = (e1) aVarB.x(serialDescriptor, 11, c1.f26396a, e1Var);
                    i4 |= Barcode.FORMAT_PDF417;
                    p0Var2 = p0Var2;
                    y0Var = y0Var;
                    break;
                case 12:
                    y0Var = y0Var;
                    p0Var2 = p0Var2;
                    k1Var = (k1) aVarB.x(serialDescriptor, 12, i1.f26417a, k1Var);
                    i4 |= 4096;
                    p0Var2 = p0Var2;
                    y0Var = y0Var;
                    break;
                case 13:
                    y0Var = y0Var;
                    p0Var2 = p0Var2;
                    n1Var = (n1) aVarB.x(serialDescriptor, 13, com.swiggy.app.core.deviceid.lib.info.l1.f26444a, n1Var);
                    i4 |= 8192;
                    p0Var2 = p0Var2;
                    y0Var = y0Var;
                    break;
                case 14:
                    y0Var = y0Var;
                    p0Var2 = p0Var2;
                    q1Var = (q1) aVarB.x(serialDescriptor, 14, o1.f26462a, q1Var);
                    i4 |= 16384;
                    p0Var2 = p0Var2;
                    y0Var = y0Var;
                    break;
                case 15:
                    t1Var = (t1) aVarB.x(serialDescriptor, 15, r1.f26477a, t1Var);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i4 |= i2;
                    p0Var2 = p0Var2;
                    y0Var = y0Var;
                    break;
                case 16:
                    w1Var = (w1) aVarB.x(serialDescriptor, 16, u1.f26496a, w1Var);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i4 |= i2;
                    p0Var2 = p0Var2;
                    y0Var = y0Var;
                    break;
                case 17:
                    f2Var = (f2) aVarB.x(serialDescriptor, 17, d2.f26400a, f2Var);
                    i2 = 131072;
                    i4 |= i2;
                    p0Var2 = p0Var2;
                    y0Var = y0Var;
                    break;
                case 18:
                    i2Var = (i2) aVarB.x(serialDescriptor, 18, g2.f26410a, i2Var);
                    i2 = 262144;
                    i4 |= i2;
                    p0Var2 = p0Var2;
                    y0Var = y0Var;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    l2Var = (l2) aVarB.x(serialDescriptor, 19, j2.f26435a, l2Var);
                    i2 = 524288;
                    i4 |= i2;
                    p0Var2 = p0Var2;
                    y0Var = y0Var;
                    break;
                case 20:
                    z1Var = (z1) aVarB.x(serialDescriptor, 20, x1.f26512a, z1Var);
                    i2 = 1048576;
                    i4 |= i2;
                    p0Var2 = p0Var2;
                    y0Var = y0Var;
                    break;
                case 21:
                    v0Var = (com.swiggy.app.core.deviceid.lib.info.v0) aVarB.x(serialDescriptor, 21, q0.f26468a, v0Var);
                    i2 = 2097152;
                    i4 |= i2;
                    p0Var2 = p0Var2;
                    y0Var = y0Var;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        p0 p0Var3 = p0Var2;
        Map map3 = map;
        Map map4 = map2;
        aVarB.c(serialDescriptor);
        j0 j0Var2 = j0Var;
        w1 w1Var2 = w1Var;
        return new c(i4, jG, map3, map4, a0Var, lVar, rVar, g0Var, j0Var2, m0Var, p0Var3, y0Var, e1Var, k1Var, n1Var, q1Var, t1Var, w1Var2, f2Var, i2Var, l2Var, z1Var, v0Var);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        KSerializer[] kSerializerArr = c.w;
        bVarB.F(serialDescriptor, 0, cVar.f26355a);
        bVarB.C(serialDescriptor, 1, kSerializerArr[1], cVar.b);
        bVarB.C(serialDescriptor, 2, kSerializerArr[2], cVar.f26356c);
        bVarB.C(serialDescriptor, 3, y.f26513a, cVar.f26357d);
        bVarB.C(serialDescriptor, 4, com.swiggy.app.core.deviceid.lib.info.d.f26398a, cVar.f26358e);
        bVarB.C(serialDescriptor, 5, p.f26465a, cVar.f26359f);
        bVarB.C(serialDescriptor, 6, e0.f26401a, cVar.f26360g);
        bVarB.C(serialDescriptor, 7, h0.f26411a, cVar.f26361h);
        bVarB.C(serialDescriptor, 8, k0.f26436a, cVar.f26362i);
        bVarB.C(serialDescriptor, 9, n0.f26455a, cVar.f26363j);
        bVarB.C(serialDescriptor, 10, w0.f26499a, cVar.f26364k);
        bVarB.C(serialDescriptor, 11, c1.f26396a, cVar.f26365l);
        bVarB.C(serialDescriptor, 12, i1.f26417a, cVar.f26366m);
        bVarB.C(serialDescriptor, 13, com.swiggy.app.core.deviceid.lib.info.l1.f26444a, cVar.n);
        bVarB.C(serialDescriptor, 14, o1.f26462a, cVar.o);
        bVarB.C(serialDescriptor, 15, r1.f26477a, cVar.p);
        bVarB.C(serialDescriptor, 16, u1.f26496a, cVar.q);
        bVarB.C(serialDescriptor, 17, d2.f26400a, cVar.r);
        bVarB.C(serialDescriptor, 18, g2.f26410a, cVar.s);
        bVarB.C(serialDescriptor, 19, j2.f26435a, cVar.t);
        bVarB.C(serialDescriptor, 20, x1.f26512a, cVar.u);
        bVarB.C(serialDescriptor, 21, q0.f26468a, cVar.v);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
