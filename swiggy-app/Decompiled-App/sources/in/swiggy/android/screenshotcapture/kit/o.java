package in.swiggy.android.screenshotcapture.kit;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f63361a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        o oVar = new o();
        f63361a = oVar;
        l1 l1Var = new l1("in.swiggy.android.screenshotcapture.kit.ScreenshotMetadata", oVar, 19);
        l1Var.k("screenshot_id", false);
        l1Var.k("captured_at_ms", false);
        l1Var.k("screen_name", false);
        l1Var.k("trigger", false);
        l1Var.k("device_id", false);
        l1Var.k("session_id", false);
        l1Var.k("device_model", false);
        l1Var.k("device_manufacturer", false);
        l1Var.k("os_version", false);
        l1Var.k("api_level", false);
        l1Var.k("app_version_name", false);
        l1Var.k("app_version_code", false);
        l1Var.k("network_type", false);
        l1Var.k("width_px", false);
        l1Var.k("height_px", false);
        l1Var.k("density_dpi", false);
        l1Var.k("extras", false);
        l1Var.k("xp_config", true);
        l1Var.k("extra_params", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = q.t;
        z1 z1Var = z1.f88597a;
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{z1Var, v0.f88578a, z1Var, lazyArr[3].getF87262a(), z1Var, z1Var, z1Var, z1Var, z1Var, o0Var, z1Var, o0Var, z1Var, o0Var, o0Var, o0Var, lazyArr[16].getF87262a(), w.f63381a, lazyArr[18].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = q.t;
        long jG = 0;
        Map map = null;
        boolean z = true;
        Map map2 = null;
        y yVar = null;
        int i3 = 0;
        String strM = null;
        String strM2 = null;
        CaptureTrigger captureTrigger = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        int iK = 0;
        String strM8 = null;
        int iK2 = 0;
        String strM9 = null;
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
                    captureTrigger = (CaptureTrigger) aVarB.x(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), captureTrigger);
                    i3 |= 8;
                    continue;
                case 4:
                    strM3 = aVarB.m(serialDescriptor, 4);
                    i3 |= 16;
                    continue;
                case 5:
                    strM4 = aVarB.m(serialDescriptor, 5);
                    i3 |= 32;
                    continue;
                case 6:
                    strM5 = aVarB.m(serialDescriptor, 6);
                    i3 |= 64;
                    continue;
                case 7:
                    strM6 = aVarB.m(serialDescriptor, 7);
                    i3 |= 128;
                    continue;
                case 8:
                    strM7 = aVarB.m(serialDescriptor, 8);
                    i3 |= 256;
                    continue;
                case 9:
                    iK = aVarB.k(serialDescriptor, 9);
                    i3 |= 512;
                    continue;
                case 10:
                    strM8 = aVarB.m(serialDescriptor, 10);
                    i3 |= 1024;
                    continue;
                case 11:
                    iK2 = aVarB.k(serialDescriptor, 11);
                    i3 |= Barcode.FORMAT_PDF417;
                    continue;
                case 12:
                    strM9 = aVarB.m(serialDescriptor, 12);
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
        return new q(i3, strM, jG, strM2, captureTrigger, strM3, strM4, strM5, strM6, strM7, iK, strM8, iK2, strM9, iK3, iK4, iK5, map2, yVar, map);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        q qVar = (q) obj;
        qVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = q.t;
        String str = qVar.f63362a;
        Map map = qVar.s;
        y yVar = qVar.r;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.F(serialDescriptor, 1, qVar.b);
        bVarB.z(serialDescriptor, 2, qVar.f63363c);
        bVarB.C(serialDescriptor, 3, (kotlinx.serialization.h) lazyArr[3].getF87262a(), qVar.f63364d);
        bVarB.z(serialDescriptor, 4, qVar.f63365e);
        bVarB.z(serialDescriptor, 5, qVar.f63366f);
        bVarB.z(serialDescriptor, 6, qVar.f63367g);
        bVarB.z(serialDescriptor, 7, qVar.f63368h);
        bVarB.z(serialDescriptor, 8, qVar.f63369i);
        bVarB.u(9, qVar.f63370j, serialDescriptor);
        bVarB.z(serialDescriptor, 10, qVar.f63371k);
        bVarB.u(11, qVar.f63372l, serialDescriptor);
        bVarB.z(serialDescriptor, 12, qVar.f63373m);
        bVarB.u(13, qVar.n, serialDescriptor);
        bVarB.u(14, qVar.o, serialDescriptor);
        bVarB.u(15, qVar.p, serialDescriptor);
        bVarB.C(serialDescriptor, 16, (kotlinx.serialization.h) lazyArr[16].getF87262a(), qVar.q);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(yVar, new y(false, 0))) {
            bVarB.C(serialDescriptor, 17, w.f63381a, yVar);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(map, p0.c())) {
            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map);
        }
        bVarB.c(serialDescriptor);
    }
}
