package in.swiggy.android.tejas.im.feature.listing.model;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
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
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/tejas/im/feature/listing/model/MartMenuVariation.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuVariation;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuVariation;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuVariation;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class MartMenuVariation$$serializer implements f0 {

    @NotNull
    public static final MartMenuVariation$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        MartMenuVariation$$serializer martMenuVariation$$serializer = new MartMenuVariation$$serializer();
        INSTANCE = martMenuVariation$$serializer;
        l1 l1Var = new l1("in.swiggy.android.tejas.im.feature.listing.model.MartMenuVariation", martMenuVariation$$serializer, 17);
        l1Var.k("id", false);
        l1Var.k("spin", false);
        l1Var.k("displayName", false);
        l1Var.k("weightInGrams", false);
        l1Var.k("volumetricWeight", false);
        l1Var.k("maxAllowedQuantity", false);
        l1Var.k("quantity", false);
        l1Var.k("images", false);
        l1Var.k("subCategoryType", false);
        l1Var.k("price", false);
        l1Var.k("meta", false);
        l1Var.k("dimensions", false);
        l1Var.k("inventory", false);
        l1Var.k("cartAllowedQuantity", false);
        l1Var.k("skuSlotInfo", false);
        l1Var.k("couponLessOffers", false);
        l1Var.k("attributeTags", false);
        descriptor = l1Var;
    }

    private MartMenuVariation$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = MartMenuVariation.$childSerializers;
        z1 z1Var = z1.f88597a;
        o0 o0Var = o0.f88561a;
        return new KSerializer[]{z1Var, z1Var, z1Var, o0Var, o0Var, o0Var, z1Var, lazyArr[7].getF87262a(), z1Var, MartMenuPrice$$serializer.INSTANCE, MartMenuMeta$$serializer.INSTANCE, MartMenuDimensions$$serializer.INSTANCE, MartMenuInventory$$serializer.INSTANCE, MartMenuCartAllowedQuantity$$serializer.INSTANCE, MartMenuSkuSlotInfo$$serializer.INSTANCE, j.x((KSerializer) lazyArr[15].getF87262a()), j.x((KSerializer) lazyArr[16].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final MartMenuVariation deserialize(@NotNull Decoder decoder) {
        int i2;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = MartMenuVariation.$childSerializers;
        MartMenuInventory martMenuInventory = null;
        MartMenuDimensions martMenuDimensions = null;
        MartMenuMeta martMenuMeta = null;
        MartMenuPrice martMenuPrice = null;
        MartMenuCartAllowedQuantity martMenuCartAllowedQuantity = null;
        List list = null;
        int i3 = 0;
        MartMenuSkuSlotInfo martMenuSkuSlotInfo = null;
        List list2 = null;
        List list3 = null;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        String strM = null;
        String strM2 = null;
        boolean z = true;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    iK2 = iK2;
                    z = false;
                    iK2 = iK2;
                    break;
                case 0:
                    iK = iK;
                    iK2 = iK2;
                    strM3 = aVarB.m(serialDescriptor, 0);
                    i3 |= 1;
                    iK = iK;
                    iK2 = iK2;
                    break;
                case 1:
                    strM4 = aVarB.m(serialDescriptor, 1);
                    i3 |= 2;
                    iK = iK;
                    break;
                case 2:
                    strM5 = aVarB.m(serialDescriptor, 2);
                    i3 |= 4;
                    iK = iK;
                    break;
                case 3:
                    iK = aVarB.k(serialDescriptor, 3);
                    i3 |= 8;
                    break;
                case 4:
                    iK2 = aVarB.k(serialDescriptor, 4);
                    i3 |= 16;
                    iK = iK;
                    break;
                case 5:
                    iK3 = aVarB.k(serialDescriptor, 5);
                    i3 |= 32;
                    iK = iK;
                    break;
                case 6:
                    strM = aVarB.m(serialDescriptor, 6);
                    i3 |= 64;
                    iK = iK;
                    break;
                case 7:
                    iK = iK;
                    iK2 = iK2;
                    list = (List) aVarB.x(serialDescriptor, 7, (b) lazyArr[7].getF87262a(), list);
                    i3 |= 128;
                    iK = iK;
                    iK2 = iK2;
                    break;
                case 8:
                    strM2 = aVarB.m(serialDescriptor, 8);
                    i3 |= 256;
                    iK = iK;
                    break;
                case 9:
                    iK = iK;
                    iK2 = iK2;
                    martMenuPrice = (MartMenuPrice) aVarB.x(serialDescriptor, 9, MartMenuPrice$$serializer.INSTANCE, martMenuPrice);
                    i3 |= 512;
                    iK = iK;
                    iK2 = iK2;
                    break;
                case 10:
                    iK = iK;
                    iK2 = iK2;
                    martMenuMeta = (MartMenuMeta) aVarB.x(serialDescriptor, 10, MartMenuMeta$$serializer.INSTANCE, martMenuMeta);
                    i3 |= 1024;
                    iK = iK;
                    iK2 = iK2;
                    break;
                case 11:
                    iK = iK;
                    iK2 = iK2;
                    martMenuDimensions = (MartMenuDimensions) aVarB.x(serialDescriptor, 11, MartMenuDimensions$$serializer.INSTANCE, martMenuDimensions);
                    i3 |= Barcode.FORMAT_PDF417;
                    iK = iK;
                    iK2 = iK2;
                    break;
                case 12:
                    iK = iK;
                    iK2 = iK2;
                    martMenuInventory = (MartMenuInventory) aVarB.x(serialDescriptor, 12, MartMenuInventory$$serializer.INSTANCE, martMenuInventory);
                    i3 |= 4096;
                    iK = iK;
                    iK2 = iK2;
                    break;
                case 13:
                    iK = iK;
                    iK2 = iK2;
                    martMenuCartAllowedQuantity = (MartMenuCartAllowedQuantity) aVarB.x(serialDescriptor, 13, MartMenuCartAllowedQuantity$$serializer.INSTANCE, martMenuCartAllowedQuantity);
                    i3 |= 8192;
                    iK = iK;
                    iK2 = iK2;
                    break;
                case 14:
                    iK = iK;
                    iK2 = iK2;
                    martMenuSkuSlotInfo = (MartMenuSkuSlotInfo) aVarB.x(serialDescriptor, 14, MartMenuSkuSlotInfo$$serializer.INSTANCE, martMenuSkuSlotInfo);
                    i3 |= 16384;
                    iK = iK;
                    iK2 = iK2;
                    break;
                case 15:
                    list2 = (List) aVarB.n(serialDescriptor, 15, (b) lazyArr[15].getF87262a(), list2);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    iK = iK;
                    iK2 = iK2;
                    break;
                case 16:
                    list3 = (List) aVarB.n(serialDescriptor, 16, (b) lazyArr[16].getF87262a(), list3);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    iK = iK;
                    iK2 = iK2;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new MartMenuVariation(i3, strM3, strM4, strM5, iK, iK2, iK3, strM, list, strM2, martMenuPrice, martMenuMeta, martMenuDimensions, martMenuInventory, martMenuCartAllowedQuantity, martMenuSkuSlotInfo, list2, list3, null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull MartMenuVariation value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        MartMenuVariation.write$Self$tejas(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
