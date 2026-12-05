package in.swiggy.android.swiggylynx.plugin.payment.walletplugin;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"in/swiggy/android/swiggylynx/plugin/payment/walletplugin/WalletDataConsumerPayload$WalletDelinked", "Lin/swiggy/android/swiggylynx/plugin/payment/walletplugin/b;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class WalletDataConsumerPayload$WalletDelinked extends b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65659a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65660c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/walletplugin/WalletDataConsumerPayload$WalletDelinked$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/walletplugin/WalletDataConsumerPayload$WalletDelinked;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return WalletDataConsumerPayload$WalletDelinked$$serializer.INSTANCE;
        }
    }

    public WalletDataConsumerPayload$WalletDelinked(int i2, String str, String str2, String str3) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, WalletDataConsumerPayload$WalletDelinked$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65659a = str;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f65660c = null;
        } else {
            this.f65660c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WalletDataConsumerPayload$WalletDelinked)) {
            return false;
        }
        WalletDataConsumerPayload$WalletDelinked walletDataConsumerPayload$WalletDelinked = (WalletDataConsumerPayload$WalletDelinked) obj;
        return Intrinsics.e(this.f65659a, walletDataConsumerPayload$WalletDelinked.f65659a) && Intrinsics.e(this.b, walletDataConsumerPayload$WalletDelinked.b) && Intrinsics.e(this.f65660c, walletDataConsumerPayload$WalletDelinked.f65660c);
    }

    public final int hashCode() {
        int iHashCode = this.f65659a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f65660c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.v(w.w("WalletDelinked(walletCode=", this.f65659a, ", mobileNumber=", this.b, ", corporateEmail="), this.f65660c, ")");
    }
}
