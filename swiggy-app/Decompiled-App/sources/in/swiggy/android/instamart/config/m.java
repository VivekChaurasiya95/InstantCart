package in.swiggy.android.instamart.config;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f53434a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        m mVar = new m();
        f53434a = mVar;
        l1 l1Var = new l1("in.swiggy.android.instamart.config.ImReelSneakPeekOverlayConfig", mVar, 10);
        l1Var.k("isEnabled", true);
        l1Var.k(ComposeSessionReplayConstants.CSS.HEIGHT, true);
        l1Var.k("color", true);
        l1Var.k("startAlpha", true);
        l1Var.k("midAlpha", true);
        l1Var.k("endAlpha", true);
        l1Var.k("gradientStartLocation", true);
        l1Var.k("midLocation", true);
        l1Var.k("startPoint", true);
        l1Var.k("endPoint", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        x xVar = x.f88583a;
        p pVar = p.f53444a;
        return new KSerializer[]{kotlinx.serialization.internal.h.f88527a, xVar, z1.f88597a, xVar, xVar, xVar, xVar, xVar, pVar, pVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Object obj = null;
        double dC = 0.0d;
        double dC2 = 0.0d;
        double dC3 = 0.0d;
        double dC4 = 0.0d;
        double dC5 = 0.0d;
        double dC6 = 0.0d;
        r rVar = null;
        r rVar2 = null;
        String strM = null;
        int i2 = 0;
        boolean z = false;
        boolean z2 = true;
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
                    dC = aVarB.C(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    strM = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    dC2 = aVarB.C(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    dC3 = aVarB.C(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    dC4 = aVarB.C(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    dC5 = aVarB.C(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                case 7:
                    dC6 = aVarB.C(serialDescriptor, 7);
                    i2 |= 128;
                    break;
                case 8:
                    rVar = (r) aVarB.x(serialDescriptor, 8, p.f53444a, rVar);
                    i2 |= 256;
                    break;
                case 9:
                    rVar2 = (r) aVarB.x(serialDescriptor, 9, p.f53444a, rVar2);
                    i2 |= 512;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new o(i2, z, dC, strM, dC2, dC3, dC4, dC5, dC6, rVar, rVar2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        int i2;
        double d2;
        r rVar;
        r rVar2;
        o oVar = (o) obj;
        oVar.getClass();
        r rVar3 = oVar.f53443j;
        r rVar4 = oVar.f53442i;
        double d3 = oVar.f53441h;
        double d4 = oVar.f53440g;
        double d5 = oVar.f53439f;
        double d6 = oVar.f53438e;
        double d7 = oVar.f53437d;
        String str = oVar.f53436c;
        double d8 = oVar.b;
        boolean z = oVar.f53435a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || !z) {
            bVarB.y(serialDescriptor, 0, z);
        }
        if (!bVarB.o(serialDescriptor)) {
            if (Double.compare(d8, 84.0d) != 0) {
                i2 = 1;
            }
            if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "#000000")) {
                bVarB.z(serialDescriptor, 2, str);
            }
            if (bVarB.o(serialDescriptor) || Double.compare(d7, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
                bVarB.E(serialDescriptor, 3, d7);
            }
            if (bVarB.o(serialDescriptor) || Double.compare(d6, 0.6d) != 0) {
                bVarB.E(serialDescriptor, 4, d6);
            }
            if (bVarB.o(serialDescriptor) || Double.compare(d5, 1.0d) != 0) {
                bVarB.E(serialDescriptor, 5, d5);
            }
            if (bVarB.o(serialDescriptor) || Double.compare(d4, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
                bVarB.E(serialDescriptor, 6, d4);
            }
            if (bVarB.o(serialDescriptor)) {
                d2 = d3;
                if (Double.compare(d2, 0.3d) != 0) {
                }
                if (bVarB.o(serialDescriptor)) {
                    rVar = rVar4;
                    if (!Intrinsics.e(rVar, new r(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        rVar2 = rVar3;
                        if (!Intrinsics.e(rVar2, new r(1.0d))) {
                        }
                        bVarB.c(serialDescriptor);
                    }
                    rVar2 = rVar3;
                    bVarB.C(serialDescriptor, 9, p.f53444a, rVar2);
                    bVarB.c(serialDescriptor);
                }
                rVar = rVar4;
                bVarB.C(serialDescriptor, 8, p.f53444a, rVar);
                if (bVarB.o(serialDescriptor)) {
                    rVar2 = rVar3;
                    if (!Intrinsics.e(rVar2, new r(1.0d))) {
                    }
                    bVarB.c(serialDescriptor);
                }
                rVar2 = rVar3;
                bVarB.C(serialDescriptor, 9, p.f53444a, rVar2);
                bVarB.c(serialDescriptor);
            }
            d2 = d3;
            bVarB.E(serialDescriptor, 7, d2);
            if (bVarB.o(serialDescriptor)) {
                rVar = rVar4;
                if (!Intrinsics.e(rVar, new r(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
                }
                if (bVarB.o(serialDescriptor)) {
                    rVar2 = rVar3;
                    if (!Intrinsics.e(rVar2, new r(1.0d))) {
                    }
                    bVarB.c(serialDescriptor);
                }
                rVar2 = rVar3;
                bVarB.C(serialDescriptor, 9, p.f53444a, rVar2);
                bVarB.c(serialDescriptor);
            }
            rVar = rVar4;
            bVarB.C(serialDescriptor, 8, p.f53444a, rVar);
            if (bVarB.o(serialDescriptor)) {
                rVar2 = rVar3;
                if (!Intrinsics.e(rVar2, new r(1.0d))) {
                }
                bVarB.c(serialDescriptor);
            }
            rVar2 = rVar3;
            bVarB.C(serialDescriptor, 9, p.f53444a, rVar2);
            bVarB.c(serialDescriptor);
        }
        i2 = 1;
        bVarB.E(serialDescriptor, i2, d8);
        if (bVarB.o(serialDescriptor)) {
            bVarB.z(serialDescriptor, 2, str);
        } else {
            bVarB.z(serialDescriptor, 2, str);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.E(serialDescriptor, 3, d7);
        } else {
            bVarB.E(serialDescriptor, 3, d7);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.E(serialDescriptor, 4, d6);
        } else {
            bVarB.E(serialDescriptor, 4, d6);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.E(serialDescriptor, 5, d5);
        } else {
            bVarB.E(serialDescriptor, 5, d5);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.E(serialDescriptor, 6, d4);
        } else {
            bVarB.E(serialDescriptor, 6, d4);
        }
        if (bVarB.o(serialDescriptor)) {
            d2 = d3;
            if (Double.compare(d2, 0.3d) != 0) {
            }
            if (bVarB.o(serialDescriptor)) {
                rVar = rVar4;
                if (!Intrinsics.e(rVar, new r(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
                }
                if (bVarB.o(serialDescriptor)) {
                    rVar2 = rVar3;
                    if (!Intrinsics.e(rVar2, new r(1.0d))) {
                    }
                    bVarB.c(serialDescriptor);
                }
                rVar2 = rVar3;
                bVarB.C(serialDescriptor, 9, p.f53444a, rVar2);
                bVarB.c(serialDescriptor);
            }
            rVar = rVar4;
            bVarB.C(serialDescriptor, 8, p.f53444a, rVar);
            if (bVarB.o(serialDescriptor)) {
                rVar2 = rVar3;
                if (!Intrinsics.e(rVar2, new r(1.0d))) {
                }
                bVarB.c(serialDescriptor);
            }
            rVar2 = rVar3;
            bVarB.C(serialDescriptor, 9, p.f53444a, rVar2);
            bVarB.c(serialDescriptor);
        }
        d2 = d3;
        bVarB.E(serialDescriptor, 7, d2);
        if (bVarB.o(serialDescriptor)) {
            rVar = rVar4;
            if (!Intrinsics.e(rVar, new r(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            }
            if (bVarB.o(serialDescriptor)) {
                rVar2 = rVar3;
                if (!Intrinsics.e(rVar2, new r(1.0d))) {
                }
                bVarB.c(serialDescriptor);
            }
            rVar2 = rVar3;
            bVarB.C(serialDescriptor, 9, p.f53444a, rVar2);
            bVarB.c(serialDescriptor);
        }
        rVar = rVar4;
        bVarB.C(serialDescriptor, 8, p.f53444a, rVar);
        if (bVarB.o(serialDescriptor)) {
            rVar2 = rVar3;
            if (!Intrinsics.e(rVar2, new r(1.0d))) {
            }
            bVarB.c(serialDescriptor);
        }
        rVar2 = rVar3;
        bVarB.C(serialDescriptor, 9, p.f53444a, rVar2);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
