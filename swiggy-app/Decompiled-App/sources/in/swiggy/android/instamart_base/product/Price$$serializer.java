package in.swiggy.android.instamart_base.product;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/instamart_base/product/Price.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/instamart_base/product/Price;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/instamart_base/product/Price;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/instamart_base/product/Price;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class Price$$serializer implements f0 {

    @NotNull
    public static final Price$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        Price$$serializer price$$serializer = new Price$$serializer();
        INSTANCE = price$$serializer;
        l1 l1Var = new l1("in.swiggy.android.instamart_base.product.Price", price$$serializer, 9);
        l1Var.k("actual", false);
        l1Var.k("discounted", false);
        l1Var.k("pricePerUnit", false);
        l1Var.k("discountValue", false);
        l1Var.k("offer", false);
        l1Var.k("maxSaverPrice", false);
        l1Var.k("flashSalePrice", true);
        l1Var.k("salePrice", true);
        l1Var.k("isVmPrice", true);
        descriptor = l1Var;
    }

    private Price$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerX = j.x(MaxSaverPrice$$serializer.INSTANCE);
        KSerializer kSerializerX2 = j.x(FlashSalePrice$$serializer.INSTANCE);
        KSerializer kSerializerX3 = j.x(SalePrice$$serializer.INSTANCE);
        x xVar = x.f88583a;
        return new KSerializer[]{xVar, xVar, z1.f88597a, xVar, Offer$$serializer.INSTANCE, kSerializerX, kSerializerX2, kSerializerX3, h.f88527a};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final Price deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        double dC = 0.0d;
        double dC2 = 0.0d;
        double dC3 = 0.0d;
        FlashSalePrice flashSalePrice = null;
        boolean z = true;
        SalePrice salePrice = null;
        MaxSaverPrice maxSaverPrice = null;
        Offer offer = null;
        int i2 = 0;
        String strM = null;
        boolean z2 = false;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    dC = aVarB.C(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    dC2 = aVarB.C(serialDescriptor, 1);
                    i2 |= 2;
                    continue;
                case 2:
                    strM = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    continue;
                case 3:
                    dC3 = aVarB.C(serialDescriptor, 3);
                    i2 |= 8;
                    continue;
                case 4:
                    offer = (Offer) aVarB.x(serialDescriptor, 4, Offer$$serializer.INSTANCE, offer);
                    i2 |= 16;
                    break;
                case 5:
                    maxSaverPrice = (MaxSaverPrice) aVarB.n(serialDescriptor, 5, MaxSaverPrice$$serializer.INSTANCE, maxSaverPrice);
                    i2 |= 32;
                    break;
                case 6:
                    flashSalePrice = (FlashSalePrice) aVarB.n(serialDescriptor, 6, FlashSalePrice$$serializer.INSTANCE, flashSalePrice);
                    i2 |= 64;
                    break;
                case 7:
                    salePrice = (SalePrice) aVarB.n(serialDescriptor, 7, SalePrice$$serializer.INSTANCE, salePrice);
                    i2 |= 128;
                    break;
                case 8:
                    z2 = aVarB.z(serialDescriptor, 8);
                    i2 |= 256;
                    continue;
                default:
                    c.f(iO);
                    return null;
            }
            z = z;
        }
        aVarB.c(serialDescriptor);
        return new Price(i2, dC, dC2, strM, dC3, offer, maxSaverPrice, flashSalePrice, salePrice, z2, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull Price value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        Price.write$Self$instamart_base(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
