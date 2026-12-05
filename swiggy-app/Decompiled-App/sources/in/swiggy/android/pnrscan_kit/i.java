package in.swiggy.android.pnrscan_kit;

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
public final /* synthetic */ class i implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f62235a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        i iVar = new i();
        f62235a = iVar;
        l1 l1Var = new l1("in.swiggy.android.pnrscan_kit.PnrScanAssets", iVar, 7);
        l1Var.k("loaderLottie", true);
        l1Var.k("imTooLarge", true);
        l1Var.k("imNoPermission", true);
        l1Var.k("imUploadFailure", true);
        l1Var.k("imMultiplePnrs", true);
        l1Var.k("imCouldntDetect", true);
        l1Var.k("imSomethingWentWrong", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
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
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new k(i2, strM, strM2, strM3, strM4, strM5, strM6, strM7);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        k kVar = (k) obj;
        kVar.getClass();
        String str = kVar.f62241g;
        String str2 = kVar.f62240f;
        String str3 = kVar.f62239e;
        String str4 = kVar.f62238d;
        String str5 = kVar.f62237c;
        String str6 = kVar.b;
        String str7 = kVar.f62236a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str7, "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/irctc%20ticket%20scanner.lottie")) {
            bVarB.z(serialDescriptor, 0, str7);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str6, "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%201.png")) {
            bVarB.z(serialDescriptor, 1, str6);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str5, "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%202.png")) {
            bVarB.z(serialDescriptor, 2, str5);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str4, "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%203.png")) {
            bVarB.z(serialDescriptor, 3, str4);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str3, "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%204.png")) {
            bVarB.z(serialDescriptor, 4, str3);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%205.png")) {
            bVarB.z(serialDescriptor, 5, str2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "https://media-assets.swiggy.com/Irctc_Food%20on%20Train/OCR/Error%20State%206.png")) {
            bVarB.z(serialDescriptor, 6, str);
        }
        bVarB.c(serialDescriptor);
    }
}
