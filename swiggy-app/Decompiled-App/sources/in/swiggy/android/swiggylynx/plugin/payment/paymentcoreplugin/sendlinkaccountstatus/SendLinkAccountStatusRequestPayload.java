package in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.sendlinkaccountstatus;

import com.swiggy.lynx.model.request.f;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/sendlinkaccountstatus/SendLinkAccountStatusRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class SendLinkAccountStatusRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65586a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65590f;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/sendlinkaccountstatus/SendLinkAccountStatusRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/sendlinkaccountstatus/SendLinkAccountStatusRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "", "SOURCE_PAYMENTS", "Ljava/lang/String;", "SOURCE_ACCOUNTS", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return SendLinkAccountStatusRequestPayload$$serializer.INSTANCE;
        }
    }

    public SendLinkAccountStatusRequestPayload(int i2, String str, String str2, String str3, String str4, String str5, String str6) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, SendLinkAccountStatusRequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65586a = str;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f65587c = null;
        } else {
            this.f65587c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f65588d = null;
        } else {
            this.f65588d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f65589e = null;
        } else {
            this.f65589e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f65590f = null;
        } else {
            this.f65590f = str6;
        }
    }
}
