package in.swiggy.android.compose.screen.host;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class lh implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lh f35220a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        lh lhVar = new lh();
        f35220a = lhVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("search", lhVar, 14);
        l1Var.k("query", true);
        l1Var.k("screenSource", true);
        l1Var.k("launchReferrer", true);
        l1Var.k("keyboardRequested", true);
        l1Var.k("isPreSearchRemovalEnabled", true);
        l1Var.k("resultDeeplink", true);
        l1Var.k("launchId", true);
        l1Var.k("contentKey", true);
        l1Var.k("requestId", true);
        l1Var.k("showSubmitFeedbackToast", true);
        l1Var.k("showSubmitFeedbackScreen", true);
        l1Var.k("cartScope", true);
        l1Var.k("autoSuggestLimit", true);
        l1Var.k("isWarmSearchLaunch", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        KSerializer kSerializerX = com.facebook.appevents.j.x(hh.f35023a);
        KSerializer kSerializerX2 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX3 = com.facebook.appevents.j.x(z1Var);
        KSerializer kSerializerX4 = com.facebook.appevents.j.x(z1Var);
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{z1Var, z1Var, z1Var, hVar, hVar, kSerializerX, z1Var, z1Var, kSerializerX2, hVar, hVar, kSerializerX3, kSerializerX4, hVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        String str = null;
        String str2 = null;
        boolean z = true;
        String str3 = null;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        boolean z2 = false;
        boolean z3 = false;
        SearchResultDeeplinkData searchResultDeeplinkData = null;
        String strM4 = null;
        String strM5 = null;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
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
                    continue;
                case 2:
                    strM3 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    continue;
                case 3:
                    z2 = aVarB.z(serialDescriptor, 3);
                    i2 |= 8;
                    continue;
                case 4:
                    z3 = aVarB.z(serialDescriptor, 4);
                    i2 |= 16;
                    continue;
                case 5:
                    searchResultDeeplinkData = (SearchResultDeeplinkData) aVarB.n(serialDescriptor, 5, hh.f35023a, searchResultDeeplinkData);
                    i2 |= 32;
                    break;
                case 6:
                    strM4 = aVarB.m(serialDescriptor, 6);
                    i2 |= 64;
                    continue;
                case 7:
                    strM5 = aVarB.m(serialDescriptor, 7);
                    i2 |= 128;
                    continue;
                case 8:
                    str3 = (String) aVarB.n(serialDescriptor, 8, kotlinx.serialization.internal.z1.f88597a, str3);
                    i2 |= 256;
                    break;
                case 9:
                    z4 = aVarB.z(serialDescriptor, 9);
                    i2 |= 512;
                    continue;
                case 10:
                    z5 = aVarB.z(serialDescriptor, 10);
                    i2 |= 1024;
                    continue;
                case 11:
                    str2 = (String) aVarB.n(serialDescriptor, 11, kotlinx.serialization.internal.z1.f88597a, str2);
                    i2 |= Barcode.FORMAT_PDF417;
                    break;
                case 12:
                    str = (String) aVarB.n(serialDescriptor, 12, kotlinx.serialization.internal.z1.f88597a, str);
                    i2 |= 4096;
                    break;
                case 13:
                    z6 = aVarB.z(serialDescriptor, 13);
                    i2 |= 8192;
                    continue;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
            z = z;
        }
        aVarB.c(serialDescriptor);
        return new SearchRoute(i2, strM, strM2, strM3, z2, z3, searchResultDeeplinkData, strM4, strM5, str3, z4, z5, str2, str, z6);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        SearchRoute searchRoute = (SearchRoute) obj;
        searchRoute.getClass();
        boolean z = searchRoute.n;
        String str = searchRoute.f34596m;
        String str2 = searchRoute.f34595l;
        boolean z2 = searchRoute.f34594k;
        boolean z3 = searchRoute.f34593j;
        String str3 = searchRoute.f34592i;
        String str4 = searchRoute.f34591h;
        SearchResultDeeplinkData searchResultDeeplinkData = searchRoute.f34589f;
        boolean z4 = searchRoute.f34588e;
        boolean z5 = searchRoute.f34587d;
        String str5 = searchRoute.f34586c;
        String str6 = searchRoute.b;
        String str7 = searchRoute.f34585a;
        String str8 = searchRoute.f34590g;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str7, "")) {
            bVarB.z(serialDescriptor, 0, str7);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str6, "food")) {
            bVarB.z(serialDescriptor, 1, str6);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str5, "")) {
            bVarB.z(serialDescriptor, 2, str5);
        }
        if (bVarB.o(serialDescriptor) || z5) {
            bVarB.y(serialDescriptor, 3, z5);
        }
        if (bVarB.o(serialDescriptor) || z4) {
            bVarB.y(serialDescriptor, 4, z4);
        }
        if (bVarB.o(serialDescriptor) || searchResultDeeplinkData != null) {
            bVarB.i(serialDescriptor, 5, hh.f35023a, searchResultDeeplinkData);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.z(serialDescriptor, 6, str8);
        } else {
            String string = UUID.randomUUID().toString();
            string.getClass();
            if (!Intrinsics.e(str8, string)) {
                bVarB.z(serialDescriptor, 6, str8);
            }
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str4, str8)) {
            bVarB.z(serialDescriptor, 7, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 8, kotlinx.serialization.internal.z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || z3) {
            bVarB.y(serialDescriptor, 9, z3);
        }
        if (bVarB.o(serialDescriptor) || z2) {
            bVarB.y(serialDescriptor, 10, z2);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 11, kotlinx.serialization.internal.z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != 0) {
            bVarB.i(serialDescriptor, 12, kotlinx.serialization.internal.z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 13, z);
        }
        bVarB.c(serialDescriptor);
    }
}
