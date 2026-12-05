package in.swiggy.android.menupage.lpg;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f56310a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b bVar = new b();
        f56310a = bVar;
        l1 l1Var = new l1("in.swiggy.android.menupage.lpg.LpgReinforcementConfig", bVar, 7);
        l1Var.k("lottie_url", true);
        l1Var.k("lottie_url_for_small_dimension", true);
        l1Var.k("duration", true);
        l1Var.k("resetIdentifier", true);
        l1Var.k("animation_duration_ms", true);
        l1Var.k("scroll_settle_delay_ms", true);
        l1Var.k("crouton_delay_ms", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        v0 v0Var = v0.f88578a;
        return new KSerializer[]{z1Var, z1Var, o0.f88561a, z1Var, v0Var, v0Var, v0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        int i2 = 0;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        long jG = 0;
        long jG2 = 0;
        long jG3 = 0;
        boolean z = true;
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
                    iK = aVarB.k(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    strM3 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    jG = aVarB.g(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    jG2 = aVarB.g(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    jG3 = aVarB.g(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new d(i2, strM, strM2, iK, strM3, jG, jG2, jG3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        long j2 = dVar.f56316g;
        long j3 = dVar.f56315f;
        long j4 = dVar.f56314e;
        String str = dVar.f56313d;
        int i2 = dVar.f56312c;
        String str2 = dVar.b;
        String str3 = dVar.f56311a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str3, "https://toing-media-assets.swiggy.com/Toing%20Vs%20Other%20apps/aniamtion/for-s23%20(1).lottie")) {
            bVarB.z(serialDescriptor, 0, str3);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, "https://toing-media-assets.swiggy.com/Toing%20Vs%20Other%20apps/aniamtion/LPGLOTTIEF22.lottie")) {
            bVarB.z(serialDescriptor, 1, str2);
        }
        if (bVarB.o(serialDescriptor) || i2 != 1) {
            bVarB.u(2, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "v1")) {
            bVarB.z(serialDescriptor, 3, str);
        }
        if (bVarB.o(serialDescriptor) || j4 != 5000) {
            bVarB.F(serialDescriptor, 4, j4);
        }
        if (bVarB.o(serialDescriptor) || j3 != 300) {
            bVarB.F(serialDescriptor, 5, j3);
        }
        if (bVarB.o(serialDescriptor) || j2 != 700) {
            bVarB.F(serialDescriptor, 6, j2);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
