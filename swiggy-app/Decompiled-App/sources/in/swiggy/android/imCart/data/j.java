package in.swiggy.android.imCart.data;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import in.swiggy.android.instamart_base.product.AdditionalInfo;
import in.swiggy.android.instamart_base.product.AdditionalInfo$$serializer;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.product.Variation$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.QuantityThresholdHalfCard;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.QuantityThresholdHalfCard$$serializer;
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
public final /* synthetic */ class j implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f52272a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        j jVar = new j();
        f52272a = jVar;
        l1 l1Var = new l1("in.swiggy.android.imCart.data.InstamartCartItem", jVar, 16);
        l1Var.k("productId", false);
        l1Var.k("quantity", false);
        l1Var.k("variantData", false);
        l1Var.k("freebie", false);
        l1Var.k("storeId", false);
        l1Var.k("giftBagType", true);
        l1Var.k("itemType", true);
        l1Var.k("unavailableErrorMsg", true);
        l1Var.k("itemTotalCost", true);
        l1Var.k("parentProductId", true);
        l1Var.k("flashSaleItemSubText", true);
        l1Var.k("reviewCartItemBanner", true);
        l1Var.k("adTrackingId", true);
        l1Var.k("quantityThresholdHalfCard", true);
        l1Var.k("freebieType", true);
        l1Var.k("recipientDetails", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = l.q;
        z1 z1Var = z1.f88597a;
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{z1Var, o0Var, Variation$$serializer.INSTANCE, kotlinx.serialization.internal.h.f88527a, z1Var, com.facebook.appevents.j.x((KSerializer) lazyArr[5].getF87262a()), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), o0Var, com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(AdditionalInfo$$serializer.INSTANCE), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(QuantityThresholdHalfCard$$serializer.INSTANCE), com.facebook.appevents.j.x(z1Var), lazyArr[15].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = l.q;
        String str = null;
        AdditionalInfo additionalInfo = null;
        String str2 = null;
        String str3 = null;
        QuantityThresholdHalfCard quantityThresholdHalfCard = null;
        String str4 = null;
        int i2 = 0;
        String str5 = null;
        List list = null;
        Variation variation = null;
        boolean z = false;
        String strM = null;
        GiftBagType giftBagType = null;
        String str6 = null;
        int iK = 0;
        boolean z2 = true;
        String strM2 = null;
        int iK2 = 0;
        while (z2) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    strM = strM;
                    z2 = false;
                    strM = strM;
                    break;
                case 0:
                    strM2 = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    z = z;
                    strM = strM;
                    break;
                case 1:
                    iK2 = aVarB.k(serialDescriptor, 1);
                    i2 |= 2;
                    z = z;
                    break;
                case 2:
                    variation = (Variation) aVarB.x(serialDescriptor, 2, Variation$$serializer.INSTANCE, variation);
                    i2 |= 4;
                    z = z;
                    strM = strM;
                    break;
                case 3:
                    z = aVarB.z(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    strM = aVarB.m(serialDescriptor, 4);
                    i2 |= 16;
                    z = z;
                    break;
                case 5:
                    giftBagType = (GiftBagType) aVarB.n(serialDescriptor, 5, (kotlinx.serialization.b) lazyArr[5].getF87262a(), giftBagType);
                    i2 |= 32;
                    z = z;
                    strM = strM;
                    break;
                case 6:
                    str6 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str6);
                    i2 |= 64;
                    z = z;
                    strM = strM;
                    break;
                case 7:
                    str4 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str4);
                    i2 |= 128;
                    z = z;
                    strM = strM;
                    break;
                case 8:
                    iK = aVarB.k(serialDescriptor, 8);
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
                    str2 = (String) aVarB.n(serialDescriptor, 10, z1.f88597a, str2);
                    i2 |= 1024;
                    z = z;
                    strM = strM;
                    break;
                case 11:
                    additionalInfo = (AdditionalInfo) aVarB.n(serialDescriptor, 11, AdditionalInfo$$serializer.INSTANCE, additionalInfo);
                    i2 |= Barcode.FORMAT_PDF417;
                    z = z;
                    strM = strM;
                    break;
                case 12:
                    str = (String) aVarB.n(serialDescriptor, 12, z1.f88597a, str);
                    i2 |= 4096;
                    z = z;
                    strM = strM;
                    break;
                case 13:
                    quantityThresholdHalfCard = (QuantityThresholdHalfCard) aVarB.n(serialDescriptor, 13, QuantityThresholdHalfCard$$serializer.INSTANCE, quantityThresholdHalfCard);
                    i2 |= 8192;
                    z = z;
                    strM = strM;
                    break;
                case 14:
                    str5 = (String) aVarB.n(serialDescriptor, 14, z1.f88597a, str5);
                    i2 |= 16384;
                    z = z;
                    strM = strM;
                    break;
                case 15:
                    list = (List) aVarB.x(serialDescriptor, 15, (kotlinx.serialization.b) lazyArr[15].getF87262a(), list);
                    i2 |= MessageValidator.MAX_MESSAGE_LEN;
                    z = z;
                    strM = strM;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new l(i2, strM2, iK2, variation, z, strM, giftBagType, str6, str4, iK, str3, str2, additionalInfo, str, quantityThresholdHalfCard, str5, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        List list;
        l lVar = (l) obj;
        lVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = l.q;
        String str = lVar.f52273a;
        List list2 = lVar.p;
        String str2 = lVar.o;
        QuantityThresholdHalfCard quantityThresholdHalfCard = lVar.n;
        String str3 = lVar.f52284m;
        AdditionalInfo additionalInfo = lVar.f52283l;
        String str4 = lVar.f52282k;
        String str5 = lVar.f52281j;
        int i2 = lVar.f52280i;
        String str6 = lVar.f52279h;
        String str7 = lVar.f52278g;
        GiftBagType giftBagType = lVar.f52277f;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.u(1, lVar.b, serialDescriptor);
        bVarB.C(serialDescriptor, 2, Variation$$serializer.INSTANCE, lVar.f52274c);
        bVarB.y(serialDescriptor, 3, lVar.f52275d);
        bVarB.z(serialDescriptor, 4, lVar.f52276e);
        if (bVarB.o(serialDescriptor) || giftBagType != null) {
            bVarB.i(serialDescriptor, 5, (kotlinx.serialization.h) lazyArr[5].getF87262a(), giftBagType);
        }
        if (bVarB.o(serialDescriptor) || str7 != null) {
            bVarB.i(serialDescriptor, 6, z1.f88597a, str7);
        }
        if (bVarB.o(serialDescriptor) || str6 != null) {
            bVarB.i(serialDescriptor, 7, z1.f88597a, str6);
        }
        if (bVarB.o(serialDescriptor) || i2 != 0) {
            bVarB.u(8, i2, serialDescriptor);
        }
        if (bVarB.o(serialDescriptor) || str5 != null) {
            bVarB.i(serialDescriptor, 9, z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor) || str4 != null) {
            bVarB.i(serialDescriptor, 10, z1.f88597a, str4);
        }
        if (bVarB.o(serialDescriptor) || additionalInfo != null) {
            bVarB.i(serialDescriptor, 11, AdditionalInfo$$serializer.INSTANCE, additionalInfo);
        }
        if (bVarB.o(serialDescriptor) || str3 != null) {
            bVarB.i(serialDescriptor, 12, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor) || quantityThresholdHalfCard != null) {
            bVarB.i(serialDescriptor, 13, QuantityThresholdHalfCard$$serializer.INSTANCE, quantityThresholdHalfCard);
        }
        if (bVarB.o(serialDescriptor) || str2 != null) {
            bVarB.i(serialDescriptor, 14, z1.f88597a, str2);
        }
        if (!bVarB.o(serialDescriptor)) {
            list = list2;
            if (!Intrinsics.e(list, EmptyList.f87280a)) {
            }
            bVarB.c(serialDescriptor);
        }
        list = list2;
        bVarB.C(serialDescriptor, 15, (kotlinx.serialization.h) lazyArr[15].getF87262a(), list);
        bVarB.c(serialDescriptor);
    }
}
