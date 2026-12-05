package in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility;

import com.facebook.appevents.j;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/payment/juspayplugin/utility/JuspayRequestParams.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/utility/JuspayRequestParams;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/utility/JuspayRequestParams;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/utility/JuspayRequestParams;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlin.d
public final /* synthetic */ class JuspayRequestParams$$serializer implements f0 {

    @NotNull
    public static final JuspayRequestParams$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        JuspayRequestParams$$serializer juspayRequestParams$$serializer = new JuspayRequestParams$$serializer();
        INSTANCE = juspayRequestParams$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.JuspayRequestParams", juspayRequestParams$$serializer, 30);
        l1Var.k("orderId", false);
        l1Var.k("returnUrl", false);
        l1Var.k("paymentMethodType", false);
        l1Var.k("bankCode", true);
        l1Var.k("cardToken", true);
        l1Var.k("redirectAfterPayment", true);
        l1Var.k("tokenize", true);
        l1Var.k("format", true);
        l1Var.k("paymentMethod", true);
        l1Var.k("cardSecurityCode", true);
        l1Var.k(PaymentConstants.MERCHANT_ID_CAMEL, true);
        l1Var.k("juspayClientAuthToken", true);
        l1Var.k("authTypeForCard", true);
        l1Var.k("saveToLocker", true);
        l1Var.k("nameOnCard", true);
        l1Var.k("cardNumber", true);
        l1Var.k("cardBin", true);
        l1Var.k("cardExpMonth", true);
        l1Var.k("cardExpYear", true);
        l1Var.k("clientAuthToken", true);
        l1Var.k("nickname", true);
        l1Var.k("orderAmount", true);
        l1Var.k("emiBank", true);
        l1Var.k("isEmi", true);
        l1Var.k("supportedGatewayId", true);
        l1Var.k("emiType", true);
        l1Var.k("emiTenure", true);
        l1Var.k("offers", true);
        l1Var.k("tokenRequester", true);
        l1Var.k("juspayMetaData", true);
        descriptor = l1Var;
    }

    private JuspayRequestParams$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = JuspayRequestParams.E;
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        KSerializer kSerializerX2 = j.x(z1Var);
        h hVar = h.f88527a;
        return new KSerializer[]{z1Var, z1Var, z1Var, kSerializerX, kSerializerX2, j.x(hVar), j.x(hVar), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(hVar), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), z1Var, j.x(z1Var), j.x(hVar), j.x((KSerializer) lazyArr[24].getF87262a()), j.x(z1Var), j.x(o0.f88561a), j.x((KSerializer) lazyArr[27].getF87262a()), j.x(z1Var), j.x(JuspayMetaData$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final JuspayRequestParams deserialize(@NotNull Decoder decoder) {
        int i2;
        int i3;
        int i4;
        int i5;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = JuspayRequestParams.E;
        String str = null;
        List list = null;
        Boolean bool = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        String str4 = null;
        List list2 = null;
        JuspayMetaData juspayMetaData = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        boolean z = true;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String str10 = null;
        String str11 = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        String str15 = null;
        String strM4 = null;
        String str16 = null;
        String str17 = null;
        Boolean bool4 = null;
        int i6 = 0;
        String str18 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    i2 = i6;
                    z = false;
                    list = list;
                    str18 = str18;
                    i6 = i2;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 0:
                    i2 = i6 | 1;
                    strM = aVarB.m(serialDescriptor, 0);
                    list = list;
                    str18 = str18;
                    i6 = i2;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 1:
                    i2 = i6 | 2;
                    strM2 = aVarB.m(serialDescriptor, 1);
                    list = list;
                    str18 = str18;
                    i6 = i2;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 2:
                    i2 = i6 | 4;
                    strM3 = aVarB.m(serialDescriptor, 2);
                    list = list;
                    str18 = str18;
                    i6 = i2;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 3:
                    i3 = i6 | 8;
                    str10 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str10);
                    list = list;
                    str5 = str5;
                    str18 = str18;
                    i6 = i3;
                    str6 = str6;
                    str = str;
                    break;
                case 4:
                    str = str;
                    str5 = str5;
                    str6 = str6;
                    int i7 = i6;
                    i6 = i7 | 16;
                    list = list;
                    str18 = str18;
                    str11 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str11);
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 5:
                    str = str;
                    str5 = str5;
                    str6 = str6;
                    int i8 = i6;
                    i6 = i8 | 32;
                    list = list;
                    str18 = str18;
                    bool2 = (Boolean) aVarB.n(serialDescriptor, 5, h.f88527a, bool2);
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 6:
                    str = str;
                    str5 = str5;
                    str6 = str6;
                    int i9 = i6;
                    i6 = i9 | 64;
                    list = list;
                    str18 = str18;
                    bool3 = (Boolean) aVarB.n(serialDescriptor, 6, h.f88527a, bool3);
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 7:
                    str = str;
                    str5 = str5;
                    str6 = str6;
                    int i10 = i6;
                    i6 = i10 | 128;
                    list = list;
                    str18 = str18;
                    str12 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str12);
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 8:
                    str = str;
                    str5 = str5;
                    str6 = str6;
                    int i11 = i6;
                    i6 = i11 | 256;
                    list = list;
                    str18 = str18;
                    str13 = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str13);
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 9:
                    str = str;
                    str5 = str5;
                    str6 = str6;
                    int i12 = i6;
                    i6 = i12 | 512;
                    list = list;
                    str18 = str18;
                    str14 = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str14);
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 10:
                    i3 = i6 | 1024;
                    str15 = (String) aVarB.n(serialDescriptor, 10, z1.f88597a, str15);
                    list = list;
                    str5 = str5;
                    str18 = str18;
                    i6 = i3;
                    str6 = str6;
                    str = str;
                    break;
                case 11:
                    str = str;
                    str5 = str5;
                    str6 = str6;
                    int i13 = i6;
                    String str19 = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str16);
                    i6 = i13 | Barcode.FORMAT_PDF417;
                    list = list;
                    str18 = str18;
                    str16 = str19;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 12:
                    str = str;
                    str5 = str5;
                    str6 = str6;
                    int i14 = i6;
                    i6 = i14 | 4096;
                    list = list;
                    str18 = str18;
                    str17 = (String) aVarB.n(serialDescriptor, 12, z1.f88597a, str17);
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 13:
                    str = str;
                    str5 = str5;
                    str6 = str6;
                    i6 |= 8192;
                    list = list;
                    str18 = str18;
                    bool4 = (Boolean) aVarB.n(serialDescriptor, 13, h.f88527a, bool4);
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 14:
                    str = str;
                    str6 = str6;
                    str5 = str5;
                    i4 = i6 | 16384;
                    str18 = (String) aVarB.n(serialDescriptor, 14, z1.f88597a, str18);
                    i6 = i4;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 15:
                    str = str;
                    str6 = str6;
                    str5 = (String) aVarB.n(serialDescriptor, 15, z1.f88597a, str5);
                    i6 |= MessageValidator.MAX_MESSAGE_LEN;
                    str6 = str6;
                    str = str;
                    break;
                case 16:
                    str5 = str5;
                    str = str;
                    String str20 = (String) aVarB.n(serialDescriptor, 16, z1.f88597a, str6);
                    i6 |= Streams.DEFAULT_BUFFER_SIZE;
                    str6 = str20;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 17:
                    str7 = (String) aVarB.n(serialDescriptor, 17, z1.f88597a, str7);
                    i5 = 131072;
                    i4 = i6 | i5;
                    str = str;
                    i6 = i4;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 18:
                    str8 = (String) aVarB.n(serialDescriptor, 18, z1.f88597a, str8);
                    i5 = 262144;
                    i4 = i6 | i5;
                    str = str;
                    i6 = i4;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    str9 = (String) aVarB.n(serialDescriptor, 19, z1.f88597a, str9);
                    i5 = 524288;
                    i4 = i6 | i5;
                    str = str;
                    i6 = i4;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 20:
                    str3 = (String) aVarB.n(serialDescriptor, 20, z1.f88597a, str3);
                    i5 = 1048576;
                    i4 = i6 | i5;
                    str = str;
                    i6 = i4;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 21:
                    strM4 = aVarB.m(serialDescriptor, 21);
                    i5 = 2097152;
                    i4 = i6 | i5;
                    str = str;
                    i6 = i4;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 22:
                    str2 = (String) aVarB.n(serialDescriptor, 22, z1.f88597a, str2);
                    i5 = 4194304;
                    i4 = i6 | i5;
                    str = str;
                    i6 = i4;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 23:
                    bool = (Boolean) aVarB.n(serialDescriptor, 23, h.f88527a, bool);
                    i5 = 8388608;
                    i4 = i6 | i5;
                    str = str;
                    i6 = i4;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 24:
                    list = (List) aVarB.n(serialDescriptor, 24, (kotlinx.serialization.b) lazyArr[24].getF87262a(), list);
                    i5 = 16777216;
                    i4 = i6 | i5;
                    str = str;
                    i6 = i4;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 25:
                    str = (String) aVarB.n(serialDescriptor, 25, z1.f88597a, str);
                    i5 = 33554432;
                    i4 = i6 | i5;
                    str = str;
                    i6 = i4;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 26:
                    num = (Integer) aVarB.n(serialDescriptor, 26, o0.f88561a, num);
                    i5 = 67108864;
                    i4 = i6 | i5;
                    str = str;
                    i6 = i4;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    list2 = (List) aVarB.n(serialDescriptor, 27, (kotlinx.serialization.b) lazyArr[27].getF87262a(), list2);
                    i5 = 134217728;
                    i4 = i6 | i5;
                    str = str;
                    i6 = i4;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 28:
                    str4 = (String) aVarB.n(serialDescriptor, 28, z1.f88597a, str4);
                    i5 = 268435456;
                    i4 = i6 | i5;
                    str = str;
                    i6 = i4;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                case 29:
                    juspayMetaData = (JuspayMetaData) aVarB.n(serialDescriptor, 29, JuspayMetaData$$serializer.INSTANCE, juspayMetaData);
                    i5 = 536870912;
                    i4 = i6 | i5;
                    str = str;
                    i6 = i4;
                    str5 = str5;
                    str6 = str6;
                    str = str;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return null;
            }
        }
        String str21 = str5;
        String str22 = str6;
        int i15 = i6;
        String str23 = str18;
        List list3 = list;
        String str24 = str10;
        aVarB.c(serialDescriptor);
        return new JuspayRequestParams(i15, strM, strM2, strM3, str24, str11, bool2, bool3, str12, str13, str14, str15, str16, str17, bool4, str23, str21, str22, str7, str8, str9, str3, strM4, str2, bool, list3, str, num, list2, str4, juspayMetaData);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:117:0x0202  */
    /* JADX WARN: Code duplicated, block: B:122:0x0214  */
    /* JADX WARN: Code duplicated, block: B:127:0x0226  */
    /* JADX WARN: Code duplicated, block: B:132:0x023e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0250  */
    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull JuspayRequestParams value) {
        String str;
        encoder.getClass();
        value.getClass();
        JuspayMetaData juspayMetaData = value.D;
        String str2 = value.C;
        List list = value.B;
        Integer num = value.A;
        String str3 = value.z;
        List list2 = value.y;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = JuspayRequestParams.E;
        String str4 = value.f65516a;
        Boolean bool = value.x;
        String str5 = value.w;
        String str6 = value.v;
        String str7 = value.u;
        String str8 = value.t;
        String str9 = value.s;
        String str10 = value.r;
        String str11 = value.q;
        String str12 = value.p;
        String str13 = value.o;
        Boolean bool2 = value.n;
        String str14 = value.f65527m;
        String str15 = value.f65526l;
        String str16 = value.f65525k;
        String str17 = value.f65524j;
        String str18 = value.f65523i;
        String str19 = value.f65522h;
        Boolean bool3 = value.f65521g;
        Boolean bool4 = value.f65520f;
        String str20 = value.f65519e;
        String str21 = value.f65518d;
        bVarB.z(serialDescriptor, 0, str4);
        bVarB.z(serialDescriptor, 1, value.b);
        bVarB.z(serialDescriptor, 2, value.f65517c);
        if (bVarB.o(serialDescriptor) || str21 != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str21);
        }
        if (bVarB.o(serialDescriptor) || str20 != null) {
            bVarB.i(serialDescriptor, 4, z1.f88597a, str20);
        }
        if (bVarB.o(serialDescriptor) || bool4 != null) {
            bVarB.i(serialDescriptor, 5, h.f88527a, bool4);
        }
        if (bVarB.o(serialDescriptor) || bool3 != null) {
            bVarB.i(serialDescriptor, 6, h.f88527a, bool3);
        }
        if (bVarB.o(serialDescriptor) || str19 != null) {
            bVarB.i(serialDescriptor, 7, z1.f88597a, str19);
        }
        if (bVarB.o(serialDescriptor) || str18 != null) {
            bVarB.i(serialDescriptor, 8, z1.f88597a, str18);
        }
        if (bVarB.o(serialDescriptor) || str17 != null) {
            bVarB.i(serialDescriptor, 9, z1.f88597a, str17);
        }
        if (bVarB.o(serialDescriptor) || str16 != null) {
            bVarB.i(serialDescriptor, 10, z1.f88597a, str16);
        }
        if (bVarB.o(serialDescriptor) || str15 != null) {
            bVarB.i(serialDescriptor, 11, z1.f88597a, str15);
        }
        if (bVarB.o(serialDescriptor) || str14 != null) {
            bVarB.i(serialDescriptor, 12, z1.f88597a, str14);
        }
        if (bVarB.o(serialDescriptor) || bool2 != null) {
            bVarB.i(serialDescriptor, 13, h.f88527a, bool2);
        }
        if (bVarB.o(serialDescriptor) || str13 != null) {
            bVarB.i(serialDescriptor, 14, z1.f88597a, str13);
        }
        if (bVarB.o(serialDescriptor) || str12 != null) {
            bVarB.i(serialDescriptor, 15, z1.f88597a, str12);
        }
        if (bVarB.o(serialDescriptor) || str11 != null) {
            bVarB.i(serialDescriptor, 16, z1.f88597a, str11);
        }
        if (bVarB.o(serialDescriptor) || str10 != null) {
            bVarB.i(serialDescriptor, 17, z1.f88597a, str10);
        }
        if (bVarB.o(serialDescriptor) || str9 != null) {
            bVarB.i(serialDescriptor, 18, z1.f88597a, str9);
        }
        if (bVarB.o(serialDescriptor) || str8 != null) {
            bVarB.i(serialDescriptor, 19, z1.f88597a, str8);
        }
        if (bVarB.o(serialDescriptor) || str7 != null) {
            bVarB.i(serialDescriptor, 20, z1.f88597a, str7);
        }
        if (!bVarB.o(serialDescriptor)) {
            str = str6;
            if (!Intrinsics.e(str, "")) {
            }
            if (bVarB.o(serialDescriptor) || str5 != null) {
                bVarB.i(serialDescriptor, 22, z1.f88597a, str5);
            }
            if (bVarB.o(serialDescriptor) || bool != null) {
                bVarB.i(serialDescriptor, 23, h.f88527a, bool);
            }
            if (bVarB.o(serialDescriptor) || list2 != null) {
                bVarB.i(serialDescriptor, 24, (kotlinx.serialization.h) lazyArr[24].getF87262a(), list2);
            }
            if (bVarB.o(serialDescriptor) || str3 != null) {
                bVarB.i(serialDescriptor, 25, z1.f88597a, str3);
            }
            if (bVarB.o(serialDescriptor) || num != null) {
                bVarB.i(serialDescriptor, 26, o0.f88561a, num);
            }
            if (bVarB.o(serialDescriptor) || list != null) {
                bVarB.i(serialDescriptor, 27, (kotlinx.serialization.h) lazyArr[27].getF87262a(), list);
            }
            if (bVarB.o(serialDescriptor) || str2 != null) {
                bVarB.i(serialDescriptor, 28, z1.f88597a, str2);
            }
            if (bVarB.o(serialDescriptor) || juspayMetaData != null) {
                bVarB.i(serialDescriptor, 29, JuspayMetaData$$serializer.INSTANCE, juspayMetaData);
            }
            bVarB.c(serialDescriptor);
        }
        str = str6;
        bVarB.z(serialDescriptor, 21, str);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 22, z1.f88597a, str5);
        } else {
            bVarB.i(serialDescriptor, 22, z1.f88597a, str5);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 23, h.f88527a, bool);
        } else {
            bVarB.i(serialDescriptor, 23, h.f88527a, bool);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 24, (kotlinx.serialization.h) lazyArr[24].getF87262a(), list2);
        } else {
            bVarB.i(serialDescriptor, 24, (kotlinx.serialization.h) lazyArr[24].getF87262a(), list2);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 25, z1.f88597a, str3);
        } else {
            bVarB.i(serialDescriptor, 25, z1.f88597a, str3);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 26, o0.f88561a, num);
        } else {
            bVarB.i(serialDescriptor, 26, o0.f88561a, num);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 27, (kotlinx.serialization.h) lazyArr[27].getF87262a(), list);
        } else {
            bVarB.i(serialDescriptor, 27, (kotlinx.serialization.h) lazyArr[27].getF87262a(), list);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 28, z1.f88597a, str2);
        } else {
            bVarB.i(serialDescriptor, 28, z1.f88597a, str2);
        }
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 29, JuspayMetaData$$serializer.INSTANCE, juspayMetaData);
        } else {
            bVarB.i(serialDescriptor, 29, JuspayMetaData$$serializer.INSTANCE, juspayMetaData);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
