package in.swiggy.android.compose.screen.host;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hh implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hh f35023a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        hh hhVar = new hh();
        f35023a = hhVar;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("in.swiggy.android.compose.screen.host.SearchResultDeeplinkData", hhVar, 12);
        l1Var.k("trackingId", true);
        l1Var.k("submitAction", true);
        l1Var.k("metadata", true);
        l1Var.k("trySpellCorrection", true);
        l1Var.k("category", true);
        l1Var.k("searchOperation", true);
        l1Var.k("metadataMap", true);
        l1Var.k("entityType", true);
        l1Var.k("tabId", true);
        l1Var.k("appliedFilters", true);
        l1Var.k("aiSearch", true);
        l1Var.k("guidedFacets", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = SearchResultDeeplinkData.f34570m;
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        return new KSerializer[]{com.facebook.appevents.j.x(z1Var), z1Var, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), lazyArr[6].getF87262a(), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), kotlinx.serialization.internal.h.f88527a, com.facebook.appevents.j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        Lazy[] lazyArr;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr2 = SearchResultDeeplinkData.f34570m;
        String str = null;
        String str2 = null;
        String str3 = null;
        boolean z = true;
        String str4 = null;
        int i2 = 0;
        String str5 = null;
        String strM = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        Map map = null;
        boolean z2 = false;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    lazyArr2 = lazyArr2;
                    break;
                case 0:
                    lazyArr = lazyArr2;
                    str5 = (String) aVarB.n(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str5);
                    i2 |= 1;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 1:
                    strM = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    lazyArr2 = lazyArr2;
                    break;
                case 2:
                    lazyArr = lazyArr2;
                    str6 = (String) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str6);
                    i2 |= 4;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 3:
                    lazyArr = lazyArr2;
                    str7 = (String) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str7);
                    i2 |= 8;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 4:
                    lazyArr = lazyArr2;
                    str8 = (String) aVarB.n(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str8);
                    i2 |= 16;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 5:
                    lazyArr = lazyArr2;
                    str9 = (String) aVarB.n(serialDescriptor, 5, kotlinx.serialization.internal.z1.f88597a, str9);
                    i2 |= 32;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 6:
                    lazyArr = lazyArr2;
                    map = (Map) aVarB.x(serialDescriptor, 6, (kotlinx.serialization.b) lazyArr[6].getF87262a(), map);
                    i2 |= 64;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 7:
                    lazyArr = lazyArr2;
                    str4 = (String) aVarB.n(serialDescriptor, 7, kotlinx.serialization.internal.z1.f88597a, str4);
                    i2 |= 128;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 8:
                    lazyArr = lazyArr2;
                    str3 = (String) aVarB.n(serialDescriptor, 8, kotlinx.serialization.internal.z1.f88597a, str3);
                    i2 |= 256;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 9:
                    lazyArr = lazyArr2;
                    str2 = (String) aVarB.n(serialDescriptor, 9, kotlinx.serialization.internal.z1.f88597a, str2);
                    i2 |= 512;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                case 10:
                    z2 = aVarB.z(serialDescriptor, 10);
                    i2 |= 1024;
                    lazyArr2 = lazyArr2;
                    break;
                case 11:
                    lazyArr = lazyArr2;
                    str = (String) aVarB.n(serialDescriptor, 11, kotlinx.serialization.internal.z1.f88597a, str);
                    i2 |= Barcode.FORMAT_PDF417;
                    lazyArr2 = lazyArr;
                    z = z;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new SearchResultDeeplinkData(i2, str5, strM, str6, str7, str8, str9, map, str4, str3, str2, z2, str);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        SearchResultDeeplinkData searchResultDeeplinkData = (SearchResultDeeplinkData) obj;
        searchResultDeeplinkData.getClass();
        String str = searchResultDeeplinkData.f34581l;
        boolean z = searchResultDeeplinkData.f34580k;
        String str2 = searchResultDeeplinkData.f34579j;
        String str3 = searchResultDeeplinkData.f34578i;
        String str4 = searchResultDeeplinkData.f34577h;
        Map map = searchResultDeeplinkData.f34576g;
        String str5 = searchResultDeeplinkData.f34575f;
        String str6 = searchResultDeeplinkData.f34574e;
        String str7 = searchResultDeeplinkData.f34573d;
        String str8 = searchResultDeeplinkData.f34572c;
        String str9 = searchResultDeeplinkData.b;
        String str10 = searchResultDeeplinkData.f34571a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = SearchResultDeeplinkData.f34570m;
        if (bVarB.o(serialDescriptor) || str10 != null) {
            bVarB.i(serialDescriptor, 0, kotlinx.serialization.internal.z1.f88597a, str10);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str9, "DEEPLINK")) {
            bVarB.z(serialDescriptor, 1, str9);
        }
        if (bVarB.o(serialDescriptor) || str8 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str8);
        }
        if (bVarB.o(serialDescriptor) || str7 != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str7);
        }
        if (bVarB.o(serialDescriptor) || str6 != null) {
            bVarB.i(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str6);
        }
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 5, kotlinx.serialization.internal.z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(map, kotlin.collections.p0.c())) {
            bVarB.C(serialDescriptor, 6, (kotlinx.serialization.h) lazyArr[6].getF87262a(), map);
        }
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 7, kotlinx.serialization.internal.z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 8, kotlinx.serialization.internal.z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 9, kotlinx.serialization.internal.z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || z) {
            bVarB.y(serialDescriptor, 10, z);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 11, kotlinx.serialization.internal.z1.f88597a, str);
        }
        bVarB.c(serialDescriptor);
    }
}
