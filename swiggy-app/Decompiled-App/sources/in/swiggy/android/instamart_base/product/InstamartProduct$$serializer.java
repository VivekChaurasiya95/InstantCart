package in.swiggy.android.instamart_base.product;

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
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/instamart_base/product/InstamartProduct.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/instamart_base/product/InstamartProduct;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/instamart_base/product/InstamartProduct;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/instamart_base/product/InstamartProduct;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class InstamartProduct$$serializer implements f0 {

    @NotNull
    public static final InstamartProduct$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        InstamartProduct$$serializer instamartProduct$$serializer = new InstamartProduct$$serializer();
        INSTANCE = instamartProduct$$serializer;
        l1 l1Var = new l1("in.swiggy.android.instamart_base.product.InstamartProduct", instamartProduct$$serializer, 17);
        l1Var.k("productId", false);
        l1Var.k("displayName", false);
        l1Var.k("brand", false);
        l1Var.k("listingVariantInfo", false);
        l1Var.k("variations", false);
        l1Var.k("sourcingInfo", false);
        l1Var.k("badges", false);
        l1Var.k("inStock", false);
        l1Var.k("isAvailable", false);
        l1Var.k("showQuantity", false);
        l1Var.k("parentProductId", true);
        l1Var.k("uniqueItemId", true);
        l1Var.k("imageBackground", true);
        l1Var.k("viewSimilarCta", true);
        l1Var.k("callouts", true);
        l1Var.k("overlayImageText", true);
        l1Var.k("itemCustomization", true);
        descriptor = l1Var;
    }

    private InstamartProduct$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = InstamartProduct.$childSerializers;
        z1 z1Var = z1.f88597a;
        h hVar = h.f88527a;
        return new KSerializer[]{z1Var, z1Var, z1Var, j.x(ListingVariantInfo$$serializer.INSTANCE), lazyArr[4].getF87262a(), z1Var, lazyArr[6].getF87262a(), hVar, hVar, hVar, j.x(z1Var), z1Var, j.x(BackgroundGradient$$serializer.INSTANCE), j.x(Cta$$serializer.INSTANCE), lazyArr[14].getF87262a(), z1Var, j.x(ItemCustomization$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final InstamartProduct deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = InstamartProduct.$childSerializers;
        ItemCustomization itemCustomization = null;
        List list = null;
        Cta cta = null;
        BackgroundGradient backgroundGradient = null;
        boolean z = true;
        String str = null;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        ListingVariantInfo listingVariantInfo = null;
        List list2 = null;
        String strM4 = null;
        List list3 = null;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        String strM5 = null;
        String strM6 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    strM = strM;
                    z = false;
                    strM = strM;
                    break;
                case 0:
                    i2 |= 1;
                    strM = aVarB.m(serialDescriptor, 0);
                    z = z;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    z = z;
                    break;
                case 2:
                    strM3 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    z = z;
                    break;
                case 3:
                    listingVariantInfo = (ListingVariantInfo) aVarB.n(serialDescriptor, 3, ListingVariantInfo$$serializer.INSTANCE, listingVariantInfo);
                    i2 |= 8;
                    z = z;
                    strM = strM;
                    break;
                case 4:
                    list2 = (List) aVarB.x(serialDescriptor, 4, (b) lazyArr[4].getF87262a(), list2);
                    i2 |= 16;
                    z = z;
                    strM = strM;
                    break;
                case 5:
                    strM4 = aVarB.m(serialDescriptor, 5);
                    i2 |= 32;
                    z = z;
                    break;
                case 6:
                    list3 = (List) aVarB.x(serialDescriptor, 6, (b) lazyArr[6].getF87262a(), list3);
                    i2 |= 64;
                    z = z;
                    strM = strM;
                    break;
                case 7:
                    z2 = aVarB.z(serialDescriptor, 7);
                    i2 |= 128;
                    z = z;
                    break;
                case 8:
                    z3 = aVarB.z(serialDescriptor, 8);
                    i2 |= 256;
                    z = z;
                    break;
                case 9:
                    z4 = aVarB.z(serialDescriptor, 9);
                    i2 |= 512;
                    z = z;
                    break;
                case 10:
                    str = (String) aVarB.n(serialDescriptor, 10, z1.f88597a, str);
                    i2 |= 1024;
                    z = z;
                    strM = strM;
                    break;
                case 11:
                    strM5 = aVarB.m(serialDescriptor, 11);
                    i2 |= Barcode.FORMAT_PDF417;
                    z = z;
                    break;
                case 12:
                    backgroundGradient = (BackgroundGradient) aVarB.n(serialDescriptor, 12, BackgroundGradient$$serializer.INSTANCE, backgroundGradient);
                    i2 |= 4096;
                    z = z;
                    strM = strM;
                    break;
                case 13:
                    cta = (Cta) aVarB.n(serialDescriptor, 13, Cta$$serializer.INSTANCE, cta);
                    i2 |= 8192;
                    z = z;
                    strM = strM;
                    break;
                case 14:
                    list = (List) aVarB.x(serialDescriptor, 14, (b) lazyArr[14].getF87262a(), list);
                    i2 |= 16384;
                    z = z;
                    strM = strM;
                    break;
                case 15:
                    strM6 = aVarB.m(serialDescriptor, 15);
                    i2 |= MessageValidator.MAX_MESSAGE_LEN;
                    z = z;
                    break;
                case 16:
                    itemCustomization = (ItemCustomization) aVarB.n(serialDescriptor, 16, ItemCustomization$$serializer.INSTANCE, itemCustomization);
                    i2 |= Streams.DEFAULT_BUFFER_SIZE;
                    z = z;
                    strM = strM;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new InstamartProduct(i2, strM, strM2, strM3, listingVariantInfo, list2, strM4, list3, z2, z3, z4, str, strM5, backgroundGradient, cta, list, strM6, itemCustomization, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull InstamartProduct value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        InstamartProduct.write$Self$instamart_base(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
