package in.swiggy.android.instamart.config;

import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f53421a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        j jVar = new j();
        f53421a = jVar;
        l1 l1Var = new l1("in.swiggy.android.instamart.config.ImReelSneakPeekConfig", jVar, 12);
        l1Var.k("isEnabled", true);
        l1Var.k("maxPerSession", true);
        l1Var.k("maxPerUserLifetime", true);
        l1Var.k("triggerMode", true);
        l1Var.k("minTriggerDelay", true);
        l1Var.k("thresholdPercentage", true);
        l1Var.k("upAnimationDuration", true);
        l1Var.k("holdDuration", true);
        l1Var.k("downAnimationDuration", true);
        l1Var.k("offset", true);
        l1Var.k("labelText", true);
        l1Var.k("overlay", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = l.f53422m;
        o0 o0Var = o0.f88561a;
        x xVar = x.f88583a;
        return new KSerializer[]{kotlinx.serialization.internal.h.f88527a, o0Var, o0Var, lazyArr[3].getF87262a(), xVar, xVar, xVar, xVar, xVar, xVar, z1.f88597a, m.f53434a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = l.f53422m;
        Object obj = null;
        int i2 = 0;
        boolean z = false;
        int iK = 0;
        int iK2 = 0;
        ImReelSneakPeekTriggerMode imReelSneakPeekTriggerMode = null;
        String strM = null;
        double dC = 0.0d;
        double dC2 = 0.0d;
        double dC3 = 0.0d;
        double dC4 = 0.0d;
        double dC5 = 0.0d;
        double dC6 = 0.0d;
        boolean z2 = true;
        o oVar = null;
        while (z2) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z2 = false;
                    continue;
                case 0:
                    z = aVarB.z(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    iK = aVarB.k(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    iK2 = aVarB.k(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    imReelSneakPeekTriggerMode = (ImReelSneakPeekTriggerMode) aVarB.x(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), imReelSneakPeekTriggerMode);
                    i2 |= 8;
                    break;
                case 4:
                    dC = aVarB.C(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    dC2 = aVarB.C(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    dC3 = aVarB.C(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                case 7:
                    dC4 = aVarB.C(serialDescriptor, 7);
                    i2 |= 128;
                    break;
                case 8:
                    dC5 = aVarB.C(serialDescriptor, 8);
                    i2 |= 256;
                    break;
                case 9:
                    dC6 = aVarB.C(serialDescriptor, 9);
                    i2 |= 512;
                    break;
                case 10:
                    strM = aVarB.m(serialDescriptor, 10);
                    i2 |= 1024;
                    break;
                case 11:
                    oVar = (o) aVarB.x(serialDescriptor, 11, m.f53434a, oVar);
                    i2 |= Barcode.FORMAT_PDF417;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new l(i2, z, iK, iK2, imReelSneakPeekTriggerMode, dC, dC2, dC3, dC4, dC5, dC6, strM, oVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:69:0x0110  */
    /* JADX WARN: Code duplicated, block: B:70:0x0113  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        double d2;
        double d3;
        String str;
        o oVar;
        l lVar = (l) obj;
        lVar.getClass();
        o oVar2 = lVar.f53433l;
        String str2 = lVar.f53432k;
        double d4 = lVar.f53431j;
        double d5 = lVar.f53430i;
        double d6 = lVar.f53429h;
        double d7 = lVar.f53428g;
        double d8 = lVar.f53427f;
        double d9 = lVar.f53426e;
        ImReelSneakPeekTriggerMode imReelSneakPeekTriggerMode = lVar.f53425d;
        int i2 = lVar.f53424c;
        int i3 = lVar.b;
        boolean z = lVar.f53423a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = l.f53422m;
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 0, z);
        }
        if (bVarB.o(serialDescriptor) || i3 != 1) {
            bVarB.u(1, i3, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || i2 != 2) {
            bVarB.u(2, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || imReelSneakPeekTriggerMode != ImReelSneakPeekTriggerMode.THRESHOLD_PERCENTAGE) {
            bVarB.C(serialDescriptor, 3, (kotlinx.serialization.h) lazyArr[3].getF87262a(), imReelSneakPeekTriggerMode);
        }
        if (bVarB.o(serialDescriptor) || Double.compare(d9, 2.0d) != 0) {
            bVarB.E(serialDescriptor, 4, d9);
        }
        if (bVarB.o(serialDescriptor) || Double.compare(d8, 0.25d) != 0) {
            bVarB.E(serialDescriptor, 5, d8);
        }
        if (bVarB.o(serialDescriptor) || Double.compare(d7, 0.5d) != 0) {
            bVarB.E(serialDescriptor, 6, d7);
        }
        if (bVarB.o(serialDescriptor) || Double.compare(d6, 3.0d) != 0) {
            bVarB.E(serialDescriptor, 7, d6);
        }
        if (!bVarB.o(serialDescriptor)) {
            d2 = d5;
            if (Double.compare(d2, 0.3d) != 0) {
            }
            if (bVarB.o(serialDescriptor)) {
                d3 = d4;
                if (Double.compare(d3, 84.0d) != 0) {
                }
                if (bVarB.o(serialDescriptor)) {
                    str = str2;
                    if (!Intrinsics.e(str, "Swipe up to see more")) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        oVar = oVar2;
                        if (!Intrinsics.e(oVar, new o())) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    oVar = oVar2;
                    bVarB.C(serialDescriptor, 11, m.f53434a, oVar);
                    bVarB.c(serialDescriptor);
                }
                str = str2;
                bVarB.z(serialDescriptor, 10, str);
                if (bVarB.o(serialDescriptor)) {
                    oVar = oVar2;
                    if (!Intrinsics.e(oVar, new o())) {
                    }
                    bVarB.c(serialDescriptor);
                }
                oVar = oVar2;
                bVarB.C(serialDescriptor, 11, m.f53434a, oVar);
                bVarB.c(serialDescriptor);
            }
            d3 = d4;
            bVarB.E(serialDescriptor, 9, d3);
            if (bVarB.o(serialDescriptor)) {
                str = str2;
                if (!Intrinsics.e(str, "Swipe up to see more")) {
                }
                if (bVarB.o(serialDescriptor)) {
                    oVar = oVar2;
                    if (!Intrinsics.e(oVar, new o())) {
                    }
                    bVarB.c(serialDescriptor);
                }
                oVar = oVar2;
                bVarB.C(serialDescriptor, 11, m.f53434a, oVar);
                bVarB.c(serialDescriptor);
            }
            str = str2;
            bVarB.z(serialDescriptor, 10, str);
            if (bVarB.o(serialDescriptor)) {
                oVar = oVar2;
                if (!Intrinsics.e(oVar, new o())) {
                }
                bVarB.c(serialDescriptor);
            }
            oVar = oVar2;
            bVarB.C(serialDescriptor, 11, m.f53434a, oVar);
            bVarB.c(serialDescriptor);
        }
        d2 = d5;
        bVarB.E(serialDescriptor, 8, d2);
        if (bVarB.o(serialDescriptor)) {
            d3 = d4;
            if (Double.compare(d3, 84.0d) != 0) {
            }
            if (bVarB.o(serialDescriptor)) {
                str = str2;
                if (!Intrinsics.e(str, "Swipe up to see more")) {
                }
                if (bVarB.o(serialDescriptor)) {
                    oVar = oVar2;
                    if (!Intrinsics.e(oVar, new o())) {
                    }
                    bVarB.c(serialDescriptor);
                }
                oVar = oVar2;
                bVarB.C(serialDescriptor, 11, m.f53434a, oVar);
                bVarB.c(serialDescriptor);
            }
            str = str2;
            bVarB.z(serialDescriptor, 10, str);
            if (bVarB.o(serialDescriptor)) {
                oVar = oVar2;
                if (!Intrinsics.e(oVar, new o())) {
                }
                bVarB.c(serialDescriptor);
            }
            oVar = oVar2;
            bVarB.C(serialDescriptor, 11, m.f53434a, oVar);
            bVarB.c(serialDescriptor);
        }
        d3 = d4;
        bVarB.E(serialDescriptor, 9, d3);
        if (bVarB.o(serialDescriptor)) {
            str = str2;
            if (!Intrinsics.e(str, "Swipe up to see more")) {
            }
            if (bVarB.o(serialDescriptor)) {
                oVar = oVar2;
                if (!Intrinsics.e(oVar, new o())) {
                }
                bVarB.c(serialDescriptor);
            }
            oVar = oVar2;
            bVarB.C(serialDescriptor, 11, m.f53434a, oVar);
            bVarB.c(serialDescriptor);
        }
        str = str2;
        bVarB.z(serialDescriptor, 10, str);
        if (bVarB.o(serialDescriptor)) {
            oVar = oVar2;
            if (!Intrinsics.e(oVar, new o())) {
            }
            bVarB.c(serialDescriptor);
        }
        oVar = oVar2;
        bVarB.C(serialDescriptor, 11, m.f53434a, oVar);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
