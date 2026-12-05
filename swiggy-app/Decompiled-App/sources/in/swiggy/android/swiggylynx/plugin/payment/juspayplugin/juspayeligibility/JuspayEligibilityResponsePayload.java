package in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayeligibility;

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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 !2\u00020\u0001:\u0002\"!B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0017\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0003\u0010\u0018R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u0012\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u001b\u0012\u0004\b \u0010\u001a\u001a\u0004\b\u001f\u0010\u001d¨\u0006#"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/juspayeligibility/JuspayEligibilityResponsePayload;", "", "", "isEligible", "", "bannerText", "flowType", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IZLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/juspayeligibility/JuspayEligibilityResponsePayload;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Z", "()Z", "isEligible$annotations", "()V", "Ljava/lang/String;", "getBannerText", "()Ljava/lang/String;", "getBannerText$annotations", "getFlowType", "getFlowType$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class JuspayEligibilityResponsePayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String bannerText;
    private final String flowType;
    private final boolean isEligible;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/juspayeligibility/JuspayEligibilityResponsePayload$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/juspayeligibility/JuspayEligibilityResponsePayload;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return JuspayEligibilityResponsePayload$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ JuspayEligibilityResponsePayload(int i2, boolean z, String str, String str2, u1 u1Var) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, JuspayEligibilityResponsePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.isEligible = z;
        if ((i2 & 2) == 0) {
            this.bannerText = null;
        } else {
            this.bannerText = str;
        }
        if ((i2 & 4) == 0) {
            this.flowType = null;
        } else {
            this.flowType = str2;
        }
    }

    public static /* synthetic */ void getBannerText$annotations() {
    }

    public static /* synthetic */ void getFlowType$annotations() {
    }

    public static /* synthetic */ void isEligible$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(JuspayEligibilityResponsePayload self, b output, SerialDescriptor serialDesc) {
        output.y(serialDesc, 0, self.isEligible);
        if (output.o(serialDesc) || self.bannerText != null) {
            output.i(serialDesc, 1, z1.f88597a, self.bannerText);
        }
        if (!output.o(serialDesc) && self.flowType == null) {
            return;
        }
        output.i(serialDesc, 2, z1.f88597a, self.flowType);
    }

    public final String getBannerText() {
        return this.bannerText;
    }

    public final String getFlowType() {
        return this.flowType;
    }

    /* JADX INFO: renamed from: isEligible, reason: from getter */
    public final boolean getIsEligible() {
        return this.isEligible;
    }

    public JuspayEligibilityResponsePayload(boolean z, String str, String str2) {
        this.isEligible = z;
        this.bannerText = str;
        this.flowType = str2;
    }

    public /* synthetic */ JuspayEligibilityResponsePayload(boolean z, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2);
    }
}
