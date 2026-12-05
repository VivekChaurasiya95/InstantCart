package in.swiggy.android.compose.screen.host;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class w4 implements kotlinx.serialization.internal.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w4 f35823a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        w4 w4Var = new w4();
        f35823a = w4Var;
        kotlinx.serialization.internal.l1 l1Var = new kotlinx.serialization.internal.l1("in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingEntity", w4Var, 20);
        l1Var.k("deeplink", false);
        l1Var.k("collectionId", true);
        l1Var.k("storeId", true);
        l1Var.k("secondaryStoreId", true);
        l1Var.k("customerPage", true);
        l1Var.k("layoutId", true);
        l1Var.k("pageType", true);
        l1Var.k("screenName", true);
        l1Var.k(EntityTileTextContainer.TITLE, true);
        l1Var.k("tags", true);
        l1Var.k("subPage", true);
        l1Var.k("sourcePage", true);
        l1Var.k("entryId", true);
        l1Var.k("entryName", true);
        l1Var.k("entryContext", true);
        l1Var.k("verticalPosition", true);
        l1Var.k("horizontalPosition", true);
        l1Var.k("extraQueryParams", true);
        l1Var.k("queryParameters", true);
        l1Var.k("parentData", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = InstamartDiscoveryLandingEntity.u;
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), z1Var, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), lazyArr[17].getF87262a(), lazyArr[18].getF87262a(), lazyArr[19].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        String str;
        int i2;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = InstamartDiscoveryLandingEntity.u;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        int i3 = 0;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        Map map = null;
        Map map2 = null;
        List list = null;
        String str11 = null;
        String strM = null;
        boolean z = true;
        String strM2 = null;
        String strM3 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        String str15 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    str11 = str11;
                    str2 = str2;
                    break;
                case 0:
                    str = str11;
                    strM2 = aVarB.m(serialDescriptor, 0);
                    i3 |= 1;
                    str11 = str;
                    str2 = str2;
                    str7 = str7;
                    break;
                case 1:
                    str2 = str2;
                    str7 = str7;
                    strM3 = aVarB.m(serialDescriptor, 1);
                    i3 |= 2;
                    str2 = str2;
                    str7 = str7;
                    break;
                case 2:
                    str = str11;
                    str12 = (String) aVarB.n(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str12);
                    i3 |= 4;
                    str11 = str;
                    str2 = str2;
                    str7 = str7;
                    break;
                case 3:
                    str = str11;
                    str13 = (String) aVarB.n(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str13);
                    i3 |= 8;
                    str11 = str;
                    str2 = str2;
                    str7 = str7;
                    break;
                case 4:
                    str = str11;
                    str14 = (String) aVarB.n(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str14);
                    i3 |= 16;
                    str11 = str;
                    str2 = str2;
                    str7 = str7;
                    break;
                case 5:
                    str = str11;
                    str15 = (String) aVarB.n(serialDescriptor, 5, kotlinx.serialization.internal.z1.f88597a, str15);
                    i3 |= 32;
                    str11 = str;
                    str2 = str2;
                    str7 = str7;
                    break;
                case 6:
                    str2 = str2;
                    str7 = str7;
                    str11 = (String) aVarB.n(serialDescriptor, 6, kotlinx.serialization.internal.z1.f88597a, str11);
                    i3 |= 64;
                    str2 = str2;
                    str7 = str7;
                    break;
                case 7:
                    str2 = str2;
                    strM = aVarB.m(serialDescriptor, 7);
                    i3 |= 128;
                    str7 = str7;
                    str2 = str2;
                    break;
                case 8:
                    str7 = (String) aVarB.n(serialDescriptor, 8, kotlinx.serialization.internal.z1.f88597a, str7);
                    i3 |= 256;
                    str11 = str11;
                    str2 = str2;
                    break;
                case 9:
                    str7 = str7;
                    str11 = str11;
                    str5 = (String) aVarB.n(serialDescriptor, 9, kotlinx.serialization.internal.z1.f88597a, str5);
                    i3 |= 512;
                    str11 = str11;
                    str7 = str7;
                    break;
                case 10:
                    str7 = str7;
                    str11 = str11;
                    str4 = (String) aVarB.n(serialDescriptor, 10, kotlinx.serialization.internal.z1.f88597a, str4);
                    i3 |= 1024;
                    str11 = str11;
                    str7 = str7;
                    break;
                case 11:
                    str7 = str7;
                    str11 = str11;
                    str3 = (String) aVarB.n(serialDescriptor, 11, kotlinx.serialization.internal.z1.f88597a, str3);
                    i3 |= Barcode.FORMAT_PDF417;
                    str11 = str11;
                    str7 = str7;
                    break;
                case 12:
                    str7 = str7;
                    str11 = str11;
                    str2 = (String) aVarB.n(serialDescriptor, 12, kotlinx.serialization.internal.z1.f88597a, str2);
                    i3 |= 4096;
                    str11 = str11;
                    str7 = str7;
                    break;
                case 13:
                    str7 = str7;
                    str11 = str11;
                    str6 = (String) aVarB.n(serialDescriptor, 13, kotlinx.serialization.internal.z1.f88597a, str6);
                    i3 |= 8192;
                    str11 = str11;
                    str7 = str7;
                    break;
                case 14:
                    str7 = str7;
                    str11 = str11;
                    str8 = (String) aVarB.n(serialDescriptor, 14, kotlinx.serialization.internal.z1.f88597a, str8);
                    i3 |= 16384;
                    str11 = str11;
                    str7 = str7;
                    break;
                case 15:
                    str9 = (String) aVarB.n(serialDescriptor, 15, kotlinx.serialization.internal.z1.f88597a, str9);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    str11 = str11;
                    str7 = str7;
                    break;
                case 16:
                    str10 = (String) aVarB.n(serialDescriptor, 16, kotlinx.serialization.internal.z1.f88597a, str10);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    str11 = str11;
                    str7 = str7;
                    break;
                case 17:
                    map = (Map) aVarB.x(serialDescriptor, 17, (kotlinx.serialization.b) lazyArr[17].getF87262a(), map);
                    i2 = 131072;
                    i3 |= i2;
                    str11 = str11;
                    str7 = str7;
                    break;
                case 18:
                    map2 = (Map) aVarB.x(serialDescriptor, 18, (kotlinx.serialization.b) lazyArr[18].getF87262a(), map2);
                    i2 = 262144;
                    i3 |= i2;
                    str11 = str11;
                    str7 = str7;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    list = (List) aVarB.x(serialDescriptor, 19, (kotlinx.serialization.b) lazyArr[19].getF87262a(), list);
                    i2 = 524288;
                    i3 |= i2;
                    str11 = str11;
                    str7 = str7;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        String str16 = str2;
        String str17 = str11;
        String str18 = str12;
        aVarB.c(serialDescriptor);
        Map map3 = map;
        return new InstamartDiscoveryLandingEntity(i3, strM2, strM3, str18, str13, str14, str15, str17, strM, str7, str5, str4, str3, str16, str6, str8, str9, str10, map3, map2, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:92:0x017e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0181  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a3  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        Map map;
        Map map2;
        List list;
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity = (InstamartDiscoveryLandingEntity) obj;
        instamartDiscoveryLandingEntity.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = InstamartDiscoveryLandingEntity.u;
        String str = instamartDiscoveryLandingEntity.f33939a;
        List list2 = instamartDiscoveryLandingEntity.t;
        Map map3 = instamartDiscoveryLandingEntity.s;
        Map map4 = instamartDiscoveryLandingEntity.r;
        String str2 = instamartDiscoveryLandingEntity.q;
        String str3 = instamartDiscoveryLandingEntity.p;
        String str4 = instamartDiscoveryLandingEntity.o;
        String str5 = instamartDiscoveryLandingEntity.n;
        String str6 = instamartDiscoveryLandingEntity.f33950m;
        String str7 = instamartDiscoveryLandingEntity.f33949l;
        String str8 = instamartDiscoveryLandingEntity.f33948k;
        String str9 = instamartDiscoveryLandingEntity.f33947j;
        String str10 = instamartDiscoveryLandingEntity.f33946i;
        String str11 = instamartDiscoveryLandingEntity.f33945h;
        String str12 = instamartDiscoveryLandingEntity.f33944g;
        String str13 = instamartDiscoveryLandingEntity.f33943f;
        String str14 = instamartDiscoveryLandingEntity.f33942e;
        String str15 = instamartDiscoveryLandingEntity.f33941d;
        String str16 = instamartDiscoveryLandingEntity.f33940c;
        String str17 = instamartDiscoveryLandingEntity.b;
        bVarB.z(serialDescriptor, 0, str);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str17, "")) {
            bVarB.z(serialDescriptor, 1, str17);
        }
        if (bVarB.o(serialDescriptor) || str16 != null) {
            bVarB.i(serialDescriptor, 2, kotlinx.serialization.internal.z1.f88597a, str16);
        }
        if (bVarB.o(serialDescriptor) || str15 != null) {
            bVarB.i(serialDescriptor, 3, kotlinx.serialization.internal.z1.f88597a, str15);
        }
        if (bVarB.o(serialDescriptor) || str14 != null) {
            bVarB.i(serialDescriptor, 4, kotlinx.serialization.internal.z1.f88597a, str14);
        }
        if (bVarB.o(serialDescriptor) || str13 != null) {
            bVarB.i(serialDescriptor, 5, kotlinx.serialization.internal.z1.f88597a, str13);
        }
        if (bVarB.o(serialDescriptor) || str12 != null) {
            bVarB.i(serialDescriptor, 6, kotlinx.serialization.internal.z1.f88597a, str12);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str11, "store-menu-items-instamart")) {
            bVarB.z(serialDescriptor, 7, str11);
        }
        if (bVarB.o(serialDescriptor) || str10 != null) {
            bVarB.i(serialDescriptor, 8, kotlinx.serialization.internal.z1.f88597a, str10);
        }
        if (bVarB.o(serialDescriptor) || str9 != null) {
            bVarB.i(serialDescriptor, 9, kotlinx.serialization.internal.z1.f88597a, str9);
        }
        if (bVarB.o(serialDescriptor) || str8 != null) {
            bVarB.i(serialDescriptor, 10, kotlinx.serialization.internal.z1.f88597a, str8);
        }
        if (bVarB.o(serialDescriptor) || str7 != null) {
            bVarB.i(serialDescriptor, 11, kotlinx.serialization.internal.z1.f88597a, str7);
        }
        if (bVarB.o(serialDescriptor) || str6 != null) {
            bVarB.i(serialDescriptor, 12, kotlinx.serialization.internal.z1.f88597a, str6);
        }
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 13, kotlinx.serialization.internal.z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 14, kotlinx.serialization.internal.z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 15, kotlinx.serialization.internal.z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 16, kotlinx.serialization.internal.z1.f88597a, str2);
        }
        if (!bVarB.o(serialDescriptor)) {
            map = map4;
            if (!Intrinsics.e(map, kotlin.collections.p0.c())) {
            }
            if (bVarB.o(serialDescriptor)) {
                map2 = map3;
                if (!Intrinsics.e(map2, kotlin.collections.p0.c())) {
                }
                if (bVarB.o(serialDescriptor)) {
                    list = list2;
                    if (!Intrinsics.e(list, EmptyList.f87280a)) {
                    }
                    bVarB.c(serialDescriptor);
                }
                list = list2;
                bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list);
                bVarB.c(serialDescriptor);
            }
            map2 = map3;
            bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map2);
            if (bVarB.o(serialDescriptor)) {
                list = list2;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                bVarB.c(serialDescriptor);
            }
            list = list2;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list);
            bVarB.c(serialDescriptor);
        }
        map = map4;
        bVarB.C(serialDescriptor, 17, (kotlinx.serialization.h) lazyArr[17].getF87262a(), map);
        if (bVarB.o(serialDescriptor)) {
            map2 = map3;
            if (!Intrinsics.e(map2, kotlin.collections.p0.c())) {
            }
            if (bVarB.o(serialDescriptor)) {
                list = list2;
                if (!Intrinsics.e(list, EmptyList.f87280a)) {
                }
                bVarB.c(serialDescriptor);
            }
            list = list2;
            bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list);
            bVarB.c(serialDescriptor);
        }
        map2 = map3;
        bVarB.C(serialDescriptor, 18, (kotlinx.serialization.h) lazyArr[18].getF87262a(), map2);
        if (bVarB.o(serialDescriptor)) {
            list = list2;
            if (!Intrinsics.e(list, EmptyList.f87280a)) {
            }
            bVarB.c(serialDescriptor);
        }
        list = list2;
        bVarB.C(serialDescriptor, 19, (kotlinx.serialization.h) lazyArr[19].getF87262a(), list);
        bVarB.c(serialDescriptor);
    }
}
