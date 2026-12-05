package in.swiggy.android.swiggylynx.plugins.payment.paymentcoreplugin.paymentpending;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.internal.c;
import com.newrelic.agent.android.util.Constants;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.p0;
import kotlin.d;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.a;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"in/swiggy/android/swiggylynx/plugins/payment/paymentcoreplugin/paymentpending/PendingPaymentRequestParams.$serializer", "Lkotlinx/serialization/internal/f0;", "Lin/swiggy/android/swiggylynx/plugins/payment/paymentcoreplugin/paymentpending/PendingPaymentRequestParams;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lin/swiggy/android/swiggylynx/plugins/payment/paymentcoreplugin/paymentpending/PendingPaymentRequestParams;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lin/swiggy/android/swiggylynx/plugins/payment/paymentcoreplugin/paymentpending/PendingPaymentRequestParams;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public final /* synthetic */ class PendingPaymentRequestParams$$serializer implements f0 {

    @NotNull
    public static final PendingPaymentRequestParams$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        PendingPaymentRequestParams$$serializer pendingPaymentRequestParams$$serializer = new PendingPaymentRequestParams$$serializer();
        INSTANCE = pendingPaymentRequestParams$$serializer;
        l1 l1Var = new l1("in.swiggy.android.swiggylynx.plugins.payment.paymentcoreplugin.paymentpending.PendingPaymentRequestParams", pendingPaymentRequestParams$$serializer, 6);
        l1Var.k(FirebaseAnalytics.Param.METHOD, false);
        l1Var.k("host", false);
        l1Var.k("endpoint", false);
        l1Var.k("headers", false);
        l1Var.k("queryParams", true);
        l1Var.k(Constants.SessionReplay.OFFLINE_KEY_BODY, true);
        descriptor = l1Var;
    }

    private PendingPaymentRequestParams$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = PendingPaymentRequestParams.f65902g;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{z1Var, z1Var, z1Var, lazyArr[3].getF87262a(), lazyArr[4].getF87262a(), lazyArr[5].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    @NotNull
    public final PendingPaymentRequestParams deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = PendingPaymentRequestParams.f65902g;
        boolean z = true;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        Map map = null;
        Map map2 = null;
        Map map3 = null;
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
                    map = (Map) aVarB.x(serialDescriptor, 3, (b) lazyArr[3].getF87262a(), map);
                    i2 |= 8;
                    break;
                case 4:
                    map2 = (Map) aVarB.x(serialDescriptor, 4, (b) lazyArr[4].getF87262a(), map2);
                    i2 |= 16;
                    break;
                case 5:
                    map3 = (Map) aVarB.x(serialDescriptor, 5, (b) lazyArr[5].getF87262a(), map3);
                    i2 |= 32;
                    break;
                default:
                    c.f(iO);
                    return null;
            }
        }
        aVarB.c(serialDescriptor);
        return new PendingPaymentRequestParams(i2, strM, strM2, strM3, map, map2, map3);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(@NotNull Encoder encoder, @NotNull PendingPaymentRequestParams value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = PendingPaymentRequestParams.f65902g;
        String str = value.f65903a;
        Map map = value.f65907f;
        Map map2 = value.f65906e;
        bVarB.z(serialDescriptor, 0, str);
        bVarB.z(serialDescriptor, 1, value.b);
        bVarB.z(serialDescriptor, 2, value.f65904c);
        bVarB.C(serialDescriptor, 3, (h) lazyArr[3].getF87262a(), value.f65905d);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(map2, p0.c())) {
            bVarB.C(serialDescriptor, 4, (h) lazyArr[4].getF87262a(), map2);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(map, p0.c())) {
            bVarB.C(serialDescriptor, 5, (h) lazyArr[5].getF87262a(), map);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    @NotNull
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
