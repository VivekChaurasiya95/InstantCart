package in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.feature.common.a;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartMetaData;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class CartMetaData$$serializer implements f0 {

    @NotNull
    public static final CartMetaData$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        CartMetaData$$serializer cartMetaData$$serializer = new CartMetaData$$serializer();
        INSTANCE = cartMetaData$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartMetaData", cartMetaData$$serializer, 20);
        l1Var.k("requestTimestamp", false);
        l1Var.k(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, true);
        l1Var.k("type", true);
        l1Var.k("dealCategory", true);
        l1Var.k("ticketCtx", true);
        l1Var.k("posCtx", true);
        l1Var.k("couponCode", false);
        l1Var.k(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, true);
        l1Var.k("referrer", true);
        l1Var.k("referrerId", true);
        l1Var.k("totalBillAmount", true);
        l1Var.k("billAmount", true);
        l1Var.k("restaurantTip", true);
        l1Var.k("rewardsWidget", true);
        l1Var.k("subscriptionPlanId", true);
        l1Var.k("distanceFromRx", true);
        l1Var.k("specialInstructions", true);
        l1Var.k("clientId", true);
        l1Var.k("parentOrderId", true);
        l1Var.k(in.swiggy.android.tejas.feature.landing.d.COMMON_HEADERS_KEY, true);
        descriptor = l1Var;
    }

    private CartMetaData$$serializer() {
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        KSerializer kSerializerX2 = j.x(z1Var);
        KSerializer kSerializerX3 = j.x(z1Var);
        KSerializer kSerializerX4 = j.x(TicketContext$$serializer.INSTANCE);
        KSerializer kSerializerX5 = j.x(PosContext$$serializer.INSTANCE);
        KSerializer kSerializerX6 = j.x(z1Var);
        KSerializer kSerializerX7 = j.x(z1Var);
        KSerializer kSerializerX8 = j.x(z1Var);
        KSerializer kSerializerX9 = j.x(z1Var);
        e0 e0Var = e0.f88518a;
        return new KSerializer[]{v0.f88578a, kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, kSerializerX5, kSerializerX6, kSerializerX7, kSerializerX8, kSerializerX9, j.x(e0Var), j.x(z1Var), j.x(e0Var), j.x(RewardsWidget$$serializer.INSTANCE), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(z1Var), j.x(a.C0107a.INSTANCE)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final CartMetaData deserialize(@NotNull Decoder decoder) {
        int i2;
        String str;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        long jG = 0;
        Float f2 = null;
        String str2 = null;
        String str3 = null;
        a aVar = null;
        String str4 = null;
        String str5 = null;
        int i3 = 0;
        Float f3 = null;
        RewardsWidget rewardsWidget = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        boolean z = true;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        TicketContext ticketContext = null;
        PosContext posContext = null;
        String str14 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    str = str5;
                    z = false;
                    str5 = str;
                    str4 = str4;
                    f2 = f2;
                    break;
                case 0:
                    str = str5;
                    jG = aVarB.g(serialDescriptor, 0);
                    i3 |= 1;
                    str5 = str;
                    str4 = str4;
                    f2 = f2;
                    break;
                case 1:
                    str = str5;
                    str11 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str11);
                    i3 |= 2;
                    str12 = str12;
                    str5 = str;
                    str4 = str4;
                    f2 = f2;
                    break;
                case 2:
                    str = str5;
                    str12 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str12);
                    i3 |= 4;
                    str5 = str;
                    str4 = str4;
                    f2 = f2;
                    break;
                case 3:
                    str = str5;
                    str13 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str13);
                    i3 |= 8;
                    str5 = str;
                    str4 = str4;
                    f2 = f2;
                    break;
                case 4:
                    str = str5;
                    ticketContext = (TicketContext) aVarB.n(serialDescriptor, 4, TicketContext$$serializer.INSTANCE, ticketContext);
                    i3 |= 16;
                    str5 = str;
                    str4 = str4;
                    f2 = f2;
                    break;
                case 5:
                    str = str5;
                    posContext = (PosContext) aVarB.n(serialDescriptor, 5, PosContext$$serializer.INSTANCE, posContext);
                    i3 |= 32;
                    str5 = str;
                    str4 = str4;
                    f2 = f2;
                    break;
                case 6:
                    str = str5;
                    str14 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str14);
                    i3 |= 64;
                    str5 = str;
                    str4 = str4;
                    f2 = f2;
                    break;
                case 7:
                    f2 = f2;
                    str4 = str4;
                    str5 = (String) aVarB.n(serialDescriptor, 7, z1.f88597a, str5);
                    i3 |= 128;
                    str4 = str4;
                    f2 = f2;
                    break;
                case 8:
                    f2 = f2;
                    str4 = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str4);
                    i3 |= 256;
                    str5 = str5;
                    f2 = f2;
                    break;
                case 9:
                    str4 = str4;
                    str5 = str5;
                    str2 = (String) aVarB.n(serialDescriptor, 9, z1.f88597a, str2);
                    i3 |= 512;
                    str5 = str5;
                    str4 = str4;
                    break;
                case 10:
                    str4 = str4;
                    str5 = str5;
                    f2 = (Float) aVarB.n(serialDescriptor, 10, e0.f88518a, f2);
                    i3 |= 1024;
                    str5 = str5;
                    str4 = str4;
                    break;
                case 11:
                    str4 = str4;
                    str5 = str5;
                    str3 = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str3);
                    i3 |= Barcode.FORMAT_PDF417;
                    str5 = str5;
                    str4 = str4;
                    break;
                case 12:
                    str4 = str4;
                    str5 = str5;
                    f3 = (Float) aVarB.n(serialDescriptor, 12, e0.f88518a, f3);
                    i3 |= 4096;
                    str5 = str5;
                    str4 = str4;
                    break;
                case 13:
                    str4 = str4;
                    str5 = str5;
                    rewardsWidget = (RewardsWidget) aVarB.n(serialDescriptor, 13, RewardsWidget$$serializer.INSTANCE, rewardsWidget);
                    i3 |= 8192;
                    str5 = str5;
                    str4 = str4;
                    break;
                case 14:
                    str4 = str4;
                    str5 = str5;
                    str6 = (String) aVarB.n(serialDescriptor, 14, z1.f88597a, str6);
                    i3 |= 16384;
                    str5 = str5;
                    str4 = str4;
                    break;
                case 15:
                    str7 = (String) aVarB.n(serialDescriptor, 15, z1.f88597a, str7);
                    i2 = MessageValidator.MAX_MESSAGE_LEN;
                    i3 |= i2;
                    str5 = str5;
                    str4 = str4;
                    break;
                case 16:
                    str8 = (String) aVarB.n(serialDescriptor, 16, z1.f88597a, str8);
                    i2 = Streams.DEFAULT_BUFFER_SIZE;
                    i3 |= i2;
                    str5 = str5;
                    str4 = str4;
                    break;
                case 17:
                    str9 = (String) aVarB.n(serialDescriptor, 17, z1.f88597a, str9);
                    i2 = 131072;
                    i3 |= i2;
                    str5 = str5;
                    str4 = str4;
                    break;
                case 18:
                    str10 = (String) aVarB.n(serialDescriptor, 18, z1.f88597a, str10);
                    i2 = 262144;
                    i3 |= i2;
                    str5 = str5;
                    str4 = str4;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    aVar = (a) aVarB.n(serialDescriptor, 19, a.C0107a.INSTANCE, aVar);
                    i2 = 524288;
                    i3 |= i2;
                    str5 = str5;
                    str4 = str4;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        Float f4 = f2;
        String str15 = str5;
        String str16 = str11;
        String str17 = str12;
        aVarB.c(serialDescriptor);
        return new CartMetaData(i3, jG, str16, str17, str13, ticketContext, posContext, str14, str15, str4, str2, f4, str3, f3, rewardsWidget, str6, str7, str8, str9, str10, aVar, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull CartMetaData value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        b bVarB = encoder.b(serialDescriptor);
        CartMetaData.write$Self$swiggylynx(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
