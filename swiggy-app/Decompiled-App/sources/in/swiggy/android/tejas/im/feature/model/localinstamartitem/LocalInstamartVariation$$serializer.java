package in.swiggy.android.tejas.im.feature.model.localinstamartitem;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemCartAllowedQty;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemCartAllowedQty$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemDimension;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemDimension$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemInventory;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemInventory$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemMeta;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemMeta$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartPrintAttributes;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartPrintAttributes$$serializer;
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
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartVariation;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class LocalInstamartVariation$$serializer implements f0 {

    @NotNull
    public static final LocalInstamartVariation$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        LocalInstamartVariation$$serializer localInstamartVariation$$serializer = new LocalInstamartVariation$$serializer();
        INSTANCE = localInstamartVariation$$serializer;
        l1 l1Var = new l1("in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartVariation", localInstamartVariation$$serializer, 20);
        l1Var.k("default", false);
        l1Var.k("id", false);
        l1Var.k("displayName", true);
        l1Var.k("spin", true);
        l1Var.k("price", true);
        l1Var.k("quantity", true);
        l1Var.k("inventory", true);
        l1Var.k("cartAllowedQuantity", true);
        l1Var.k("maxAllowedQuantity", true);
        l1Var.k("weightInGrams", true);
        l1Var.k("subCategoryType", true);
        l1Var.k("dimensions", true);
        l1Var.k("meta", false);
        l1Var.k("images", false);
        l1Var.k("skuSlotInfo", true);
        l1Var.k("rxRequired", true);
        l1Var.k("externalPharmacyItem", true);
        l1Var.k("variationTags", true);
        l1Var.k("print_attributes", true);
        l1Var.k("customisation_details", true);
        descriptor = l1Var;
    }

    private LocalInstamartVariation$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = LocalInstamartVariation.$childSerializers;
        h hVar = h.f88527a;
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        KSerializer kSerializerX2 = j.x(z1Var);
        KSerializer kSerializerX3 = j.x(LocalInstamartPrice$$serializer.INSTANCE);
        KSerializer kSerializerX4 = j.x(z1Var);
        KSerializer kSerializerX5 = j.x(InstamartItemInventory$$serializer.INSTANCE);
        KSerializer kSerializerX6 = j.x(InstamartItemCartAllowedQty$$serializer.INSTANCE);
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{hVar, z1Var, kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, kSerializerX5, kSerializerX6, j.x(o0Var), j.x(o0Var), j.x(z1Var), j.x(InstamartItemDimension$$serializer.INSTANCE), j.x(InstamartItemMeta$$serializer.INSTANCE), j.x((KSerializer) lazyArr[13].getF87262a()), j.x(SkuSlotInfo$$serializer.INSTANCE), j.x(hVar), j.x(hVar), j.x((KSerializer) lazyArr[17].getF87262a()), j.x(InstamartPrintAttributes$$serializer.INSTANCE), j.x((KSerializer) lazyArr[19].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final LocalInstamartVariation deserialize(@NotNull Decoder decoder) {
        InstamartItemCartAllowedQty instamartItemCartAllowedQty;
        int i2;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = LocalInstamartVariation.$childSerializers;
        InstamartItemDimension instamartItemDimension = null;
        String str = null;
        Integer num = null;
        Integer num2 = null;
        InstamartItemMeta instamartItemMeta = null;
        InstamartItemCartAllowedQty instamartItemCartAllowedQty2 = null;
        int i3 = 0;
        List list = null;
        SkuSlotInfo skuSlotInfo = null;
        Boolean bool = null;
        Boolean bool2 = null;
        List list2 = null;
        InstamartPrintAttributes instamartPrintAttributes = null;
        List list3 = null;
        boolean z = true;
        boolean z2 = false;
        String strM = null;
        String str2 = null;
        String str3 = null;
        LocalInstamartPrice localInstamartPrice = null;
        String str4 = null;
        InstamartItemInventory instamartItemInventory = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    instamartItemDimension = instamartItemDimension;
                    break;
                case 0:
                    instamartItemCartAllowedQty = instamartItemCartAllowedQty2;
                    z2 = aVarB.z(serialDescriptor, 0);
                    i3 |= 1;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty;
                    instamartItemDimension = instamartItemDimension;
                    num2 = num2;
                    break;
                case 1:
                    instamartItemDimension = instamartItemDimension;
                    num2 = num2;
                    strM = aVarB.m(serialDescriptor, 1);
                    i3 |= 2;
                    instamartItemDimension = instamartItemDimension;
                    num2 = num2;
                    break;
                case 2:
                    instamartItemCartAllowedQty = instamartItemCartAllowedQty2;
                    str2 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str2);
                    i3 |= 4;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty;
                    instamartItemDimension = instamartItemDimension;
                    num2 = num2;
                    break;
                case 3:
                    instamartItemCartAllowedQty = instamartItemCartAllowedQty2;
                    str3 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str3);
                    i3 |= 8;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty;
                    instamartItemDimension = instamartItemDimension;
                    num2 = num2;
                    break;
                case 4:
                    instamartItemCartAllowedQty = instamartItemCartAllowedQty2;
                    localInstamartPrice = (LocalInstamartPrice) aVarB.n(serialDescriptor, 4, LocalInstamartPrice$$serializer.INSTANCE, localInstamartPrice);
                    i3 |= 16;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty;
                    instamartItemDimension = instamartItemDimension;
                    num2 = num2;
                    break;
                case 5:
                    instamartItemCartAllowedQty = instamartItemCartAllowedQty2;
                    str4 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str4);
                    i3 |= 32;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty;
                    instamartItemDimension = instamartItemDimension;
                    num2 = num2;
                    break;
                case 6:
                    instamartItemCartAllowedQty = instamartItemCartAllowedQty2;
                    instamartItemInventory = (InstamartItemInventory) aVarB.n(serialDescriptor, 6, InstamartItemInventory$$serializer.INSTANCE, instamartItemInventory);
                    i3 |= 64;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty;
                    instamartItemDimension = instamartItemDimension;
                    num2 = num2;
                    break;
                case 7:
                    instamartItemDimension = instamartItemDimension;
                    num2 = num2;
                    instamartItemCartAllowedQty2 = (InstamartItemCartAllowedQty) aVarB.n(serialDescriptor, 7, InstamartItemCartAllowedQty$$serializer.INSTANCE, instamartItemCartAllowedQty2);
                    i3 |= 128;
                    instamartItemDimension = instamartItemDimension;
                    num2 = num2;
                    break;
                case 8:
                    num2 = (Integer) aVarB.n(serialDescriptor, 8, o0.f88561a, num2);
                    i3 |= 256;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    instamartItemDimension = instamartItemDimension;
                    break;
                case 9:
                    num2 = num2;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    num = (Integer) aVarB.n(serialDescriptor, 9, o0.f88561a, num);
                    i3 |= 512;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    num2 = num2;
                    break;
                case 10:
                    num2 = num2;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    str = (String) aVarB.n(serialDescriptor, 10, z1.f88597a, str);
                    i3 |= 1024;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    num2 = num2;
                    break;
                case 11:
                    num2 = num2;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    instamartItemDimension = (InstamartItemDimension) aVarB.n(serialDescriptor, 11, InstamartItemDimension$$serializer.INSTANCE, instamartItemDimension);
                    i3 |= Barcode.FORMAT_PDF417;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    num2 = num2;
                    break;
                case 12:
                    num2 = num2;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    instamartItemMeta = (InstamartItemMeta) aVarB.n(serialDescriptor, 12, InstamartItemMeta$$serializer.INSTANCE, instamartItemMeta);
                    i3 |= 4096;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    num2 = num2;
                    break;
                case 13:
                    num2 = num2;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    list = (List) aVarB.n(serialDescriptor, 13, (b) lazyArr[13].getF87262a(), list);
                    i3 |= 8192;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    num2 = num2;
                    break;
                case 14:
                    num2 = num2;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    skuSlotInfo = (SkuSlotInfo) aVarB.n(serialDescriptor, 14, SkuSlotInfo$$serializer.INSTANCE, skuSlotInfo);
                    i3 |= 16384;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    num2 = num2;
                    break;
                case 15:
                    bool = (Boolean) aVarB.n(serialDescriptor, 15, h.f88527a, bool);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    num2 = num2;
                    break;
                case 16:
                    bool2 = (Boolean) aVarB.n(serialDescriptor, 16, h.f88527a, bool2);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    num2 = num2;
                    break;
                case 17:
                    list2 = (List) aVarB.n(serialDescriptor, 17, (b) lazyArr[17].getF87262a(), list2);
                    i2 = 131072;
                    i3 |= i2;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    num2 = num2;
                    break;
                case 18:
                    instamartPrintAttributes = (InstamartPrintAttributes) aVarB.n(serialDescriptor, 18, InstamartPrintAttributes$$serializer.INSTANCE, instamartPrintAttributes);
                    i2 = 262144;
                    i3 |= i2;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    num2 = num2;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    list3 = (List) aVarB.n(serialDescriptor, 19, (b) lazyArr[19].getF87262a(), list3);
                    i2 = 524288;
                    i3 |= i2;
                    instamartItemCartAllowedQty2 = instamartItemCartAllowedQty2;
                    num2 = num2;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        InstamartItemDimension instamartItemDimension2 = instamartItemDimension;
        InstamartItemCartAllowedQty instamartItemCartAllowedQty3 = instamartItemCartAllowedQty2;
        String str5 = str2;
        aVarB.c(serialDescriptor);
        List list4 = list2;
        List list5 = list3;
        InstamartItemInventory instamartItemInventory2 = instamartItemInventory;
        Boolean bool3 = bool2;
        return new LocalInstamartVariation(i3, z2, strM, str5, str3, localInstamartPrice, str4, instamartItemInventory2, instamartItemCartAllowedQty3, num2, num, str, instamartItemDimension2, instamartItemMeta, list, skuSlotInfo, bool, bool3, list4, instamartPrintAttributes, list5, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull LocalInstamartVariation value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        LocalInstamartVariation.write$Self$tejas(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
