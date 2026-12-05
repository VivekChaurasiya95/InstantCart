package in.swiggy.android.swiggylynx.plugin.payment.upiplugin.upitransaction;

import com.swiggy.lynx.model.request.f;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0003\u0003\u0004\u0002¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/upiplugin/upitransaction/UpiTransactionRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "Params", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class UpiTransactionRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Params f65640a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/upiplugin/upitransaction/UpiTransactionRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/upiplugin/upitransaction/UpiTransactionRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return UpiTransactionRequestPayload$$serializer.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/upiplugin/upitransaction/UpiTransactionRequestPayload$Params;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @g
    public static final class Params {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f65641a;
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f65642c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f65643d;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/upiplugin/upitransaction/UpiTransactionRequestPayload$Params$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/upiplugin/upitransaction/UpiTransactionRequestPayload$Params;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            @NotNull
            public final KSerializer serializer() {
                return UpiTransactionRequestPayload$Params$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Params(int i2, String str, String str2, String str3, String str4) {
            if (15 != (i2 & 15)) {
                a2.b(i2, 15, UpiTransactionRequestPayload$Params$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.f65641a = str;
            this.b = str2;
            this.f65642c = str3;
            this.f65643d = str4;
        }
    }

    public UpiTransactionRequestPayload(int i2, Params params) {
        if (1 == (i2 & 1)) {
            this.f65640a = params;
        } else {
            a2.b(i2, 1, UpiTransactionRequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
    }
}
