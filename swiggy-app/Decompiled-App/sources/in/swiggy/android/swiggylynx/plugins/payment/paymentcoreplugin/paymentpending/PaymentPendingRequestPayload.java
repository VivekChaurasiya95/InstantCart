package in.swiggy.android.swiggylynx.plugins.payment.paymentcoreplugin.paymentpending;

import com.swiggy.lynx.model.request.f;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugins/payment/paymentcoreplugin/paymentpending/PaymentPendingRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class PaymentPendingRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65899a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PendingPaymentRequestParams f65901d;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugins/payment/paymentcoreplugin/paymentpending/PaymentPendingRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugins/payment/paymentcoreplugin/paymentpending/PaymentPendingRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return PaymentPendingRequestPayload$$serializer.INSTANCE;
        }
    }

    public PaymentPendingRequestPayload(int i2, String str, String str2, String str3, PendingPaymentRequestParams pendingPaymentRequestParams) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, PaymentPendingRequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65899a = str;
        this.b = str2;
        this.f65900c = str3;
        this.f65901d = pendingPaymentRequestParams;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF65900c() {
        return this.f65900c;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF65899a() {
        return this.f65899a;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final PendingPaymentRequestParams getF65901d() {
        return this.f65901d;
    }
}
