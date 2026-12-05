package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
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
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/dinersCart/cartData/PayBillCartData.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/PayBillCartData;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/PayBillCartData;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/PayBillCartData;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class PayBillCartData$$serializer implements f0 {

    @NotNull
    public static final PayBillCartData$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        PayBillCartData$$serializer payBillCartData$$serializer = new PayBillCartData$$serializer();
        INSTANCE = payBillCartData$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.PayBillCartData", payBillCartData$$serializer, 17);
        l1Var.k(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, true);
        l1Var.k("restaurantID", true);
        l1Var.k("partnerUserId", true);
        l1Var.k(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, true);
        l1Var.k("parentOrderId", true);
        l1Var.k("dealCategory", true);
        l1Var.k("serviceLine", true);
        l1Var.k("cartType", true);
        l1Var.k("totalBillAmount", true);
        l1Var.k("distanceFromRx", true);
        l1Var.k("state", true);
        l1Var.k("ticketCtx", true);
        l1Var.k("posCtx", true);
        l1Var.k("couponCode", true);
        l1Var.k("restaurantTip", true);
        l1Var.k("subscriptionPlanId", true);
        l1Var.k("isLowNetwork", true);
        descriptor = l1Var;
    }

    private PayBillCartData$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, j.x(z1Var), j.x(z1Var), j.x(z1Var), z1Var, z1Var, z1Var, z1Var, z1Var, j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(o0.f88561a), j.x(z1Var), h.f88527a};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final PayBillCartData deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Integer num = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        boolean z = true;
        boolean z2 = false;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    strM2 = strM2;
                    z = false;
                    strM2 = strM2;
                    break;
                case 0:
                    strM2 = strM2;
                    i2 |= 1;
                    strM = aVarB.m(serialDescriptor, 0);
                    strM2 = strM2;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    strM = strM;
                    break;
                case 2:
                    strM3 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    strM = strM;
                    break;
                case 3:
                    str5 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str5);
                    i2 |= 8;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 4:
                    str6 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str6);
                    i2 |= 16;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 5:
                    str7 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str7);
                    i2 |= 32;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 6:
                    strM4 = aVarB.m(serialDescriptor, 6);
                    i2 |= 64;
                    strM = strM;
                    break;
                case 7:
                    strM5 = aVarB.m(serialDescriptor, 7);
                    i2 |= 128;
                    strM = strM;
                    break;
                case 8:
                    strM6 = aVarB.m(serialDescriptor, 8);
                    i2 |= 256;
                    strM = strM;
                    break;
                case 9:
                    strM7 = aVarB.m(serialDescriptor, 9);
                    i2 |= 512;
                    strM = strM;
                    break;
                case 10:
                    strM8 = aVarB.m(serialDescriptor, 10);
                    i2 |= 1024;
                    strM = strM;
                    break;
                case 11:
                    str4 = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str4);
                    i2 |= Barcode.FORMAT_PDF417;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 12:
                    str2 = (String) aVarB.n(serialDescriptor, 12, z1.f88597a, str2);
                    i2 |= 4096;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 13:
                    str = (String) aVarB.n(serialDescriptor, 13, z1.f88597a, str);
                    i2 |= 8192;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 14:
                    num = (Integer) aVarB.n(serialDescriptor, 14, o0.f88561a, num);
                    i2 |= 16384;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 15:
                    str3 = (String) aVarB.n(serialDescriptor, 15, z1.f88597a, str3);
                    i2 |= MessageValidator.MAX_MESSAGE_LEN;
                    strM = strM;
                    strM2 = strM2;
                    break;
                case 16:
                    z2 = aVarB.z(serialDescriptor, 16);
                    i2 |= Streams.DEFAULT_BUFFER_SIZE;
                    strM = strM;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new PayBillCartData(i2, strM, strM2, strM3, str5, str6, str7, strM4, strM5, strM6, strM7, strM8, str4, str2, str, num, str3, z2, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull PayBillCartData value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        PayBillCartData.write$Self$swiggylynx(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
