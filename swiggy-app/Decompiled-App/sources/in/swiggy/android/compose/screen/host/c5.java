package in.swiggy.android.compose.screen.host;

import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c5 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c5 f34720a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        c5 c5Var = new c5();
        f34720a = c5Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("instamart_print_upload", c5Var, 7);
        l1Var.k("screenName", true);
        l1Var.k("storeId", true);
        l1Var.k("sharedFileUris", true);
        l1Var.k("isFromShare", true);
        l1Var.k("isAddDocumentsFlow", true);
        l1Var.k("requestId", true);
        l1Var.k("contentKey", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = InstamartPrintUploadRoute.f33959h;
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        KSerializer kSerializerX = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX2 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX3 = com.facebook.appevents.j.x((KSerializer) lazyArr[2].getF87262a());
        KSerializer kSerializerX4 = com.facebook.appevents.j.x(z1Var);
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{kSerializerX, kSerializerX2, kSerializerX3, hVar, hVar, kSerializerX4, z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = InstamartPrintUploadRoute.f33959h;
        Object obj = null;
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        String str = null;
        String str2 = null;
        String str3 = null;
        String strM = null;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str);
                    i2 |= 1;
                    break;
                case 1:
                    str2 = (String) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str2);
                    i2 |= 2;
                    break;
                case 2:
                    list = (List) aVarB.n(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), list);
                    i2 |= 4;
                    break;
                case 3:
                    z2 = aVarB.z(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    z3 = aVarB.z(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    str3 = (String) aVarB.n(serialDescriptor, 5, kotlinx.serialization.internal.z1.f88597a, str3);
                    i2 |= 32;
                    break;
                case 6:
                    strM = aVarB.m(serialDescriptor, 6);
                    i2 |= 64;
                    continue;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new InstamartPrintUploadRoute(i2, str, str2, str3, strM, list, z2, z3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        InstamartPrintUploadRoute instamartPrintUploadRoute = (InstamartPrintUploadRoute) obj;
        instamartPrintUploadRoute.getClass();
        String str = instamartPrintUploadRoute.f33965g;
        String str2 = instamartPrintUploadRoute.f33964f;
        boolean z = instamartPrintUploadRoute.f33963e;
        boolean z2 = instamartPrintUploadRoute.f33962d;
        List list = instamartPrintUploadRoute.f33961c;
        String str3 = instamartPrintUploadRoute.b;
        String str4 = instamartPrintUploadRoute.f33960a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = InstamartPrintUploadRoute.f33959h;
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || list != null) {
            bVarB.i(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), list);
        }
        if (bVarB.o(serialDescriptor) || z2) {
            bVarB.y(serialDescriptor, 3, z2);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 4, z);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 5, kotlinx.serialization.internal.z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.z(serialDescriptor, 6, str);
        } else {
            String string = UUID.randomUUID().toString();
            string.getClass();
            if (!Intrinsics.e(str, string)) {
                bVarB.z(serialDescriptor, 6, str);
            }
        }
        bVarB.c(serialDescriptor);
    }
}
