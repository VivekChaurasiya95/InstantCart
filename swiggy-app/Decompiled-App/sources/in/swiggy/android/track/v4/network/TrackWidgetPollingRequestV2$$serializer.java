package in.swiggy.android.track.v4.network;

import com.facebook.appevents.j;
import com.google.gson.internal.c;
import in.juspay.hypersdk.core.PaymentConstants;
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
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/track/v4/network/TrackWidgetPollingRequestV2.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/track/v4/network/TrackWidgetPollingRequestV2;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/track/v4/network/TrackWidgetPollingRequestV2;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/track/v4/network/TrackWidgetPollingRequestV2;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class TrackWidgetPollingRequestV2$$serializer implements f0 {
    public static final int $stable;

    @NotNull
    public static final TrackWidgetPollingRequestV2$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        TrackWidgetPollingRequestV2$$serializer trackWidgetPollingRequestV2$$serializer = new TrackWidgetPollingRequestV2$$serializer();
        INSTANCE = trackWidgetPollingRequestV2$$serializer;
        $stable = 8;
        l1 l1Var = new l1("in.swiggy.android.track.v4.network.TrackWidgetPollingRequestV2", trackWidgetPollingRequestV2$$serializer, 6);
        l1Var.k("pageType", false);
        l1Var.k(PaymentConstants.ORDER_DETAILS_CAMEL, false);
        l1Var.k("widgetIds", false);
        l1Var.k("previousDisplayState", false);
        l1Var.k("previousDisplayStateSwitchReason", true);
        l1Var.k("previous_track_page_state", true);
        descriptor = l1Var;
    }

    private TrackWidgetPollingRequestV2$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = TrackWidgetPollingRequestV2.$childSerializers;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, OrderDetails$$serializer.INSTANCE, lazyArr[2].getF87262a(), z1Var, j.x(z1Var), j.x(z1Var)};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final TrackWidgetPollingRequestV2 deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = TrackWidgetPollingRequestV2.$childSerializers;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        OrderDetails orderDetails = null;
        List list = null;
        String strM2 = null;
        String str = null;
        String str2 = null;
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
                    orderDetails = (OrderDetails) aVarB.x(serialDescriptor, 1, OrderDetails$$serializer.INSTANCE, orderDetails);
                    i2 |= 2;
                    break;
                case 2:
                    list = (List) aVarB.x(serialDescriptor, 2, (b) lazyArr[2].getF87262a(), list);
                    i2 |= 4;
                    break;
                case 3:
                    strM2 = aVarB.m(serialDescriptor, 3);
                    i2 |= 8;
                    break;
                case 4:
                    str = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str);
                    i2 |= 16;
                    break;
                case 5:
                    str2 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str2);
                    i2 |= 32;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new TrackWidgetPollingRequestV2(i2, strM, orderDetails, list, strM2, str, str2, (u1) null);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull TrackWidgetPollingRequestV2 value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        TrackWidgetPollingRequestV2.write$Self$track(value, bVarB, serialDescriptor);
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
