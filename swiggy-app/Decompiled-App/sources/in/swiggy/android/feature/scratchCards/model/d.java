package in.swiggy.android.feature.scratchCards.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f50083a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        d dVar = new d();
        f50083a = dVar;
        l1 l1Var = new l1("in.swiggy.android.feature.scratchCards.model.ScratchCardConfig", dVar, 8);
        l1Var.k("overlayV1UnscratchedBackground", true);
        l1Var.k("overlayV1BetterLuckNextTimeAsset", true);
        l1Var.k("overlayV1FtueLottieURL", true);
        l1Var.k("overlayV2UnscratchedBackgroundAsset", true);
        l1Var.k("overlayV2BackgroundAsset", true);
        l1Var.k("overlayV1AlternativeBackground", true);
        l1Var.k("overlayV1AlternativeBetterLuck", true);
        l1Var.k("overlayV2TiltConfig", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, a.f50071a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Object obj = null;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        c cVar = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    strM3 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    strM4 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    strM5 = aVarB.m(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    strM6 = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    strM7 = aVarB.m(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                case 7:
                    cVar = (c) aVarB.x(serialDescriptor, 7, a.f50071a, cVar);
                    i2 |= 128;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new f(i2, strM, strM2, strM3, strM4, strM5, strM6, strM7, cVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        c cVar = fVar.f50090h;
        String str = fVar.f50089g;
        String str2 = fVar.f50088f;
        String str3 = fVar.f50087e;
        String str4 = fVar.f50086d;
        String str5 = fVar.f50085c;
        String str6 = fVar.b;
        String str7 = fVar.f50084a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str7, "android/static-assets/images/scratch-card/wrapper-scratch-card-v2.png")) {
            bVarB.z(serialDescriptor, 0, str7);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str6, "android/static-assets/images/scratch-card/scratch-better-luck-white.png")) {
            bVarB.z(serialDescriptor, 1, str6);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str5, "https://media-assets.swiggy.com/android/static-assets/others/pink_scratch_card_ftue.lottie")) {
            bVarB.z(serialDescriptor, 2, str5);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str4, "android/static-assets/images/scratch-card/scratch-bg-overlay-v2-4.png")) {
            bVarB.z(serialDescriptor, 3, str4);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str3, "android/static-assets/images/scratch-card/scratch-bg-overlay-inside-v2-3.png")) {
            bVarB.z(serialDescriptor, 4, str3);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, "android/static-assets/images/scratch-card/scratch-bg-overlay-inside-v1.png")) {
            bVarB.z(serialDescriptor, 5, str2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "android/static-assets/images/scratch-card/scratch-better-luck-blue.png")) {
            bVarB.z(serialDescriptor, 6, str);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(cVar, new c())) {
            bVarB.C(serialDescriptor, 7, a.f50071a, cVar);
        }
        bVarB.c(serialDescriptor);
    }
}
