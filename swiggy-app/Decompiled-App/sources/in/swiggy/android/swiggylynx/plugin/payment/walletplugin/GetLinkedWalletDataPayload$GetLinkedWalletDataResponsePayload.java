package in.swiggy.android.swiggylynx.plugin.payment.walletplugin;

import androidx.appcompat.widget.a1;
import com.appsflyer.internal.k;
import defpackage.w;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"in/swiggy/android/swiggylynx/plugin/payment/walletplugin/GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload extends com.swiggy.lynx.model.request.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy[] f65651h = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a(1))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65652a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f65656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f65657g;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/walletplugin/GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/walletplugin/GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload$$serializer.INSTANCE;
        }
    }

    public GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload(int i2, String str, String str2, String str3, String str4, String str5, Boolean bool, Map map) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65652a = str;
        this.b = str2;
        this.f65653c = str3;
        if ((i2 & 8) == 0) {
            this.f65654d = "";
        } else {
            this.f65654d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f65655e = null;
        } else {
            this.f65655e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f65656f = null;
        } else {
            this.f65656f = bool;
        }
        if ((i2 & 64) == 0) {
            this.f65657g = null;
        } else {
            this.f65657g = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload)) {
            return false;
        }
        GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload = (GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload) obj;
        return Intrinsics.e(this.f65652a, getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload.f65652a) && Intrinsics.e(this.b, getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload.b) && Intrinsics.e(this.f65653c, getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload.f65653c) && Intrinsics.e(this.f65654d, getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload.f65654d) && Intrinsics.e(this.f65655e, getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload.f65655e) && Intrinsics.e(this.f65656f, getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload.f65656f) && Intrinsics.e(this.f65657g, getLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload.f65657g);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f65652a.hashCode() * 31, 31, this.b), 31, this.f65653c);
        String str = this.f65654d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f65655e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.f65656f;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Map map = this.f65657g;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("GetLinkedWalletDataResponsePayload(displayName=", this.f65652a, ", balance=", this.b, ", mobileNumber=");
        androidx.compose.ui.unit.a.z(sbW, this.f65653c, ", iconUrl=", this.f65654d, ", status=");
        k.B(sbW, this.f65655e, ", addMoneyAllowed=", this.f65656f, ", corporateWalletDetails=");
        return a1.n(sbW, this.f65657g, ")");
    }

    public GetLinkedWalletDataPayload$GetLinkedWalletDataResponsePayload(String str, String str2, String str3, String str4, String str5, Boolean bool, Map map) {
        str.getClass();
        this.f65652a = str;
        this.b = str2;
        this.f65653c = str3;
        this.f65654d = str4;
        this.f65655e = str5;
        this.f65656f = bool;
        this.f65657g = map;
    }
}
