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
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/instamart_base/product/FlashSalePrice.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/instamart_base/product/FlashSalePrice;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/instamart_base/product/FlashSalePrice;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/instamart_base/product/FlashSalePrice;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class FlashSalePrice$$serializer implements f0 {

    @NotNull
    public static final FlashSalePrice$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        FlashSalePrice$$serializer flashSalePrice$$serializer = new FlashSalePrice$$serializer();
        INSTANCE = flashSalePrice$$serializer;
        l1 l1Var = new l1("in.swiggy.android.instamart_base.product.FlashSalePrice", flashSalePrice$$serializer, 9);
        l1Var.k("flashSalePrice", false);
        l1Var.k("nonFlashSalePrice", false);
        l1Var.k("listingDescription", false);
        l1Var.k("halfCardText", false);
        l1Var.k("nonFlashSaleUnitLevelPrice", false);
        l1Var.k("redemptionUnits", false);
        l1Var.k("itemSubText", true);
        l1Var.k("flashSaleEndTime", true);
        l1Var.k("halfCardTitleText", true);
        descriptor = l1Var;
    }

    private FlashSalePrice$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        KSerializer kSerializerX2 = j.x(z1Var);
        KSerializer kSerializerX3 = j.x(z1Var);
        x xVar = x.f88583a;
        return new KSerializer[]{xVar, xVar, z1Var, z1Var, z1Var, o0.f88561a, kSerializerX, kSerializerX2, kSerializerX3};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final FlashSalePrice deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        double dC = 0.0d;
        double dC2 = 0.0d;
        boolean z = true;
        String str = null;
        String str2 = null;
        String str3 = null;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        int iK = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    dC = aVarB.C(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    dC2 = aVarB.C(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    strM = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    strM2 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    strM3 = aVarB.m(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    iK = aVarB.k(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    str3 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str3);
                    i2 |= 64;
                    break;
                case 7:
                    str2 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str2);
                    i2 |= 128;
                    break;
                case 8:
                    str = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str);
                    i2 |= 256;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new FlashSalePrice(i2, dC, dC2, strM, strM2, strM3, iK, str3, str2, str, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull FlashSalePrice value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        FlashSalePrice.write$Self$instamart_base(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
