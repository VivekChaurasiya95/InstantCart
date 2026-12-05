package in.swiggy.klytics.model.common;

import com.facebook.appevents.j;
import com.google.mlkit.vision.barcode.common.Barcode;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f84597a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f84597a = aVar;
        l1 l1Var = new l1("in.swiggy.klytics.model.common.AdditionalFields", aVar, 15);
        l1Var.k("p", false);
        l1Var.k("av", false);
        l1Var.k("app_version_code", false);
        l1Var.k("sqn", false);
        l1Var.k("sc", false);
        l1Var.k("rf", false);
        l1Var.k("ts", false);
        l1Var.k("us", true);
        l1Var.k("ui", false);
        l1Var.k("ud", true);
        l1Var.k("lt", false);
        l1Var.k("lg", false);
        l1Var.k("itd", false);
        l1Var.k("category", true);
        l1Var.k("application_name", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        KSerializer kSerializerX2 = j.x(z1Var);
        x xVar = x.f88583a;
        KSerializer kSerializerX3 = j.x(xVar);
        KSerializer kSerializerX4 = j.x(xVar);
        KSerializer kSerializerX5 = j.x(z1Var);
        v0 v0Var = v0.f88578a;
        return new KSerializer[]{z1Var, o0.f88561a, z1Var, v0Var, z1Var, z1Var, v0Var, kSerializerX, z1Var, kSerializerX2, kSerializerX3, kSerializerX4, kotlinx.serialization.internal.h.f88527a, kSerializerX5, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        long jG = 0;
        long jG2 = 0;
        String str = null;
        Double d2 = null;
        Double d3 = null;
        boolean z = true;
        String str2 = null;
        String str3 = null;
        int i2 = 0;
        String strM = null;
        int iK = 0;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        boolean z2 = false;
        String strM6 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    strM = strM;
                    z = false;
                    strM = strM;
                    break;
                case 0:
                    i2 |= 1;
                    strM = aVarB.m(serialDescriptor, 0);
                    z = z;
                    break;
                case 1:
                    iK = aVarB.k(serialDescriptor, 1);
                    i2 |= 2;
                    z = z;
                    break;
                case 2:
                    strM2 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    z = z;
                    break;
                case 3:
                    jG = aVarB.g(serialDescriptor, 3);
                    i2 |= 8;
                    z = z;
                    break;
                case 4:
                    strM3 = aVarB.m(serialDescriptor, 4);
                    i2 |= 16;
                    z = z;
                    break;
                case 5:
                    strM4 = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    z = z;
                    break;
                case 6:
                    jG2 = aVarB.g(serialDescriptor, 6);
                    i2 |= 64;
                    z = z;
                    break;
                case 7:
                    str2 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str2);
                    i2 |= 128;
                    z = z;
                    strM = strM;
                    break;
                case 8:
                    strM5 = aVarB.m(serialDescriptor, 8);
                    i2 |= 256;
                    z = z;
                    break;
                case 9:
                    str3 = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str3);
                    i2 |= 512;
                    z = z;
                    strM = strM;
                    break;
                case 10:
                    d3 = (Double) aVarB.n(serialDescriptor, 10, x.f88583a, d3);
                    i2 |= 1024;
                    z = z;
                    strM = strM;
                    break;
                case 11:
                    d2 = (Double) aVarB.n(serialDescriptor, 11, x.f88583a, d2);
                    i2 |= Barcode.FORMAT_PDF417;
                    z = z;
                    strM = strM;
                    break;
                case 12:
                    z2 = aVarB.z(serialDescriptor, 12);
                    i2 |= 4096;
                    z = z;
                    break;
                case 13:
                    str = (String) aVarB.n(serialDescriptor, 13, z1.f88597a, str);
                    i2 |= 8192;
                    z = z;
                    strM = strM;
                    break;
                case 14:
                    strM6 = aVarB.m(serialDescriptor, 14);
                    i2 |= 16384;
                    z = z;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, strM, iK, strM2, jG, strM3, strM4, jG2, str2, strM5, str3, d3, d2, z2, str, strM6);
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
        String str = cVar.f84598a;
        String str2 = cVar.n;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.u(1, cVar.b, serialDescriptor);
        bVarB.z(serialDescriptor, 2, cVar.f84599c);
        bVarB.F(serialDescriptor, 3, cVar.f84600d);
        bVarB.z(serialDescriptor, 4, cVar.f84601e);
        bVarB.z(serialDescriptor, 5, cVar.f84602f);
        bVarB.F(serialDescriptor, 6, cVar.f84603g);
        String str3 = cVar.f84604h;
        if (str3 != null) {
            bVarB.i(serialDescriptor, 7, z1.f88597a, str3);
        }
        bVarB.z(serialDescriptor, 8, cVar.f84605i);
        String str4 = cVar.f84606j;
        if (str4 != null) {
            bVarB.i(serialDescriptor, 9, z1.f88597a, str4);
        }
        x xVar = x.f88583a;
        bVarB.i(serialDescriptor, 10, xVar, cVar.f84607k);
        bVarB.i(serialDescriptor, 11, xVar, cVar.f84608l);
        bVarB.y(serialDescriptor, 12, cVar.f84609m);
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 13, z1.f88597a, str2);
        }
        bVarB.z(serialDescriptor, 14, cVar.o);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
