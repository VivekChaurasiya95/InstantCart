package in.swiggy.android.tejas.im.feature.model.cartdata;

import com.facebook.appevents.j;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.Comms;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.Comms$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartCoupon;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartCoupon$$serializer;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartLocation;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartLocation$$serializer;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class GetIMCartData$$serializer implements f0 {

    @NotNull
    public static final GetIMCartData$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        GetIMCartData$$serializer getIMCartData$$serializer = new GetIMCartData$$serializer();
        INSTANCE = getIMCartData$$serializer;
        l1 l1Var = new l1("in.swiggy.android.tejas.im.feature.model.cartdata.GetIMCartData", getIMCartData$$serializer, 23);
        l1Var.k("bill", false);
        l1Var.k("shipmentDetails", true);
        l1Var.k("shipmentDetailsV2", true);
        l1Var.k(FirebaseAnalytics.Param.ITEMS, false);
        l1Var.k(FirebaseAnalytics.Param.LOCATION, false);
        l1Var.k(FirebaseAnalytics.Param.COUPON, true);
        l1Var.k("storesInfo", true);
        l1Var.k("cartId", false);
        l1Var.k("type", false);
        l1Var.k("superData", true);
        l1Var.k("metadata", true);
        l1Var.k("addressId", true);
        l1Var.k("deliveryType", true);
        l1Var.k("slotId", true);
        l1Var.k("comms", true);
        l1Var.k("packagingWidget", true);
        l1Var.k("consents", true);
        l1Var.k("msUnlocked", true);
        l1Var.k("reXMaxItemsAdded", true);
        l1Var.k("sampleItemsMaxAdded", true);
        l1Var.k("unavailableErrorMsg", true);
        l1Var.k("preSelectedSpins", true);
        l1Var.k("totalItemCount", true);
        descriptor = l1Var;
    }

    private GetIMCartData$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = GetIMCartData.$childSerializers;
        z1 z1Var = z1.f88597a;
        h hVar = h.f88527a;
        return new KSerializer[]{InstamartBill$$serializer.INSTANCE, j.x((KSerializer) lazyArr[1].getF87262a()), j.x((KSerializer) lazyArr[2].getF87262a()), lazyArr[3].getF87262a(), InstamartLocation$$serializer.INSTANCE, j.x(InstamartCoupon$$serializer.INSTANCE), j.x((KSerializer) lazyArr[6].getF87262a()), z1Var, z1Var, j.x(InstamartSuperData$$serializer.INSTANCE), j.x(InstamartMetaData$$serializer.INSTANCE), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(Comms$$serializer.INSTANCE), j.x(PackagingInfo$$serializer.INSTANCE), j.x((KSerializer) lazyArr[16].getF87262a()), j.x(hVar), j.x(hVar), j.x(hVar), j.x(z1Var), j.x((KSerializer) lazyArr[21].getF87262a()), j.x(o0.f88561a)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final GetIMCartData deserialize(@NotNull Decoder decoder) {
        int i2;
        InstamartBill instamartBill;
        InstamartMetaData instamartMetaData;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = GetIMCartData.$childSerializers;
        String str = null;
        String str2 = null;
        String str3 = null;
        InstamartMetaData instamartMetaData2 = null;
        Comms comms = null;
        Integer num = null;
        int i3 = 0;
        PackagingInfo packagingInfo = null;
        List list = null;
        Boolean bool = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        String str4 = null;
        List list2 = null;
        String strM = null;
        String strM2 = null;
        int i4 = 1;
        boolean z = true;
        InstamartBill instamartBill2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        InstamartLocation instamartLocation = null;
        InstamartCoupon instamartCoupon = null;
        List list6 = null;
        InstamartSuperData instamartSuperData = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    instamartBill = instamartBill2;
                    z = false;
                    str2 = str2;
                    instamartMetaData2 = instamartMetaData2;
                    i4 = 1;
                    instamartBill2 = instamartBill;
                    str = str;
                    break;
                case 0:
                    instamartBill = (InstamartBill) aVarB.x(serialDescriptor, 0, InstamartBill$$serializer.INSTANCE, instamartBill2);
                    i3 |= 1;
                    str2 = str2;
                    instamartMetaData2 = instamartMetaData2;
                    str3 = str3;
                    i4 = 1;
                    instamartBill2 = instamartBill;
                    str = str;
                    break;
                case 1:
                    str = str;
                    InstamartMetaData instamartMetaData3 = instamartMetaData2;
                    int i5 = i4;
                    list3 = (List) aVarB.n(serialDescriptor, i5, (b) lazyArr[i4].getF87262a(), list3);
                    i3 |= 2;
                    list4 = list4;
                    instamartMetaData2 = instamartMetaData3;
                    str3 = str3;
                    i4 = i5;
                    str = str;
                    break;
                case 2:
                    instamartMetaData = instamartMetaData2;
                    list4 = (List) aVarB.n(serialDescriptor, 2, (b) lazyArr[2].getF87262a(), list4);
                    i3 |= 4;
                    instamartMetaData2 = instamartMetaData;
                    str3 = str3;
                    str = str;
                    break;
                case 3:
                    instamartMetaData = instamartMetaData2;
                    list5 = (List) aVarB.x(serialDescriptor, 3, (b) lazyArr[3].getF87262a(), list5);
                    i3 |= 8;
                    instamartMetaData2 = instamartMetaData;
                    str3 = str3;
                    str = str;
                    break;
                case 4:
                    instamartMetaData = instamartMetaData2;
                    instamartLocation = (InstamartLocation) aVarB.x(serialDescriptor, 4, InstamartLocation$$serializer.INSTANCE, instamartLocation);
                    i3 |= 16;
                    instamartMetaData2 = instamartMetaData;
                    str3 = str3;
                    str = str;
                    break;
                case 5:
                    instamartMetaData = instamartMetaData2;
                    instamartCoupon = (InstamartCoupon) aVarB.n(serialDescriptor, 5, InstamartCoupon$$serializer.INSTANCE, instamartCoupon);
                    i3 |= 32;
                    instamartMetaData2 = instamartMetaData;
                    str3 = str3;
                    str = str;
                    break;
                case 6:
                    instamartMetaData = instamartMetaData2;
                    list6 = (List) aVarB.n(serialDescriptor, 6, (b) lazyArr[6].getF87262a(), list6);
                    i3 |= 64;
                    instamartMetaData2 = instamartMetaData;
                    str3 = str3;
                    str = str;
                    break;
                case 7:
                    str = str;
                    str3 = str3;
                    strM = aVarB.m(serialDescriptor, 7);
                    i3 |= 128;
                    str3 = str3;
                    str = str;
                    break;
                case 8:
                    str = str;
                    str3 = str3;
                    strM2 = aVarB.m(serialDescriptor, 8);
                    i3 |= 256;
                    str3 = str3;
                    str = str;
                    break;
                case 9:
                    instamartMetaData = instamartMetaData2;
                    instamartSuperData = (InstamartSuperData) aVarB.n(serialDescriptor, 9, InstamartSuperData$$serializer.INSTANCE, instamartSuperData);
                    i3 |= 512;
                    instamartMetaData2 = instamartMetaData;
                    str3 = str3;
                    str = str;
                    break;
                case 10:
                    str = str;
                    str3 = str3;
                    instamartMetaData2 = (InstamartMetaData) aVarB.n(serialDescriptor, 10, InstamartMetaData$$serializer.INSTANCE, instamartMetaData2);
                    i3 |= 1024;
                    str3 = str3;
                    str = str;
                    break;
                case 11:
                    str = str;
                    str3 = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str3);
                    i3 |= Barcode.FORMAT_PDF417;
                    instamartMetaData2 = instamartMetaData2;
                    str = str;
                    break;
                case 12:
                    str3 = str3;
                    instamartMetaData2 = instamartMetaData2;
                    str2 = (String) aVarB.n(serialDescriptor, 12, z1.f88597a, str2);
                    i3 |= 4096;
                    instamartMetaData2 = instamartMetaData2;
                    str3 = str3;
                    break;
                case 13:
                    str3 = str3;
                    instamartMetaData2 = instamartMetaData2;
                    str = (String) aVarB.n(serialDescriptor, 13, z1.f88597a, str);
                    i3 |= 8192;
                    instamartMetaData2 = instamartMetaData2;
                    str3 = str3;
                    break;
                case 14:
                    str3 = str3;
                    instamartMetaData2 = instamartMetaData2;
                    comms = (Comms) aVarB.n(serialDescriptor, 14, Comms$$serializer.INSTANCE, comms);
                    i3 |= 16384;
                    instamartMetaData2 = instamartMetaData2;
                    str3 = str3;
                    break;
                case 15:
                    packagingInfo = (PackagingInfo) aVarB.n(serialDescriptor, 15, PackagingInfo$$serializer.INSTANCE, packagingInfo);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    instamartMetaData2 = instamartMetaData2;
                    str3 = str3;
                    break;
                case 16:
                    list = (List) aVarB.n(serialDescriptor, 16, (b) lazyArr[16].getF87262a(), list);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    instamartMetaData2 = instamartMetaData2;
                    str3 = str3;
                    break;
                case 17:
                    bool = (Boolean) aVarB.n(serialDescriptor, 17, h.f88527a, bool);
                    i2 = 131072;
                    i3 |= i2;
                    instamartMetaData2 = instamartMetaData2;
                    str3 = str3;
                    break;
                case 18:
                    bool2 = (Boolean) aVarB.n(serialDescriptor, 18, h.f88527a, bool2);
                    i2 = 262144;
                    i3 |= i2;
                    instamartMetaData2 = instamartMetaData2;
                    str3 = str3;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    bool3 = (Boolean) aVarB.n(serialDescriptor, 19, h.f88527a, bool3);
                    i2 = 524288;
                    i3 |= i2;
                    instamartMetaData2 = instamartMetaData2;
                    str3 = str3;
                    break;
                case 20:
                    str4 = (String) aVarB.n(serialDescriptor, 20, z1.f88597a, str4);
                    i2 = 1048576;
                    i3 |= i2;
                    instamartMetaData2 = instamartMetaData2;
                    str3 = str3;
                    break;
                case 21:
                    list2 = (List) aVarB.n(serialDescriptor, 21, (b) lazyArr[21].getF87262a(), list2);
                    i2 = 2097152;
                    i3 |= i2;
                    instamartMetaData2 = instamartMetaData2;
                    str3 = str3;
                    break;
                case 22:
                    num = (Integer) aVarB.n(serialDescriptor, 22, o0.f88561a, num);
                    i2 = 4194304;
                    i3 |= i2;
                    instamartMetaData2 = instamartMetaData2;
                    str3 = str3;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        String str5 = str;
        InstamartMetaData instamartMetaData4 = instamartMetaData2;
        InstamartBill instamartBill3 = instamartBill2;
        List list7 = list3;
        List list8 = list4;
        aVarB.c(serialDescriptor);
        List list9 = list2;
        return new GetIMCartData(i3, instamartBill3, list7, list8, list5, instamartLocation, instamartCoupon, list6, strM, strM2, instamartSuperData, instamartMetaData4, str3, str2, str5, comms, packagingInfo, list, bool, bool2, bool3, str4, list9, num, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull GetIMCartData value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        GetIMCartData.write$Self$tejas(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
