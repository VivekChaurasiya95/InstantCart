package in.swiggy.android.imCart.data;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f52259a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        g gVar = new g();
        f52259a = gVar;
        l1 l1Var = new l1("in.swiggy.android.imCart.data.InstamartCartData", gVar, 14);
        l1Var.k("storeInfo", false);
        l1Var.k(FirebaseAnalytics.Param.ITEMS, false);
        l1Var.k("couponCode", true);
        l1Var.k("subscriptionPlanId", true);
        l1Var.k("contactlessDelivery", true);
        l1Var.k("preferredAddressId", true);
        l1Var.k("deliveryType", true);
        l1Var.k("preferredSlotId", true);
        l1Var.k("ageConsentProvided", true);
        l1Var.k("reusablePackaging", true);
        l1Var.k("useGiftBagPackaging", true);
        l1Var.k("msUnlocked", true);
        l1Var.k("totalItemCount", true);
        l1Var.k("removedSlashedDealSpins", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = i.o;
        z1 z1Var = z1.f88597a;
        kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
        return new KSerializer[]{lazyArr[0].getF87262a(), lazyArr[1].getF87262a(), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(hVar), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(hVar), com.facebook.appevents.j.x(hVar), com.facebook.appevents.j.x(hVar), com.facebook.appevents.j.x(hVar), com.facebook.appevents.j.x(o0.f88561a), lazyArr[13].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        List list;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = i.o;
        Boolean bool = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        Boolean bool4 = null;
        Integer num = null;
        String str = null;
        int i2 = 0;
        List list2 = null;
        List list3 = null;
        String str2 = null;
        String str3 = null;
        Boolean bool5 = null;
        String str4 = null;
        String str5 = null;
        int i3 = 1;
        boolean z = true;
        List list4 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    list = list4;
                    z = false;
                    bool2 = bool2;
                    str2 = str2;
                    i3 = 1;
                    list4 = list;
                    bool = bool;
                    break;
                case 0:
                    list = (List) aVarB.x(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), list4);
                    i2 |= 1;
                    list3 = list3;
                    bool2 = bool2;
                    str2 = str2;
                    i3 = 1;
                    list4 = list;
                    bool = bool;
                    break;
                case 1:
                    str2 = str2;
                    list3 = (List) aVarB.x(serialDescriptor, i3, (kotlinx.serialization.b) lazyArr[i3].getF87262a(), list3);
                    i2 |= 2;
                    bool = bool;
                    str2 = str2;
                    break;
                case 2:
                    bool = bool;
                    str2 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str2);
                    i2 |= 4;
                    list3 = list3;
                    bool = bool;
                    break;
                case 3:
                    str3 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str3);
                    i2 |= 8;
                    list3 = list3;
                    str2 = str2;
                    break;
                case 4:
                    bool5 = (Boolean) aVarB.n(serialDescriptor, 4, kotlinx.serialization.internal.h.f88527a, bool5);
                    i2 |= 16;
                    list3 = list3;
                    str2 = str2;
                    break;
                case 5:
                    str4 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str4);
                    i2 |= 32;
                    list3 = list3;
                    str2 = str2;
                    break;
                case 6:
                    str5 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str5);
                    i2 |= 64;
                    list3 = list3;
                    str2 = str2;
                    break;
                case 7:
                    str = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str);
                    i2 |= 128;
                    list3 = list3;
                    str2 = str2;
                    break;
                case 8:
                    bool4 = (Boolean) aVarB.n(serialDescriptor, 8, kotlinx.serialization.internal.h.f88527a, bool4);
                    i2 |= 256;
                    list3 = list3;
                    str2 = str2;
                    break;
                case 9:
                    bool3 = (Boolean) aVarB.n(serialDescriptor, 9, kotlinx.serialization.internal.h.f88527a, bool3);
                    i2 |= 512;
                    list3 = list3;
                    str2 = str2;
                    break;
                case 10:
                    bool2 = (Boolean) aVarB.n(serialDescriptor, 10, kotlinx.serialization.internal.h.f88527a, bool2);
                    i2 |= 1024;
                    list3 = list3;
                    str2 = str2;
                    break;
                case 11:
                    bool = (Boolean) aVarB.n(serialDescriptor, 11, kotlinx.serialization.internal.h.f88527a, bool);
                    i2 |= Barcode.FORMAT_PDF417;
                    list3 = list3;
                    str2 = str2;
                    break;
                case 12:
                    num = (Integer) aVarB.n(serialDescriptor, 12, o0.f88561a, num);
                    i2 |= 4096;
                    list3 = list3;
                    str2 = str2;
                    break;
                case 13:
                    list2 = (List) aVarB.x(serialDescriptor, 13, (kotlinx.serialization.b) lazyArr[13].getF87262a(), list2);
                    i2 |= 8192;
                    list3 = list3;
                    str2 = str2;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        Boolean bool6 = bool;
        List list5 = list4;
        aVarB.c(serialDescriptor);
        return new i(i2, list5, list3, str2, str3, bool5, str4, str5, str, bool4, bool3, bool2, bool6, num, list2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        List list;
        i iVar = (i) obj;
        iVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = i.o;
        kotlinx.serialization.h hVar = (kotlinx.serialization.h) lazyArr[0].getF87262a();
        List list2 = iVar.f52260a;
        List list3 = iVar.n;
        Integer num = iVar.f52271m;
        Boolean bool = iVar.f52270l;
        Boolean bool2 = iVar.f52269k;
        Boolean bool3 = iVar.f52268j;
        Boolean bool4 = iVar.f52267i;
        String str = iVar.f52266h;
        String str2 = iVar.f52265g;
        String str3 = iVar.f52264f;
        Boolean bool5 = iVar.f52263e;
        String str4 = iVar.f52262d;
        String str5 = iVar.f52261c;
        bVarB.C(serialDescriptor, 0, hVar, list2);
        bVarB.C(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), iVar.b);
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || bool5 != null) {
            bVarB.i(serialDescriptor, 4, kotlinx.serialization.internal.h.f88527a, bool5);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 5, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 6, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 7, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || bool4 != null) {
            bVarB.i(serialDescriptor, 8, kotlinx.serialization.internal.h.f88527a, bool4);
        }
        if (bVarB.o(serialDescriptor) || bool3 != null) {
            bVarB.i(serialDescriptor, 9, kotlinx.serialization.internal.h.f88527a, bool3);
        }
        if (bVarB.o(serialDescriptor) || bool2 != null) {
            bVarB.i(serialDescriptor, 10, kotlinx.serialization.internal.h.f88527a, bool2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(bool, Boolean.FALSE)) {
            bVarB.i(serialDescriptor, 11, kotlinx.serialization.internal.h.f88527a, bool);
        }
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 12, o0.f88561a, num);
        }
        if (!bVarB.o(serialDescriptor)) {
            list = list3;
            if (!Intrinsics.e(list, EmptyList.f87280a)) {
            }
            bVarB.c(serialDescriptor);
        }
        list = list3;
        bVarB.C(serialDescriptor, 13, (kotlinx.serialization.h) lazyArr[13].getF87262a(), list);
        bVarB.c(serialDescriptor);
    }
}
