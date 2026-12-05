package in.swiggy.android.screenshotcapture.internal.store;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.screenshotcapture.kit.w;
import in.swiggy.android.screenshotcapture.kit.y;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f63207a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        f fVar = new f();
        f63207a = fVar;
        l1 l1Var = new l1("in.swiggy.android.screenshotcapture.internal.store.ScreenshotMetadataPayload", fVar, 19);
        l1Var.k("screenshot_id", true);
        l1Var.k("captured_at_ms", true);
        l1Var.k("screen_name", true);
        l1Var.k("trigger", true);
        l1Var.k("device_id", true);
        l1Var.k("session_id", true);
        l1Var.k("device_model", true);
        l1Var.k("device_manufacturer", true);
        l1Var.k("os_version", true);
        l1Var.k("api_level", true);
        l1Var.k("app_version_name", true);
        l1Var.k("app_version_code", true);
        l1Var.k("network_type", true);
        l1Var.k("width_px", true);
        l1Var.k("height_px", true);
        l1Var.k("density_dpi", true);
        l1Var.k("extras", true);
        l1Var.k("xp_config", true);
        l1Var.k("extra_params", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = h.t;
        z1 z1Var = z1.f88597a;
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{z1Var, v0.f88578a, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, o0Var, z1Var, o0Var, z1Var, o0Var, o0Var, o0Var, lazyArr[16].getF87262a(), w.f63381a, lazyArr[18].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = h.t;
        long jG = 0;
        Map map = null;
        boolean z = true;
        Map map2 = null;
        y yVar = null;
        int i3 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        int iK = 0;
        String strM9 = null;
        int iK2 = 0;
        String strM10 = null;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i3 |= 1;
                    continue;
                case 1:
                    jG = aVarB.g(serialDescriptor, 1);
                    i3 |= 2;
                    continue;
                case 2:
                    strM2 = aVarB.m(serialDescriptor, 2);
                    i3 |= 4;
                    continue;
                case 3:
                    strM3 = aVarB.m(serialDescriptor, 3);
                    i3 |= 8;
                    continue;
                case 4:
                    strM4 = aVarB.m(serialDescriptor, 4);
                    i3 |= 16;
                    continue;
                case 5:
                    strM5 = aVarB.m(serialDescriptor, 5);
                    i3 |= 32;
                    continue;
                case 6:
                    strM6 = aVarB.m(serialDescriptor, 6);
                    i3 |= 64;
                    continue;
                case 7:
                    strM7 = aVarB.m(serialDescriptor, 7);
                    i3 |= 128;
                    continue;
                case 8:
                    strM8 = aVarB.m(serialDescriptor, 8);
                    i3 |= 256;
                    continue;
                case 9:
                    iK = aVarB.k(serialDescriptor, 9);
                    i3 |= 512;
                    continue;
                case 10:
                    strM9 = aVarB.m(serialDescriptor, 10);
                    i3 |= 1024;
                    continue;
                case 11:
                    iK2 = aVarB.k(serialDescriptor, 11);
                    i3 |= Barcode.FORMAT_PDF417;
                    continue;
                case 12:
                    strM10 = aVarB.m(serialDescriptor, 12);
                    i3 |= 4096;
                    continue;
                case 13:
                    iK3 = aVarB.k(serialDescriptor, 13);
                    i3 |= 8192;
                    continue;
                case 14:
                    iK4 = aVarB.k(serialDescriptor, 14);
                    i3 |= 16384;
                    continue;
                case 15:
                    iK5 = aVarB.k(serialDescriptor, 15);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    break;
                case 16:
                    map2 = (Map) aVarB.x(serialDescriptor, 16, (kotlinx.serialization.b) lazyArr[16].getF87262a(), map2);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    break;
                case 17:
                    yVar = (y) aVarB.x(serialDescriptor, 17, w.f63381a, yVar);
                    i2 = 131072;
                    break;
                case 18:
                    map = (Map) aVarB.x(serialDescriptor, 18, (kotlinx.serialization.b) lazyArr[18].getF87262a(), map);
                    i2 = 262144;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
            i3 |= i2;
        }
        aVarB.c(serialDescriptor);
        return new h(i3, strM, jG, strM2, strM3, strM4, strM5, strM6, strM7, strM8, iK, strM9, iK2, strM10, iK3, iK4, iK5, map2, yVar, map);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0183  */
    /* JADX WARN: Code duplicated, block: B:102:0x0186  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:82:0x0134  */
    /* JADX WARN: Code duplicated, block: B:87:0x0144  */
    /* JADX WARN: Code duplicated, block: B:92:0x0154  */
    /* JADX WARN: Code duplicated, block: B:95:0x0161  */
    /* JADX WARN: Code duplicated, block: B:96:0x0164  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        String str;
        Map map;
        y yVar;
        Map map2;
        h hVar = (h) obj;
        hVar.getClass();
        Map map3 = hVar.s;
        y yVar2 = hVar.r;
        Map map4 = hVar.q;
        int i2 = hVar.p;
        int i3 = hVar.o;
        int i4 = hVar.n;
        String str2 = hVar.f63219m;
        int i5 = hVar.f63218l;
        String str3 = hVar.f63217k;
        int i6 = hVar.f63216j;
        String str4 = hVar.f63215i;
        String str5 = hVar.f63214h;
        String str6 = hVar.f63213g;
        String str7 = hVar.f63212f;
        String str8 = hVar.f63211e;
        String str9 = hVar.f63210d;
        String str10 = hVar.f63209c;
        long j2 = hVar.b;
        String str11 = hVar.f63208a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = h.t;
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str11, "")) {
            bVarB.z(serialDescriptor, 0, str11);
        }
        if (bVarB.o(serialDescriptor) || j2 != 0) {
            bVarB.F(serialDescriptor, 1, j2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str10, "")) {
            bVarB.z(serialDescriptor, 2, str10);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str9, "MANUAL")) {
            bVarB.z(serialDescriptor, 3, str9);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str8, "")) {
            bVarB.z(serialDescriptor, 4, str8);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str7, "")) {
            bVarB.z(serialDescriptor, 5, str7);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str6, "")) {
            bVarB.z(serialDescriptor, 6, str6);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str5, "")) {
            bVarB.z(serialDescriptor, 7, str5);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str4, "")) {
            bVarB.z(serialDescriptor, 8, str4);
        }
        if (bVarB.o(serialDescriptor) || i6 != 0) {
            bVarB.u(9, i6, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str3, "")) {
            bVarB.z(serialDescriptor, 10, str3);
        }
        if (bVarB.o(serialDescriptor) || i5 != 0) {
            bVarB.u(11, i5, serialDescriptor);
        }
        if (!bVarB.o(serialDescriptor)) {
            str = str2;
            if (!Intrinsics.e(str, "")) {
            }
            if (bVarB.o(serialDescriptor) || i4 != 0) {
                bVarB.u(13, i4, serialDescriptor);
            }
            if (bVarB.o(serialDescriptor) || i3 != 0) {
                bVarB.u(14, i3, serialDescriptor);
            }
            if (bVarB.o(serialDescriptor) || i2 != 0) {
                bVarB.u(15, i2, serialDescriptor);
            }
            if (bVarB.o(serialDescriptor)) {
                map = map4;
                if (!Intrinsics.e(map, p0.c())) {
                }
                if (bVarB.o(serialDescriptor)) {
                    yVar = yVar2;
                    if (!Intrinsics.e(yVar, new y(false, 0))) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        map2 = map3;
                        if (!Intrinsics.e(map2, p0.c())) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    map2 = map3;
                    bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map2);
                    bVarB.c(serialDescriptor);
                }
                yVar = yVar2;
                bVarB.C(serialDescriptor, 17, w.f63381a, yVar);
                if (bVarB.o(serialDescriptor)) {
                    map2 = map3;
                    if (!Intrinsics.e(map2, p0.c())) {
                    }
                    bVarB.c(serialDescriptor);
                }
                map2 = map3;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map2);
                bVarB.c(serialDescriptor);
            }
            map = map4;
            bVarB.C(serialDescriptor, 16, (kotlinx.serialization.h) lazyArr[16].getF87262a(), map);
            if (bVarB.o(serialDescriptor)) {
                yVar = yVar2;
                if (!Intrinsics.e(yVar, new y(false, 0))) {
                }
                if (bVarB.o(serialDescriptor)) {
                    map2 = map3;
                    if (!Intrinsics.e(map2, p0.c())) {
                    }
                    bVarB.c(serialDescriptor);
                }
                map2 = map3;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map2);
                bVarB.c(serialDescriptor);
            }
            yVar = yVar2;
            bVarB.C(serialDescriptor, 17, w.f63381a, yVar);
            if (bVarB.o(serialDescriptor)) {
                map2 = map3;
                if (!Intrinsics.e(map2, p0.c())) {
                }
                bVarB.c(serialDescriptor);
            }
            map2 = map3;
            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map2);
            bVarB.c(serialDescriptor);
        }
        str = str2;
        bVarB.z(serialDescriptor, 12, str);
        if (bVarB.o(serialDescriptor)) {
            bVarB.u(13, i4, serialDescriptor);
        } else {
            bVarB.u(13, i4, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.u(14, i3, serialDescriptor);
        } else {
            bVarB.u(14, i3, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.u(15, i2, serialDescriptor);
        } else {
            bVarB.u(15, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor)) {
            map = map4;
            if (!Intrinsics.e(map, p0.c())) {
            }
            if (bVarB.o(serialDescriptor)) {
                yVar = yVar2;
                if (!Intrinsics.e(yVar, new y(false, 0))) {
                }
                if (bVarB.o(serialDescriptor)) {
                    map2 = map3;
                    if (!Intrinsics.e(map2, p0.c())) {
                    }
                    bVarB.c(serialDescriptor);
                }
                map2 = map3;
                bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map2);
                bVarB.c(serialDescriptor);
            }
            yVar = yVar2;
            bVarB.C(serialDescriptor, 17, w.f63381a, yVar);
            if (bVarB.o(serialDescriptor)) {
                map2 = map3;
                if (!Intrinsics.e(map2, p0.c())) {
                }
                bVarB.c(serialDescriptor);
            }
            map2 = map3;
            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map2);
            bVarB.c(serialDescriptor);
        }
        map = map4;
        bVarB.C(serialDescriptor, 16, (kotlinx.serialization.h) lazyArr[16].getF87262a(), map);
        if (bVarB.o(serialDescriptor)) {
            yVar = yVar2;
            if (!Intrinsics.e(yVar, new y(false, 0))) {
            }
            if (bVarB.o(serialDescriptor)) {
                map2 = map3;
                if (!Intrinsics.e(map2, p0.c())) {
                }
                bVarB.c(serialDescriptor);
            }
            map2 = map3;
            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map2);
            bVarB.c(serialDescriptor);
        }
        yVar = yVar2;
        bVarB.C(serialDescriptor, 17, w.f63381a, yVar);
        if (bVarB.o(serialDescriptor)) {
            map2 = map3;
            if (!Intrinsics.e(map2, p0.c())) {
            }
            bVarB.c(serialDescriptor);
        }
        map2 = map3;
        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map2);
        bVarB.c(serialDescriptor);
    }
}
