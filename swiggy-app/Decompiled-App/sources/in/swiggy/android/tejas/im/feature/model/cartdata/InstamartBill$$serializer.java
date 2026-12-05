package in.swiggy.android.tejas.im.feature.model.cartdata;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a;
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
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartBill;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class InstamartBill$$serializer implements f0 {

    @NotNull
    public static final InstamartBill$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        InstamartBill$$serializer instamartBill$$serializer = new InstamartBill$$serializer();
        INSTANCE = instamartBill$$serializer;
        l1 l1Var = new l1("in.swiggy.android.tejas.im.feature.model.cartdata.InstamartBill", instamartBill$$serializer, 12);
        l1Var.k("type", false);
        l1Var.k(a.ITEM_TOTAL, false);
        l1Var.k("storePackingCharges", false);
        l1Var.k("gst", false);
        l1Var.k("toPay", false);
        l1Var.k("toPayWithoutDelFee", false);
        l1Var.k("deliveryFeeAfterDiscount", false);
        l1Var.k("deliveryCharges", false);
        l1Var.k("totalOfferAmount", false);
        l1Var.k("storeBill", false);
        l1Var.k("convenienceFee", false);
        l1Var.k("billedItems", true);
        descriptor = l1Var;
    }

    private InstamartBill$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerX = j.x((KSerializer) InstamartBill.$childSerializers[11].getF87262a());
        x xVar = x.f88583a;
        return new KSerializer[]{z1.f88597a, xVar, xVar, xVar, xVar, xVar, xVar, xVar, xVar, xVar, xVar, kSerializerX};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final InstamartBill deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = InstamartBill.$childSerializers;
        InstamartBill instamartBill = null;
        int i2 = 0;
        String strM = null;
        double dC = 0.0d;
        double dC2 = 0.0d;
        double dC3 = 0.0d;
        double dC4 = 0.0d;
        double dC5 = 0.0d;
        double dC6 = 0.0d;
        double dC7 = 0.0d;
        double dC8 = 0.0d;
        double dC9 = 0.0d;
        double dC10 = 0.0d;
        boolean z = true;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    dC = aVarB.C(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    dC2 = aVarB.C(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    dC3 = aVarB.C(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    dC4 = aVarB.C(serialDescriptor, 4);
                    i2 |= 16;
                    break;
                case 5:
                    dC5 = aVarB.C(serialDescriptor, 5);
                    i2 |= 32;
                    break;
                case 6:
                    dC6 = aVarB.C(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                case 7:
                    dC7 = aVarB.C(serialDescriptor, 7);
                    i2 |= 128;
                    break;
                case 8:
                    dC8 = aVarB.C(serialDescriptor, 8);
                    i2 |= 256;
                    break;
                case 9:
                    dC9 = aVarB.C(serialDescriptor, 9);
                    i2 |= 512;
                    break;
                case 10:
                    dC10 = aVarB.C(serialDescriptor, 10);
                    i2 |= 1024;
                    break;
                case 11:
                    list = (List) aVarB.n(serialDescriptor, 11, (b) lazyArr[11].getF87262a(), list);
                    i2 |= Barcode.FORMAT_PDF417;
                    break;
                default:
                    c.f(iO);
                    return instamartBill;
            }
            instamartBill = null;
        }
        aVarB.c(serialDescriptor);
        return new InstamartBill(i2, strM, dC, dC2, dC3, dC4, dC5, dC6, dC7, dC8, dC9, dC10, list, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull InstamartBill value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        InstamartBill.write$Self$tejas(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
