package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.TicketContext;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.TicketContext$$serializer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsTicketCartData.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsTicketCartData;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsTicketCartData;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsTicketCartData;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class EventsTicketCartData$$serializer implements f0 {

    @NotNull
    public static final EventsTicketCartData$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        EventsTicketCartData$$serializer eventsTicketCartData$$serializer = new EventsTicketCartData$$serializer();
        INSTANCE = eventsTicketCartData$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.EventsTicketCartData", eventsTicketCartData$$serializer, 15);
        l1Var.k(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, false);
        l1Var.k("metaType", true);
        l1Var.k("dealCategory", true);
        l1Var.k("serviceLine", true);
        l1Var.k("ticketCtx", true);
        l1Var.k("eventId", true);
        l1Var.k("requestType", true);
        l1Var.k("selectedTicketInfo", false);
        l1Var.k("lastSaveTimestamp", false);
        l1Var.k("requestTimeStamp", true);
        l1Var.k(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, true);
        l1Var.k("couponCode", true);
        l1Var.k("totalBillAmount", true);
        l1Var.k("distanceFromRx", true);
        l1Var.k("isNativeScreen", true);
        descriptor = l1Var;
    }

    private EventsTicketCartData$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = EventsTicketCartData.$childSerializers;
        z1 z1Var = z1.f88597a;
        v0 v0Var = v0.f88578a;
        return new KSerializer[]{z1Var, z1Var, z1Var, z1Var, j.x(TicketContext$$serializer.INSTANCE), j.x(z1Var), z1Var, lazyArr[7].getF87262a(), v0Var, j.x(v0Var), z1Var, j.x(z1Var), e0.f88518a, z1Var, h.f88527a};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final EventsTicketCartData deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = EventsTicketCartData.$childSerializers;
        long jG = 0;
        float fS = 0.0f;
        String str = null;
        boolean z = true;
        String str2 = null;
        Map map = null;
        Long l2 = null;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        TicketContext ticketContext = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        boolean z2 = false;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(serialDescriptor, 1);
                    i2 |= 2;
                    break;
                case 2:
                    strM3 = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                    break;
                case 3:
                    strM4 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    ticketContext = (TicketContext) aVarB.n(serialDescriptor, 4, TicketContext$$serializer.INSTANCE, ticketContext);
                    i2 |= 16;
                    break;
                case 5:
                    str2 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str2);
                    i2 |= 32;
                    break;
                case 6:
                    strM5 = aVarB.m(serialDescriptor, 6);
                    i2 |= 64;
                    break;
                case 7:
                    map = (Map) aVarB.x(serialDescriptor, 7, (b) lazyArr[7].getF87262a(), map);
                    i2 |= 128;
                    break;
                case 8:
                    jG = aVarB.g(serialDescriptor, 8);
                    i2 |= 256;
                    break;
                case 9:
                    l2 = (Long) aVarB.n(serialDescriptor, 9, v0.f88578a, l2);
                    i2 |= 512;
                    break;
                case 10:
                    strM6 = aVarB.m(serialDescriptor, 10);
                    i2 |= 1024;
                    break;
                case 11:
                    str = (String) aVarB.n(serialDescriptor, 11, z1.f88597a, str);
                    i2 |= Barcode.FORMAT_PDF417;
                    break;
                case 12:
                    fS = aVarB.s(serialDescriptor, 12);
                    i2 |= 4096;
                    break;
                case 13:
                    strM7 = aVarB.m(serialDescriptor, 13);
                    i2 |= 8192;
                    break;
                case 14:
                    z2 = aVarB.z(serialDescriptor, 14);
                    i2 |= 16384;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new EventsTicketCartData(i2, strM, strM2, strM3, strM4, ticketContext, str2, strM5, map, jG, l2, strM6, str, fS, strM7, z2, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull EventsTicketCartData value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        EventsTicketCartData.write$Self$swiggylynx(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
