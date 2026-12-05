package in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayeligibility;

import com.swiggy.lynx.model.request.f;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002#\"B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0017\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0017\u0012\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001c\u0010\u0019R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u0012\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001e\u0010\u0019R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u0017\u0012\u0004\b!\u0010\u001b\u001a\u0004\b \u0010\u0019¨\u0006$"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/juspayeligibility/JuspayEligibilityRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "", "amount", "authToken", "tenant", PaymentConstants.MERCHANT_ID_CAMEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/juspayeligibility/JuspayEligibilityRequestPayload;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getAmount", "()Ljava/lang/String;", "getAmount$annotations", "()V", "getAuthToken", "getAuthToken$annotations", "getTenant", "getTenant$annotations", "getMerchantId", "getMerchantId$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class JuspayEligibilityRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String amount;

    @NotNull
    private final String authToken;
    private final String merchantId;
    private final String tenant;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/juspayeligibility/JuspayEligibilityRequestPayload$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/juspayeligibility/JuspayEligibilityRequestPayload;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return JuspayEligibilityRequestPayload$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public JuspayEligibilityRequestPayload(int i2, String str, String str2, String str3, String str4, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, JuspayEligibilityRequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.amount = str;
        this.authToken = str2;
        if ((i2 & 4) == 0) {
            this.tenant = null;
        } else {
            this.tenant = str3;
        }
        if ((i2 & 8) == 0) {
            this.merchantId = null;
        } else {
            this.merchantId = str4;
        }
    }

    public static /* synthetic */ void getAmount$annotations() {
    }

    public static /* synthetic */ void getAuthToken$annotations() {
    }

    public static /* synthetic */ void getMerchantId$annotations() {
    }

    public static /* synthetic */ void getTenant$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(JuspayEligibilityRequestPayload self, b output, SerialDescriptor serialDesc) {
        f.write$Self(self, output, serialDesc);
        output.z(serialDesc, 0, self.amount);
        output.z(serialDesc, 1, self.authToken);
        if (output.o(serialDesc) || self.tenant != null) {
            output.i(serialDesc, 2, z1.f88597a, self.tenant);
        }
        if (!output.o(serialDesc) && self.merchantId == null) {
            return;
        }
        output.i(serialDesc, 3, z1.f88597a, self.merchantId);
    }

    @NotNull
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getAuthToken() {
        return this.authToken;
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final String getTenant() {
        return this.tenant;
    }

    public JuspayEligibilityRequestPayload(@NotNull String str, @NotNull String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.amount = str;
        this.authToken = str2;
        this.tenant = str3;
        this.merchantId = str4;
    }

    public /* synthetic */ JuspayEligibilityRequestPayload(String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4);
    }
}
