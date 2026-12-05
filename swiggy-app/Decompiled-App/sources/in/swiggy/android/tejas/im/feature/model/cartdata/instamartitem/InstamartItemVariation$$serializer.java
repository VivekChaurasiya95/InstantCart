package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import com.facebook.appevents.j;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.internal.c;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.SkuSlotInfo;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.SkuSlotInfo$$serializer;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemVariation.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemVariation;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemVariation;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemVariation;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class InstamartItemVariation$$serializer implements f0 {

    @NotNull
    public static final InstamartItemVariation$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        InstamartItemVariation$$serializer instamartItemVariation$$serializer = new InstamartItemVariation$$serializer();
        INSTANCE = instamartItemVariation$$serializer;
        l1 l1Var = new l1("in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemVariation", instamartItemVariation$$serializer, 35);
        l1Var.k("id", true);
        l1Var.k("tax_code", true);
        l1Var.k("commission_code", true);
        l1Var.k("hsn_code", true);
        l1Var.k("display_name", true);
        l1Var.k("spin", true);
        l1Var.k("images", true);
        l1Var.k("mediasList", true);
        l1Var.k("price", true);
        l1Var.k(FirebaseAnalytics.Param.DISCOUNT, true);
        l1Var.k("quantity", true);
        l1Var.k("meta_for_pd", true);
        l1Var.k("meta", true);
        l1Var.k("tags", true);
        l1Var.k("inventory", true);
        l1Var.k("cart_allowed_quantity", true);
        l1Var.k("max_allowed_quantity", true);
        l1Var.k("weight_in_grams", true);
        l1Var.k("sub_category_type_max_allowed_quantity", true);
        l1Var.k("sub_category_type", true);
        l1Var.k("dimensions", true);
        l1Var.k("category", true);
        l1Var.k("super_category", true);
        l1Var.k("skuSlotInfo", true);
        l1Var.k("default", true);
        l1Var.k("sku_quantity_with_combo", true);
        l1Var.k("sku_secondary_quantity", true);
        l1Var.k("coupon_less_offers", true);
        l1Var.k("rx_required", true);
        l1Var.k("external_pharmacy_item", true);
        l1Var.k("variation_tags", true);
        l1Var.k("attribute_tags", true);
        l1Var.k("print_attributes", true);
        l1Var.k("print_item", true);
        l1Var.k("customisation_details", true);
        descriptor = l1Var;
    }

    private InstamartItemVariation$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = InstamartItemVariation.$childSerializers;
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        KSerializer kSerializerX2 = j.x(z1Var);
        KSerializer kSerializerX3 = j.x(z1Var);
        KSerializer kSerializerX4 = j.x(z1Var);
        KSerializer kSerializerX5 = j.x(z1Var);
        KSerializer kSerializerX6 = j.x(z1Var);
        KSerializer kSerializerX7 = j.x((KSerializer) lazyArr[6].getF87262a());
        KSerializer kSerializerX8 = j.x((KSerializer) lazyArr[7].getF87262a());
        KSerializer kSerializerX9 = j.x(InstamartItemPrice$$serializer.INSTANCE);
        KSerializer kSerializerX10 = j.x(z1Var);
        KSerializer kSerializerX11 = j.x(z1Var);
        KSerializer kSerializerX12 = j.x(z1Var);
        KSerializer kSerializerX13 = j.x(InstamartItemMeta$$serializer.INSTANCE);
        KSerializer kSerializerX14 = j.x((KSerializer) lazyArr[13].getF87262a());
        KSerializer kSerializerX15 = j.x(InstamartItemInventory$$serializer.INSTANCE);
        KSerializer kSerializerX16 = j.x(InstamartItemCartAllowedQty$$serializer.INSTANCE);
        o0 o0Var = o0.f88561a;
        KSerializer kSerializerX17 = j.x(o0Var);
        KSerializer kSerializerX18 = j.x(o0Var);
        KSerializer kSerializerX19 = j.x(o0Var);
        KSerializer kSerializerX20 = j.x(z1Var);
        KSerializer kSerializerX21 = j.x(InstamartItemDimension$$serializer.INSTANCE);
        KSerializer kSerializerX22 = j.x(z1Var);
        KSerializer kSerializerX23 = j.x(z1Var);
        KSerializer kSerializerX24 = j.x(SkuSlotInfo$$serializer.INSTANCE);
        h hVar = h.f88527a;
        return new KSerializer[]{kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, kSerializerX5, kSerializerX6, kSerializerX7, kSerializerX8, kSerializerX9, kSerializerX10, kSerializerX11, kSerializerX12, kSerializerX13, kSerializerX14, kSerializerX15, kSerializerX16, kSerializerX17, kSerializerX18, kSerializerX19, kSerializerX20, kSerializerX21, kSerializerX22, kSerializerX23, kSerializerX24, j.x(hVar), j.x(z1Var), j.x(z1Var), j.x((KSerializer) lazyArr[27].getF87262a()), j.x(hVar), j.x(hVar), j.x((KSerializer) lazyArr[30].getF87262a()), j.x((KSerializer) lazyArr[31].getF87262a()), j.x(InstamartPrintAttributes$$serializer.INSTANCE), j.x(hVar), j.x((KSerializer) lazyArr[34].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final InstamartItemVariation deserialize(@NotNull Decoder decoder) {
        String str;
        int i2;
        int i3;
        String str2;
        int i4;
        int i5;
        int i6;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = InstamartItemVariation.$childSerializers;
        SkuSlotInfo skuSlotInfo = null;
        String str3 = null;
        String str4 = null;
        List list = null;
        Boolean bool = null;
        Boolean bool2 = null;
        List list2 = null;
        String str5 = null;
        String str6 = null;
        Boolean bool3 = null;
        Boolean bool4 = null;
        List list3 = null;
        List list4 = null;
        InstamartPrintAttributes instamartPrintAttributes = null;
        boolean z = true;
        int i7 = 0;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        List list5 = null;
        List list6 = null;
        InstamartItemPrice instamartItemPrice = null;
        String str13 = null;
        String str14 = null;
        String str15 = null;
        InstamartItemMeta instamartItemMeta = null;
        List list7 = null;
        int i8 = 0;
        InstamartItemInventory instamartItemInventory = null;
        InstamartItemCartAllowedQty instamartItemCartAllowedQty = null;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        String str16 = null;
        InstamartItemDimension instamartItemDimension = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    str3 = str3;
                    list6 = list6;
                    list = list;
                    i8 = i8;
                    z = false;
                    str = str8;
                    skuSlotInfo = skuSlotInfo;
                    str7 = str7;
                    str4 = str4;
                    str8 = str;
                    str3 = str3;
                    break;
                case 0:
                    skuSlotInfo = skuSlotInfo;
                    str3 = str3;
                    String str17 = str4;
                    int i9 = i8 | 1;
                    list6 = list6;
                    str = str8;
                    list = list;
                    str7 = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str7);
                    i8 = i9;
                    str4 = str17;
                    skuSlotInfo = skuSlotInfo;
                    str8 = str;
                    str3 = str3;
                    break;
                case 1:
                    skuSlotInfo = skuSlotInfo;
                    str3 = str3;
                    list6 = list6;
                    str9 = str9;
                    list = list;
                    str4 = str4;
                    str = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str8);
                    i8 |= 2;
                    skuSlotInfo = skuSlotInfo;
                    str8 = str;
                    str3 = str3;
                    break;
                case 2:
                    i2 = i8 | 4;
                    str9 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str9);
                    list6 = list6;
                    str = str8;
                    list = list;
                    str4 = str4;
                    skuSlotInfo = skuSlotInfo;
                    i8 = i2;
                    str8 = str;
                    str3 = str3;
                    break;
                case 3:
                    i2 = i8 | 8;
                    str10 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str10);
                    list6 = list6;
                    str = str8;
                    list = list;
                    str4 = str4;
                    skuSlotInfo = skuSlotInfo;
                    i8 = i2;
                    str8 = str;
                    str3 = str3;
                    break;
                case 4:
                    i2 = i8 | 16;
                    str11 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str11);
                    list6 = list6;
                    str = str8;
                    list = list;
                    str4 = str4;
                    skuSlotInfo = skuSlotInfo;
                    i8 = i2;
                    str8 = str;
                    str3 = str3;
                    break;
                case 5:
                    i2 = i8 | 32;
                    str12 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str12);
                    list6 = list6;
                    str = str8;
                    list = list;
                    str4 = str4;
                    skuSlotInfo = skuSlotInfo;
                    i8 = i2;
                    str8 = str;
                    str3 = str3;
                    break;
                case 6:
                    i2 = i8 | 64;
                    list5 = (List) aVarB.n(serialDescriptor, 6, (b) lazyArr[6].getF87262a(), list5);
                    list6 = list6;
                    str = str8;
                    list = list;
                    str4 = str4;
                    skuSlotInfo = skuSlotInfo;
                    i8 = i2;
                    str8 = str;
                    str3 = str3;
                    break;
                case 7:
                    List list8 = (List) aVarB.n(serialDescriptor, 7, (b) lazyArr[7].getF87262a(), list6);
                    i3 = i8 | 128;
                    list6 = list8;
                    str = str8;
                    list = list;
                    str4 = str4;
                    i8 = i3;
                    skuSlotInfo = skuSlotInfo;
                    str8 = str;
                    str3 = str3;
                    break;
                case 8:
                    skuSlotInfo = skuSlotInfo;
                    str3 = str3;
                    str4 = str4;
                    int i10 = i8;
                    list = list;
                    i2 = i10 | 256;
                    instamartItemPrice = (InstamartItemPrice) aVarB.n(serialDescriptor, 8, InstamartItemPrice$$serializer.INSTANCE, instamartItemPrice);
                    str = str8;
                    list = list;
                    str4 = str4;
                    skuSlotInfo = skuSlotInfo;
                    i8 = i2;
                    str8 = str;
                    str3 = str3;
                    break;
                case 9:
                    i3 = i8 | 512;
                    str13 = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str13);
                    str = str8;
                    list = list;
                    str4 = str4;
                    i8 = i3;
                    skuSlotInfo = skuSlotInfo;
                    str8 = str;
                    str3 = str3;
                    break;
                case 10:
                    skuSlotInfo = skuSlotInfo;
                    str3 = str3;
                    str4 = str4;
                    int i11 = i8;
                    list = list;
                    i2 = i11 | 1024;
                    str14 = (String) aVarB.n(serialDescriptor, 10, z1.f88597a, str14);
                    str = str8;
                    list = list;
                    str4 = str4;
                    skuSlotInfo = skuSlotInfo;
                    i8 = i2;
                    str8 = str;
                    str3 = str3;
                    break;
                case 11:
                    skuSlotInfo = skuSlotInfo;
                    str3 = str3;
                    str4 = str4;
                    int i12 = i8;
                    list = list;
                    String str18 = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str15);
                    i2 = i12 | Barcode.FORMAT_PDF417;
                    str15 = str18;
                    str = str8;
                    list = list;
                    str4 = str4;
                    skuSlotInfo = skuSlotInfo;
                    i8 = i2;
                    str8 = str;
                    str3 = str3;
                    break;
                case 12:
                    skuSlotInfo = skuSlotInfo;
                    str3 = str3;
                    str4 = str4;
                    int i13 = i8;
                    list = list;
                    i2 = i13 | 4096;
                    instamartItemMeta = (InstamartItemMeta) aVarB.n(serialDescriptor, 12, InstamartItemMeta$$serializer.INSTANCE, instamartItemMeta);
                    str = str8;
                    list = list;
                    str4 = str4;
                    skuSlotInfo = skuSlotInfo;
                    i8 = i2;
                    str8 = str;
                    str3 = str3;
                    break;
                case 13:
                    skuSlotInfo = skuSlotInfo;
                    str3 = str3;
                    str4 = str4;
                    int i14 = i8;
                    list = list;
                    i2 = i14 | 8192;
                    list7 = (List) aVarB.n(serialDescriptor, 13, (b) lazyArr[13].getF87262a(), list7);
                    str = str8;
                    list = list;
                    str4 = str4;
                    skuSlotInfo = skuSlotInfo;
                    i8 = i2;
                    str8 = str;
                    str3 = str3;
                    break;
                case 14:
                    str2 = str4;
                    i4 = i8 | 16384;
                    instamartItemInventory = (InstamartItemInventory) aVarB.n(serialDescriptor, 14, InstamartItemInventory$$serializer.INSTANCE, instamartItemInventory);
                    i8 = i4;
                    str = str8;
                    str4 = str2;
                    skuSlotInfo = skuSlotInfo;
                    str8 = str;
                    str3 = str3;
                    break;
                case 15:
                    str2 = str4;
                    InstamartItemCartAllowedQty instamartItemCartAllowedQty2 = (InstamartItemCartAllowedQty) aVarB.n(serialDescriptor, 15, InstamartItemCartAllowedQty$$serializer.INSTANCE, instamartItemCartAllowedQty);
                    i4 = i8 | MessageValidator.MAX_MESSAGE_LEN;
                    instamartItemCartAllowedQty = instamartItemCartAllowedQty2;
                    i8 = i4;
                    str = str8;
                    str4 = str2;
                    skuSlotInfo = skuSlotInfo;
                    str8 = str;
                    str3 = str3;
                    break;
                case 16:
                    str2 = str4;
                    Integer num4 = (Integer) aVarB.n(serialDescriptor, 16, o0.f88561a, num);
                    i4 = i8 | Streams.DEFAULT_BUFFER_SIZE;
                    num = num4;
                    i8 = i4;
                    str = str8;
                    str4 = str2;
                    skuSlotInfo = skuSlotInfo;
                    str8 = str;
                    str3 = str3;
                    break;
                case 17:
                    str2 = str4;
                    i4 = i8 | 131072;
                    num2 = (Integer) aVarB.n(serialDescriptor, 17, o0.f88561a, num2);
                    i8 = i4;
                    str = str8;
                    str4 = str2;
                    skuSlotInfo = skuSlotInfo;
                    str8 = str;
                    str3 = str3;
                    break;
                case 18:
                    str2 = str4;
                    i4 = i8 | 262144;
                    num3 = (Integer) aVarB.n(serialDescriptor, 18, o0.f88561a, num3);
                    i8 = i4;
                    str = str8;
                    str4 = str2;
                    skuSlotInfo = skuSlotInfo;
                    str8 = str;
                    str3 = str3;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    str2 = str4;
                    i4 = i8 | 524288;
                    str16 = (String) aVarB.n(serialDescriptor, 19, z1.f88597a, str16);
                    i8 = i4;
                    str = str8;
                    str4 = str2;
                    skuSlotInfo = skuSlotInfo;
                    str8 = str;
                    str3 = str3;
                    break;
                case 20:
                    str2 = str4;
                    i4 = i8 | 1048576;
                    instamartItemDimension = (InstamartItemDimension) aVarB.n(serialDescriptor, 20, InstamartItemDimension$$serializer.INSTANCE, instamartItemDimension);
                    i8 = i4;
                    str = str8;
                    str4 = str2;
                    skuSlotInfo = skuSlotInfo;
                    str8 = str;
                    str3 = str3;
                    break;
                case 21:
                    skuSlotInfo = skuSlotInfo;
                    str3 = str3;
                    str4 = (String) aVarB.n(serialDescriptor, 21, z1.f88597a, str4);
                    i8 |= 2097152;
                    str = str8;
                    skuSlotInfo = skuSlotInfo;
                    str8 = str;
                    str3 = str3;
                    break;
                case 22:
                    str2 = str4;
                    skuSlotInfo = skuSlotInfo;
                    i8 |= 4194304;
                    str3 = (String) aVarB.n(serialDescriptor, 22, z1.f88597a, str3);
                    str = str8;
                    str4 = str2;
                    skuSlotInfo = skuSlotInfo;
                    str8 = str;
                    str3 = str3;
                    break;
                case 23:
                    skuSlotInfo = (SkuSlotInfo) aVarB.n(serialDescriptor, 23, SkuSlotInfo$$serializer.INSTANCE, skuSlotInfo);
                    i5 = 8388608;
                    i8 |= i5;
                    str = str8;
                    str4 = str4;
                    str8 = str;
                    str3 = str3;
                    break;
                case 24:
                    bool = (Boolean) aVarB.n(serialDescriptor, 24, h.f88527a, bool);
                    i5 = 16777216;
                    i8 |= i5;
                    str = str8;
                    str4 = str4;
                    str8 = str;
                    str3 = str3;
                    break;
                case 25:
                    str5 = (String) aVarB.n(serialDescriptor, 25, z1.f88597a, str5);
                    i5 = 33554432;
                    i8 |= i5;
                    str = str8;
                    str4 = str4;
                    str8 = str;
                    str3 = str3;
                    break;
                case 26:
                    str6 = (String) aVarB.n(serialDescriptor, 26, z1.f88597a, str6);
                    i5 = 67108864;
                    i8 |= i5;
                    str = str8;
                    str4 = str4;
                    str8 = str;
                    str3 = str3;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    list2 = (List) aVarB.n(serialDescriptor, 27, (b) lazyArr[27].getF87262a(), list2);
                    i5 = 134217728;
                    i8 |= i5;
                    str = str8;
                    str4 = str4;
                    str8 = str;
                    str3 = str3;
                    break;
                case 28:
                    bool3 = (Boolean) aVarB.n(serialDescriptor, 28, h.f88527a, bool3);
                    i5 = 268435456;
                    i8 |= i5;
                    str = str8;
                    str4 = str4;
                    str8 = str;
                    str3 = str3;
                    break;
                case 29:
                    bool4 = (Boolean) aVarB.n(serialDescriptor, 29, h.f88527a, bool4);
                    i5 = 536870912;
                    i8 |= i5;
                    str = str8;
                    str4 = str4;
                    str8 = str;
                    str3 = str3;
                    break;
                case 30:
                    list3 = (List) aVarB.n(serialDescriptor, 30, (b) lazyArr[30].getF87262a(), list3);
                    i5 = 1073741824;
                    i8 |= i5;
                    str = str8;
                    str4 = str4;
                    str8 = str;
                    str3 = str3;
                    break;
                case 31:
                    list4 = (List) aVarB.n(serialDescriptor, 31, (b) lazyArr[31].getF87262a(), list4);
                    i5 = Integer.MIN_VALUE;
                    i8 |= i5;
                    str = str8;
                    str4 = str4;
                    str8 = str;
                    str3 = str3;
                    break;
                case 32:
                    instamartPrintAttributes = (InstamartPrintAttributes) aVarB.n(serialDescriptor, 32, InstamartPrintAttributes$$serializer.INSTANCE, instamartPrintAttributes);
                    i6 = i7 | 1;
                    i7 = i6;
                    str = str8;
                    str4 = str4;
                    str8 = str;
                    str3 = str3;
                    break;
                case 33:
                    bool2 = (Boolean) aVarB.n(serialDescriptor, 33, h.f88527a, bool2);
                    i6 = i7 | 2;
                    i7 = i6;
                    str = str8;
                    str4 = str4;
                    str8 = str;
                    str3 = str3;
                    break;
                case 34:
                    list = (List) aVarB.n(serialDescriptor, 34, (b) lazyArr[34].getF87262a(), list);
                    i6 = i7 | 4;
                    i7 = i6;
                    str = str8;
                    str4 = str4;
                    str8 = str;
                    str3 = str3;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        int i15 = i8;
        List list9 = list;
        SkuSlotInfo skuSlotInfo2 = skuSlotInfo;
        String str19 = str4;
        String str20 = str7;
        String str21 = str8;
        String str22 = str9;
        aVarB.c(serialDescriptor);
        String str23 = str14;
        InstamartItemDimension instamartItemDimension2 = instamartItemDimension;
        List list10 = list4;
        return new InstamartItemVariation(i15, i7, str20, str21, str22, str10, str11, str12, list5, list6, instamartItemPrice, str13, str23, str15, instamartItemMeta, list7, instamartItemInventory, instamartItemCartAllowedQty, num, num2, num3, str16, instamartItemDimension2, str19, str3, skuSlotInfo2, bool, str5, str6, list2, bool3, bool4, list3, list10, instamartPrintAttributes, bool2, list9, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull InstamartItemVariation value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        InstamartItemVariation.write$Self$tejas(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
