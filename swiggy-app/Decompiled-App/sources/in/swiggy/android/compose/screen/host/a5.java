package in.swiggy.android.compose.screen.host;

import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a5 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a5 f34621a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a5 a5Var = new a5();
        f34621a = a5Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("instamart_print_preview", a5Var, 6);
        l1Var.k("storeId", true);
        l1Var.k("docIdInFocus", true);
        l1Var.k("documents", true);
        l1Var.k("uploadStatuses", true);
        l1Var.k("requestId", true);
        l1Var.k("contentKey", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = InstamartPrintPreviewRoute.f33953g;
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        return new KSerializer[]{com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), lazyArr[2].getF87262a(), lazyArr[3].getF87262a(), com.facebook.appevents.j.x(z1Var), z1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = InstamartPrintPreviewRoute.f33953g;
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        List list = null;
        List list2 = null;
        String str3 = null;
        String strM = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str);
                    i2 |= 1;
                    break;
                case 1:
                    str2 = (String) aVarB.n(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str2);
                    i2 |= 2;
                    break;
                case 2:
                    list = (List) aVarB.x(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), list);
                    i2 |= 4;
                    break;
                case 3:
                    list2 = (List) aVarB.x(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), list2);
                    i2 |= 8;
                    break;
                case 4:
                    str3 = (String) aVarB.n(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str3);
                    i2 |= 16;
                    break;
                case 5:
                    strM = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new InstamartPrintPreviewRoute(i2, str, str2, list, list2, str3, strM);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0094  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        InstamartPrintPreviewRoute instamartPrintPreviewRoute = (InstamartPrintPreviewRoute) obj;
        instamartPrintPreviewRoute.getClass();
        String str = instamartPrintPreviewRoute.f33958f;
        String str2 = instamartPrintPreviewRoute.f33957e;
        List list = instamartPrintPreviewRoute.f33956d;
        List list2 = instamartPrintPreviewRoute.f33955c;
        String str3 = instamartPrintPreviewRoute.b;
        String str4 = instamartPrintPreviewRoute.f33954a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = InstamartPrintPreviewRoute.f33953g;
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 1, kotlinx.serialization.internal.z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list2, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), list2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(list, EmptyList.f87280a)) {
            bVarB.C(serialDescriptor, 3, (kotlinx.serialization.h) lazyArr[3].getF87262a(), list);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.z(serialDescriptor, 5, str);
        } else {
            String string = UUID.randomUUID().toString();
            string.getClass();
            if (!Intrinsics.e(str, string)) {
                bVarB.z(serialDescriptor, 5, str);
            }
        }
        bVarB.c(serialDescriptor);
    }
}
