package in.swiggy.android.imCart.data;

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
public final /* synthetic */ class m implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f52285a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        m mVar = new m();
        f52285a = mVar;
        l1 l1Var = new l1("in.swiggy.android.imCart.data.RecipientDetails", mVar, 9);
        l1Var.k("recipientNumber", true);
        l1Var.k("senderNumber", true);
        l1Var.k("message", true);
        l1Var.k("themeId", true);
        l1Var.k("recipientName", true);
        l1Var.k("senderName", true);
        l1Var.k("recipientType", true);
        l1Var.k("imageUrl", true);
        l1Var.k("brandLogo", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var};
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
        String strM9 = null;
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
                case 8:
                    strM9 = aVarB.m(serialDescriptor, 8);
                    i2 |= 256;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new o(i2, strM, strM2, strM3, strM4, strM5, strM6, strM7, strM8, strM9);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        String str = oVar.f52323i;
        String str2 = oVar.f52322h;
        String str3 = oVar.f52321g;
        String str4 = oVar.f52320f;
        String str5 = oVar.f52319e;
        String str6 = oVar.f52318d;
        String str7 = oVar.f52317c;
        String str8 = oVar.b;
        String str9 = oVar.f52316a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str9, "")) {
            bVarB.z(serialDescriptor, 0, str9);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str8, "")) {
            bVarB.z(serialDescriptor, 1, str8);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str7, "")) {
            bVarB.z(serialDescriptor, 2, str7);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str6, "")) {
            bVarB.z(serialDescriptor, 3, str6);
        }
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
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str, "")) {
            bVarB.z(serialDescriptor, 8, str);
        }
        bVarB.c(serialDescriptor);
    }
}
