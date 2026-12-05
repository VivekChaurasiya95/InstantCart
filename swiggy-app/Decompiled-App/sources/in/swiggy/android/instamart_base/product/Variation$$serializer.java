package in.swiggy.android.instamart_base.product;

import com.appsflyer.attribution.RequestError;
import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.instamart_base.utils.VegClassifier;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/instamart_base/product/Variation.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/instamart_base/product/Variation;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/instamart_base/product/Variation;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/instamart_base/product/Variation;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class Variation$$serializer implements f0 {

    @NotNull
    public static final Variation$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        Variation$$serializer variation$$serializer = new Variation$$serializer();
        INSTANCE = variation$$serializer;
        l1 l1Var = new l1("in.swiggy.android.instamart_base.product.Variation", variation$$serializer, 49);
        l1Var.k("itemId", false);
        l1Var.k("spinId", false);
        l1Var.k("storeId", false);
        l1Var.k("name", false);
        l1Var.k("quantityPrimaryDescription", false);
        l1Var.k("quantitySecondaryDescription", false);
        l1Var.k("subCategoryType", false);
        l1Var.k("brandName", false);
        l1Var.k("images", false);
        l1Var.k("mediaItems", false);
        l1Var.k("isListingVariant", false);
        l1Var.k("isSuperSaver", false);
        l1Var.k("price", false);
        l1Var.k("category", false);
        l1Var.k("dimension", false);
        l1Var.k("slotInfo", false);
        l1Var.k("cartConstraintsInfo", false);
        l1Var.k("weightInfo", false);
        l1Var.k("inStock", false);
        l1Var.k("couponLessOffers", false);
        l1Var.k("isStockLimited", false);
        l1Var.k("shipmentId", true);
        l1Var.k("shortDescription", true);
        l1Var.k("shipmentIdV2", true);
        l1Var.k("externalPharmacyItem", false);
        l1Var.k("isRxRequired", false);
        l1Var.k("isKycRequired", true);
        l1Var.k("rxTag", true);
        l1Var.k("healthTag", true);
        l1Var.k("defaultTag", true);
        l1Var.k("vegClassifier", true);
        l1Var.k("attributeTags", false);
        l1Var.k("isPrintItem", true);
        l1Var.k("printAttributes", true);
        l1Var.k("sla", true);
        l1Var.k("instamartProductRating", true);
        l1Var.k("isWishListed", true);
        l1Var.k("aiAttributeTags", true);
        l1Var.k("emiInfo", true);
        l1Var.k("offerPanels", true);
        l1Var.k("offerCallout", true);
        l1Var.k("stealDealInfo", true);
        l1Var.k("superCategory", true);
        l1Var.k("obdCallOut", true);
        l1Var.k("prebookInfo", true);
        l1Var.k("quantityLeftText", true);
        l1Var.k("isSwitchItem", true);
        l1Var.k("switchStyleAttributes", true);
        l1Var.k("styleAttributes", true);
        descriptor = l1Var;
    }

    private Variation$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = Variation.$childSerializers;
        z1 z1Var = z1.f88597a;
        h hVar = h.f88527a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, z1Var, lazyArr[8].getF87262a(), lazyArr[9].getF87262a(), hVar, hVar, Price$$serializer.INSTANCE, z1Var, Dimension$$serializer.INSTANCE, SlotInfo$$serializer.INSTANCE, CartConstraintsInfo$$serializer.INSTANCE, Weight$$serializer.INSTANCE, hVar, j.x((KSerializer) lazyArr[19].getF87262a()), hVar, j.x(z1Var), j.x(z1Var), j.x(z1Var), hVar, hVar, hVar, j.x(RxTag$$serializer.INSTANCE), j.x(HealthTag$$serializer.INSTANCE), j.x((KSerializer) lazyArr[29].getF87262a()), lazyArr[30].getF87262a(), j.x((KSerializer) lazyArr[31].getF87262a()), hVar, j.x(PrintAttributes$$serializer.INSTANCE), j.x(VariantSla$$serializer.INSTANCE), j.x(InstamartProductRating$$serializer.INSTANCE), hVar, j.x((KSerializer) lazyArr[37].getF87262a()), j.x(EmiInfo$$serializer.INSTANCE), lazyArr[39].getF87262a(), j.x((KSerializer) lazyArr[40].getF87262a()), j.x(StealDealInfo$$serializer.INSTANCE), j.x(z1Var), j.x(OBDCalloutInfo$$serializer.INSTANCE), j.x(PrebookInfo$$serializer.INSTANCE), j.x(z1Var), hVar, j.x(SwitchStyleAttributes$$serializer.INSTANCE), j.x(VariationStyleAttributes$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final Variation deserialize(@NotNull Decoder decoder) {
        int i2;
        int i3;
        int i4;
        int i5;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = Variation.$childSerializers;
        VariantSla variantSla = null;
        VariationStyleAttributes variationStyleAttributes = null;
        String str = null;
        PrebookInfo prebookInfo = null;
        InstamartProductRating instamartProductRating = null;
        OBDCalloutInfo oBDCalloutInfo = null;
        SwitchStyleAttributes switchStyleAttributes = null;
        int i6 = 0;
        List list = null;
        EmiInfo emiInfo = null;
        List list2 = null;
        List list3 = null;
        StealDealInfo stealDealInfo = null;
        String str2 = null;
        String strM = null;
        String strM2 = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        boolean z4 = false;
        String strM8 = null;
        boolean z5 = false;
        String strM9 = null;
        List list4 = null;
        List list5 = null;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        Price price = null;
        int i7 = 0;
        Dimension dimension = null;
        SlotInfo slotInfo = null;
        CartConstraintsInfo cartConstraintsInfo = null;
        boolean z9 = false;
        Weight weight = null;
        List list6 = null;
        String str3 = null;
        boolean z10 = false;
        String str4 = null;
        String str5 = null;
        RxTag rxTag = null;
        HealthTag healthTag = null;
        List list7 = null;
        VegClassifier vegClassifier = null;
        List list8 = null;
        PrintAttributes printAttributes = null;
        boolean z11 = false;
        while (z3) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    i2 = i7;
                    z3 = false;
                    str = str;
                    dimension = dimension;
                    i7 = i2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 0:
                    i2 = i7 | 1;
                    strM4 = aVarB.m(serialDescriptor, 0);
                    str = str;
                    dimension = dimension;
                    i7 = i2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 1:
                    variantSla = variantSla;
                    variationStyleAttributes = variationStyleAttributes;
                    instamartProductRating = instamartProductRating;
                    int i8 = i7;
                    dimension = dimension;
                    i2 = i8 | 2;
                    strM5 = aVarB.m(serialDescriptor, 1);
                    str = str;
                    dimension = dimension;
                    i7 = i2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 2:
                    int i9 = i7;
                    dimension = dimension;
                    i2 = i9 | 4;
                    strM6 = aVarB.m(serialDescriptor, 2);
                    str = str;
                    dimension = dimension;
                    i7 = i2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 3:
                    int i10 = i7;
                    dimension = dimension;
                    i2 = i10 | 8;
                    strM7 = aVarB.m(serialDescriptor, 3);
                    str = str;
                    dimension = dimension;
                    i7 = i2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 4:
                    int i11 = i7;
                    dimension = dimension;
                    i2 = i11 | 16;
                    strM8 = aVarB.m(serialDescriptor, 4);
                    str = str;
                    dimension = dimension;
                    i7 = i2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 5:
                    int i12 = i7;
                    dimension = dimension;
                    i2 = i12 | 32;
                    strM9 = aVarB.m(serialDescriptor, 5);
                    str = str;
                    dimension = dimension;
                    i7 = i2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 6:
                    int i13 = i7;
                    dimension = dimension;
                    strM = aVarB.m(serialDescriptor, 6);
                    i2 = i13 | 64;
                    str = str;
                    dimension = dimension;
                    i7 = i2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 7:
                    int i14 = i7;
                    dimension = dimension;
                    strM2 = aVarB.m(serialDescriptor, 7);
                    i2 = i14 | 128;
                    str = str;
                    dimension = dimension;
                    i7 = i2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 8:
                    int i15 = i7;
                    dimension = dimension;
                    List list9 = (List) aVarB.x(serialDescriptor, 8, (b) lazyArr[8].getF87262a(), list4);
                    i2 = i15 | 256;
                    list4 = list9;
                    str = str;
                    dimension = dimension;
                    i7 = i2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 9:
                    int i16 = i7;
                    dimension = dimension;
                    List list10 = (List) aVarB.x(serialDescriptor, 9, (b) lazyArr[9].getF87262a(), list5);
                    i2 = i16 | 512;
                    list5 = list10;
                    str = str;
                    dimension = dimension;
                    i7 = i2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 10:
                    int i17 = i7;
                    dimension = dimension;
                    z = aVarB.z(serialDescriptor, 10);
                    i2 = i17 | 1024;
                    str = str;
                    dimension = dimension;
                    i7 = i2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 11:
                    int i18 = i7;
                    dimension = dimension;
                    z2 = aVarB.z(serialDescriptor, 11);
                    i2 = i18 | Barcode.FORMAT_PDF417;
                    str = str;
                    dimension = dimension;
                    i7 = i2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 12:
                    int i19 = i7;
                    dimension = dimension;
                    i2 = i19 | 4096;
                    price = (Price) aVarB.x(serialDescriptor, 12, Price$$serializer.INSTANCE, price);
                    str = str;
                    dimension = dimension;
                    i7 = i2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 13:
                    variantSla = variantSla;
                    variationStyleAttributes = variationStyleAttributes;
                    instamartProductRating = instamartProductRating;
                    strM3 = aVarB.m(serialDescriptor, 13);
                    i3 = i7 | 8192;
                    i7 = i3;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 14:
                    variantSla = variantSla;
                    variationStyleAttributes = variationStyleAttributes;
                    instamartProductRating = instamartProductRating;
                    i7 |= 16384;
                    dimension = (Dimension) aVarB.x(serialDescriptor, 14, Dimension$$serializer.INSTANCE, dimension);
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 15:
                    SlotInfo slotInfo2 = (SlotInfo) aVarB.x(serialDescriptor, 15, SlotInfo$$serializer.INSTANCE, slotInfo);
                    i4 = i7 | MessageValidator.MAX_MESSAGE_LEN;
                    slotInfo = slotInfo2;
                    i7 = i4;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 16:
                    variantSla = variantSla;
                    variationStyleAttributes = variationStyleAttributes;
                    instamartProductRating = instamartProductRating;
                    CartConstraintsInfo cartConstraintsInfo2 = (CartConstraintsInfo) aVarB.x(serialDescriptor, 16, CartConstraintsInfo$$serializer.INSTANCE, cartConstraintsInfo);
                    i7 |= Streams.DEFAULT_BUFFER_SIZE;
                    cartConstraintsInfo = cartConstraintsInfo2;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 17:
                    i4 = i7 | 131072;
                    weight = (Weight) aVarB.x(serialDescriptor, 17, Weight$$serializer.INSTANCE, weight);
                    i7 = i4;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 18:
                    z4 = aVarB.z(serialDescriptor, 18);
                    i5 = 262144;
                    i3 = i7 | i5;
                    i7 = i3;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    i4 = i7 | 524288;
                    list6 = (List) aVarB.n(serialDescriptor, 19, (b) lazyArr[19].getF87262a(), list6);
                    i7 = i4;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 20:
                    z5 = aVarB.z(serialDescriptor, 20);
                    i5 = 1048576;
                    i3 = i7 | i5;
                    i7 = i3;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 21:
                    i4 = i7 | 2097152;
                    str3 = (String) aVarB.n(serialDescriptor, 21, z1.f88597a, str3);
                    i7 = i4;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 22:
                    i4 = i7 | 4194304;
                    str4 = (String) aVarB.n(serialDescriptor, 22, z1.f88597a, str4);
                    i7 = i4;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 23:
                    i4 = i7 | 8388608;
                    str5 = (String) aVarB.n(serialDescriptor, 23, z1.f88597a, str5);
                    i7 = i4;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 24:
                    z6 = aVarB.z(serialDescriptor, 24);
                    i5 = 16777216;
                    i3 = i7 | i5;
                    i7 = i3;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 25:
                    z7 = aVarB.z(serialDescriptor, 25);
                    i5 = 33554432;
                    i3 = i7 | i5;
                    i7 = i3;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 26:
                    z8 = aVarB.z(serialDescriptor, 26);
                    i5 = 67108864;
                    i3 = i7 | i5;
                    i7 = i3;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    i4 = i7 | 134217728;
                    rxTag = (RxTag) aVarB.n(serialDescriptor, 27, RxTag$$serializer.INSTANCE, rxTag);
                    i7 = i4;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 28:
                    i4 = i7 | 268435456;
                    healthTag = (HealthTag) aVarB.n(serialDescriptor, 28, HealthTag$$serializer.INSTANCE, healthTag);
                    i7 = i4;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 29:
                    i4 = i7 | 536870912;
                    list7 = (List) aVarB.n(serialDescriptor, 29, (b) lazyArr[29].getF87262a(), list7);
                    i7 = i4;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 30:
                    i4 = i7 | 1073741824;
                    vegClassifier = (VegClassifier) aVarB.x(serialDescriptor, 30, (b) lazyArr[30].getF87262a(), vegClassifier);
                    i7 = i4;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 31:
                    i4 = i7 | Integer.MIN_VALUE;
                    list8 = (List) aVarB.n(serialDescriptor, 31, (b) lazyArr[31].getF87262a(), list8);
                    i7 = i4;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 32:
                    variantSla = variantSla;
                    variationStyleAttributes = variationStyleAttributes;
                    instamartProductRating = instamartProductRating;
                    z9 = aVarB.z(serialDescriptor, 32);
                    i6 |= 1;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 33:
                    variationStyleAttributes = variationStyleAttributes;
                    instamartProductRating = instamartProductRating;
                    variantSla = variantSla;
                    i6 |= 2;
                    printAttributes = (PrintAttributes) aVarB.n(serialDescriptor, 33, PrintAttributes$$serializer.INSTANCE, printAttributes);
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 34:
                    variationStyleAttributes = variationStyleAttributes;
                    instamartProductRating = instamartProductRating;
                    variantSla = (VariantSla) aVarB.n(serialDescriptor, 34, VariantSla$$serializer.INSTANCE, variantSla);
                    i6 |= 4;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    variantSla = variantSla;
                    variationStyleAttributes = variationStyleAttributes;
                    i6 |= 8;
                    instamartProductRating = (InstamartProductRating) aVarB.n(serialDescriptor, 35, InstamartProductRating$$serializer.INSTANCE, instamartProductRating);
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 36:
                    z10 = aVarB.z(serialDescriptor, 36);
                    i6 |= 16;
                    variationStyleAttributes = variationStyleAttributes;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 37:
                    list = (List) aVarB.n(serialDescriptor, 37, (b) lazyArr[37].getF87262a(), list);
                    i6 |= 32;
                    variationStyleAttributes = variationStyleAttributes;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 38:
                    emiInfo = (EmiInfo) aVarB.n(serialDescriptor, 38, EmiInfo$$serializer.INSTANCE, emiInfo);
                    i6 |= 64;
                    variationStyleAttributes = variationStyleAttributes;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 39:
                    list2 = (List) aVarB.x(serialDescriptor, 39, (b) lazyArr[39].getF87262a(), list2);
                    i6 |= 128;
                    variationStyleAttributes = variationStyleAttributes;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 40:
                    list3 = (List) aVarB.n(serialDescriptor, 40, (b) lazyArr[40].getF87262a(), list3);
                    i6 |= 256;
                    variationStyleAttributes = variationStyleAttributes;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    stealDealInfo = (StealDealInfo) aVarB.n(serialDescriptor, 41, StealDealInfo$$serializer.INSTANCE, stealDealInfo);
                    i6 |= 512;
                    variationStyleAttributes = variationStyleAttributes;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 42:
                    str2 = (String) aVarB.n(serialDescriptor, 42, z1.f88597a, str2);
                    i6 |= 1024;
                    variationStyleAttributes = variationStyleAttributes;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 43:
                    oBDCalloutInfo = (OBDCalloutInfo) aVarB.n(serialDescriptor, 43, OBDCalloutInfo$$serializer.INSTANCE, oBDCalloutInfo);
                    i6 |= Barcode.FORMAT_PDF417;
                    variationStyleAttributes = variationStyleAttributes;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 44:
                    prebookInfo = (PrebookInfo) aVarB.n(serialDescriptor, 44, PrebookInfo$$serializer.INSTANCE, prebookInfo);
                    i6 |= 4096;
                    variationStyleAttributes = variationStyleAttributes;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 45:
                    str = (String) aVarB.n(serialDescriptor, 45, z1.f88597a, str);
                    i6 |= 8192;
                    variationStyleAttributes = variationStyleAttributes;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 46:
                    z11 = aVarB.z(serialDescriptor, 46);
                    i6 |= 16384;
                    variationStyleAttributes = variationStyleAttributes;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case 47:
                    switchStyleAttributes = (SwitchStyleAttributes) aVarB.n(serialDescriptor, 47, SwitchStyleAttributes$$serializer.INSTANCE, switchStyleAttributes);
                    i6 |= MessageValidator.MAX_MESSAGE_LEN;
                    variationStyleAttributes = variationStyleAttributes;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    variationStyleAttributes = (VariationStyleAttributes) aVarB.n(serialDescriptor, 48, VariationStyleAttributes$$serializer.INSTANCE, variationStyleAttributes);
                    i6 |= Streams.DEFAULT_BUFFER_SIZE;
                    variationStyleAttributes = variationStyleAttributes;
                    variantSla = variantSla;
                    instamartProductRating = instamartProductRating;
                    variationStyleAttributes = variationStyleAttributes;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        VariationStyleAttributes variationStyleAttributes2 = variationStyleAttributes;
        int i20 = i7;
        Dimension dimension2 = dimension;
        String str6 = str;
        List list11 = list4;
        aVarB.c(serialDescriptor);
        List list12 = list5;
        String str7 = str5;
        EmiInfo emiInfo2 = emiInfo;
        return new Variation(i20, i6, strM4, strM5, strM6, strM7, strM8, strM9, strM, strM2, list11, list12, z, z2, price, strM3, dimension2, slotInfo, cartConstraintsInfo, weight, z4, list6, z5, str3, str4, str7, z6, z7, z8, rxTag, healthTag, list7, vegClassifier, list8, z9, printAttributes, variantSla, instamartProductRating, z10, list, emiInfo2, list2, list3, stealDealInfo, str2, oBDCalloutInfo, prebookInfo, str6, z11, switchStyleAttributes, variationStyleAttributes2, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull Variation value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Variation.write$Self$instamart_base(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
