package in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.payusingamazon.responsedata;

import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/amazonpayplugin/payusingamazon/responsedata/LinkWalletV2ResponsePayload;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class LinkWalletV2ResponsePayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65451a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65454e;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/amazonpayplugin/payusingamazon/responsedata/LinkWalletV2ResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/amazonpayplugin/payusingamazon/responsedata/LinkWalletV2ResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return LinkWalletV2ResponsePayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ LinkWalletV2ResponsePayload(int i2, String str, String str2, String str3, String str4, String str5) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, LinkWalletV2ResponsePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65451a = str;
        this.b = str2;
        this.f65452c = str3;
        this.f65453d = str4;
        this.f65454e = str5;
    }

    public LinkWalletV2ResponsePayload(String str, String str2, String str3, String str4, String str5) {
        this.f65451a = str;
        this.b = str2;
        this.f65452c = str3;
        this.f65453d = str4;
        this.f65454e = str5;
    }
}
