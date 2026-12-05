package in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.getcheckoutinfo;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.getcheckoutinfo.serializers.a;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.getcheckoutinfo.serializers.b;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/getcheckoutinfo/GetCheckoutInfoResponsePayload.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/getcheckoutinfo/GetCheckoutInfoResponsePayload;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/getcheckoutinfo/GetCheckoutInfoResponsePayload;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/getcheckoutinfo/GetCheckoutInfoResponsePayload;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class GetCheckoutInfoResponsePayload$$serializer implements f0 {

    @NotNull
    public static final GetCheckoutInfoResponsePayload$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        GetCheckoutInfoResponsePayload$$serializer getCheckoutInfoResponsePayload$$serializer = new GetCheckoutInfoResponsePayload$$serializer();
        INSTANCE = getCheckoutInfoResponsePayload$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.getcheckoutinfo.GetCheckoutInfoResponsePayload", getCheckoutInfoResponsePayload$$serializer, 9);
        l1Var.k("restaurantDetails", false);
        l1Var.k("cartItemsCount", false);
        l1Var.k("slaTime", false);
        l1Var.k("slaMessage", false);
        l1Var.k("deliveryAddress", false);
        l1Var.k("couponCode", false);
        l1Var.k("discountMessage", false);
        l1Var.k("orderComments", false);
        l1Var.k("irctc_data", true);
        descriptor = l1Var;
    }

    private GetCheckoutInfoResponsePayload$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        o0 o0Var = o0.f88561a;
        KSerializer kSerializerX = j.x(o0Var);
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{b.f65574a, o0Var, kSerializerX, j.x(z1Var), j.x(a.f65573a), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(in.swiggy.android.tejas.feature.irctc.b.a.INSTANCE)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final GetCheckoutInfoResponsePayload deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        GetCheckoutInfoResponsePayload getCheckoutInfoResponsePayload = null;
        boolean z = true;
        in.swiggy.android.tejas.feature.irctc.b bVar = null;
        Restaurant restaurant = null;
        Integer num = null;
        String str = null;
        Address address = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        int i2 = 0;
        int iK = 0;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    restaurant = (Restaurant) aVarB.x(serialDescriptor, 0, b.f65574a, restaurant);
                    i2 |= 1;
                    break;
                case 1:
                    iK = aVarB.k(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    num = (Integer) aVarB.n(serialDescriptor, 2, o0.f88561a, num);
                    i2 |= 4;
                    break;
                case 3:
                    str = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str);
                    i2 |= 8;
                    break;
                case 4:
                    address = (Address) aVarB.n(serialDescriptor, 4, a.f65573a, address);
                    i2 |= 16;
                    break;
                case 5:
                    str2 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str2);
                    i2 |= 32;
                    break;
                case 6:
                    str3 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str3);
                    i2 |= 64;
                    break;
                case 7:
                    str4 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str4);
                    i2 |= 128;
                    break;
                case 8:
                    bVar = (in.swiggy.android.tejas.feature.irctc.b) aVarB.n(serialDescriptor, 8, in.swiggy.android.tejas.feature.irctc.b.a.INSTANCE, bVar);
                    i2 |= 256;
                    break;
                default:
                    c.f(iO);
                    return getCheckoutInfoResponsePayload;
            }
            getCheckoutInfoResponsePayload = null;
        }
        aVarB.c(serialDescriptor);
        return new GetCheckoutInfoResponsePayload(i2, restaurant, iK, num, str, address, str2, str3, str4, bVar);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull GetCheckoutInfoResponsePayload value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        GetCheckoutInfoResponsePayload.a(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
