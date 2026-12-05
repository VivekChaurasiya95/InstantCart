package in.swiggy.android.compose.screen.host;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k3 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k3 f35153a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        k3 k3Var = new k3();
        f35153a = k3Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("in.swiggy.android.compose.screen.host.DocPreviewRouteItem", k3Var, 10);
        l1Var.k("docId", false);
        l1Var.k("name", false);
        l1Var.k("size", false);
        l1Var.k("type", false);
        l1Var.k("thumbnailPath", true);
        l1Var.k("pageCount", false);
        l1Var.k("copies", true);
        l1Var.k("orientation", true);
        l1Var.k("printColor", true);
        l1Var.k("printBothSides", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        KSerializer kSerializerX = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX2 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX3 = com.facebook.appevents.j.x(z1Var);
        kotlinx.serialization.internal.o0 o0Var = kotlinx.serialization.internal.o0.f88561a;
        return new KSerializer[]{z1Var, z1Var, kotlinx.serialization.internal.v0.f88578a, z1Var, kSerializerX, o0Var, o0Var, kSerializerX2, kSerializerX3, kotlinx.serialization.internal.h.f88527a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        long jG = 0;
        String str = null;
        boolean z = true;
        String str2 = null;
        String str3 = null;
        int i2 = 0;
        int iK = 0;
        int iK2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        boolean z2 = false;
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
                    jG = aVarB.g(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    strM3 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    str2 = (String) aVarB.n(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str2);
                    i2 |= 16;
                    break;
                case 5:
                    iK = aVarB.k(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    iK2 = aVarB.k(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                case 7:
                    str3 = (String) aVarB.n(serialDescriptor, 7, kotlinx.serialization.internal.z1.f88597a, str3);
                    i2 |= 128;
                    break;
                case 8:
                    str = (String) aVarB.n(serialDescriptor, 8, kotlinx.serialization.internal.z1.f88597a, str);
                    i2 |= 256;
                    break;
                case 9:
                    z2 = aVarB.z(serialDescriptor, 9);
                    i2 |= 512;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new DocPreviewRouteItem(i2, iK, iK2, jG, strM, strM2, strM3, str2, str3, str, z2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        DocPreviewRouteItem docPreviewRouteItem = (DocPreviewRouteItem) obj;
        docPreviewRouteItem.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        String str = docPreviewRouteItem.f33906a;
        boolean z = docPreviewRouteItem.f33914j;
        String str2 = docPreviewRouteItem.f33913i;
        String str3 = docPreviewRouteItem.f33912h;
        int i2 = docPreviewRouteItem.f33911g;
        String str4 = docPreviewRouteItem.f33909e;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, docPreviewRouteItem.b);
        bVarB.F(serialDescriptor, 2, docPreviewRouteItem.f33907c);
        bVarB.z(serialDescriptor, 3, docPreviewRouteItem.f33908d);
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str4);
        }
        bVarB.u(5, docPreviewRouteItem.f33910f, serialDescriptor);
        if (bVarB.o(serialDescriptor) || i2 != 1) {
            bVarB.u(6, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 7, kotlinx.serialization.internal.z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 8, kotlinx.serialization.internal.z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 9, z);
        }
        bVarB.c(serialDescriptor);
    }
}
