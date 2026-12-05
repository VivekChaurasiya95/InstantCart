package in.swiggy.android.mndutils.datamodel;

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
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f57117a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f57117a = aVar;
        l1 l1Var = new l1("in.swiggy.android.mndutils.datamodel.InstamartToolTipUrls", aVar, 8);
        l1Var.k(in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.HANDPICKED_XP_KEY, false);
        l1Var.k("gourmet", false);
        l1Var.k("maxsaverr", false);
        l1Var.k("instarush", false);
        l1Var.k("re_x_preselect_awareness", true);
        l1Var.k("re_x_preselect_interaction", true);
        l1Var.k("switch_background", true);
        l1Var.k("switch_logo", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var};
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
        String strM8 = null;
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
                case 7:
                    strM8 = aVarB.m(serialDescriptor, 7);
                    i2 |= 128;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new InstamartToolTipUrls(i2, strM, strM2, strM3, strM4, strM5, strM6, strM7, strM8);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        InstamartToolTipUrls instamartToolTipUrls = (InstamartToolTipUrls) obj;
        instamartToolTipUrls.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        String str = instamartToolTipUrls.f57095a;
        String str2 = instamartToolTipUrls.f57101h;
        String str3 = instamartToolTipUrls.f57100g;
        String str4 = instamartToolTipUrls.f57099f;
        String str5 = instamartToolTipUrls.f57098e;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, instamartToolTipUrls.b);
        bVarB.z(serialDescriptor, 2, instamartToolTipUrls.f57096c);
        bVarB.z(serialDescriptor, 3, instamartToolTipUrls.f57097d);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str5, "")) {
            bVarB.z(serialDescriptor, 4, str5);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str4, "")) {
            bVarB.z(serialDescriptor, 5, str4);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str3, "")) {
            bVarB.z(serialDescriptor, 6, str3);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str2, "")) {
            bVarB.z(serialDescriptor, 7, str2);
        }
        bVarB.c(serialDescriptor);
    }
}
