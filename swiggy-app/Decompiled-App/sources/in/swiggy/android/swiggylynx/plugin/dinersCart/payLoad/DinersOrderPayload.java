package in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad;

import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002/.B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ4\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010%\u0012\u0004\b'\u0010(\u001a\u0004\b&\u0010\u0018R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010%\u0012\u0004\b*\u0010(\u001a\u0004\b)\u0010\u0018R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010+\u0012\u0004\b-\u0010(\u001a\u0004\b,\u0010\u001b¨\u00060"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DinersOrderPayload;", "", "", "paymentType", PaymentConstants.MERCHANT_ID_CAMEL, "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/PaymentInfo;", "payment_info", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/PaymentInfo;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/PaymentInfo;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DinersOrderPayload;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/PaymentInfo;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/PaymentInfo;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DinersOrderPayload;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPaymentType", "getPaymentType$annotations", "()V", "getMerchantId", "getMerchantId$annotations", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/PaymentInfo;", "getPayment_info", "getPayment_info$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class DinersOrderPayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String merchantId;
    private final String paymentType;
    private final PaymentInfo payment_info;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DinersOrderPayload$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/DinersOrderPayload;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return DinersOrderPayload$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ DinersOrderPayload(int i2, String str, String str2, PaymentInfo paymentInfo, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.paymentType = null;
        } else {
            this.paymentType = str;
        }
        if ((i2 & 2) == 0) {
            this.merchantId = null;
        } else {
            this.merchantId = str2;
        }
        if ((i2 & 4) == 0) {
            this.payment_info = null;
        } else {
            this.payment_info = paymentInfo;
        }
    }

    public static /* synthetic */ DinersOrderPayload copy$default(DinersOrderPayload dinersOrderPayload, String str, String str2, PaymentInfo paymentInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dinersOrderPayload.paymentType;
        }
        if ((i2 & 2) != 0) {
            str2 = dinersOrderPayload.merchantId;
        }
        if ((i2 & 4) != 0) {
            paymentInfo = dinersOrderPayload.payment_info;
        }
        return dinersOrderPayload.copy(str, str2, paymentInfo);
    }

    public static /* synthetic */ void getMerchantId$annotations() {
    }

    public static /* synthetic */ void getPaymentType$annotations() {
    }

    public static /* synthetic */ void getPayment_info$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(DinersOrderPayload self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.paymentType != null) {
            output.i(serialDesc, 0, z1.f88597a, self.paymentType);
        }
        if (output.o(serialDesc) || self.merchantId != null) {
            output.i(serialDesc, 1, z1.f88597a, self.merchantId);
        }
        if (!output.o(serialDesc) && self.payment_info == null) {
            return;
        }
        output.i(serialDesc, 2, PaymentInfo$$serializer.INSTANCE, self.payment_info);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaymentType() {
        return this.paymentType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMerchantId() {
        return this.merchantId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PaymentInfo getPayment_info() {
        return this.payment_info;
    }

    @NotNull
    public final DinersOrderPayload copy(String paymentType, String merchantId, PaymentInfo payment_info) {
        return new DinersOrderPayload(paymentType, merchantId, payment_info);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DinersOrderPayload)) {
            return false;
        }
        DinersOrderPayload dinersOrderPayload = (DinersOrderPayload) other;
        return Intrinsics.e(this.paymentType, dinersOrderPayload.paymentType) && Intrinsics.e(this.merchantId, dinersOrderPayload.merchantId) && Intrinsics.e(this.payment_info, dinersOrderPayload.payment_info);
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final String getPaymentType() {
        return this.paymentType;
    }

    public final PaymentInfo getPayment_info() {
        return this.payment_info;
    }

    public int hashCode() {
        String str = this.paymentType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.merchantId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PaymentInfo paymentInfo = this.payment_info;
        return iHashCode2 + (paymentInfo != null ? paymentInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.paymentType;
        String str2 = this.merchantId;
        PaymentInfo paymentInfo = this.payment_info;
        StringBuilder sbW = w.w("DinersOrderPayload(paymentType=", str, ", merchantId=", str2, ", payment_info=");
        sbW.append(paymentInfo);
        sbW.append(")");
        return sbW.toString();
    }

    public DinersOrderPayload() {
        this((String) null, (String) null, (PaymentInfo) null, 7, (DefaultConstructorMarker) null);
    }

    public DinersOrderPayload(String str, String str2, PaymentInfo paymentInfo) {
        this.paymentType = str;
        this.merchantId = str2;
        this.payment_info = paymentInfo;
    }

    public /* synthetic */ DinersOrderPayload(String str, String str2, PaymentInfo paymentInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : paymentInfo);
    }
}
