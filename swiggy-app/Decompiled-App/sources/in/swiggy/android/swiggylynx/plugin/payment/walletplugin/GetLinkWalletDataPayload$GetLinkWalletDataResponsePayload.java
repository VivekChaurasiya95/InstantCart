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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"in/swiggy/android/swiggylynx/plugin/payment/walletplugin/GetLinkWalletDataPayload$GetLinkWalletDataResponsePayload", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class GetLinkWalletDataPayload$GetLinkWalletDataResponsePayload extends com.swiggy.lynx.model.request.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65647a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65649d;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/walletplugin/GetLinkWalletDataPayload$GetLinkWalletDataResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/walletplugin/GetLinkWalletDataPayload$GetLinkWalletDataResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return GetLinkWalletDataPayload$GetLinkWalletDataResponsePayload$$serializer.INSTANCE;
        }
    }

    public GetLinkWalletDataPayload$GetLinkWalletDataResponsePayload(int i2, String str, String str2, String str3, String str4) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, GetLinkWalletDataPayload$GetLinkWalletDataResponsePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65647a = str;
        this.b = str2;
        this.f65648c = str3;
        this.f65649d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetLinkWalletDataPayload$GetLinkWalletDataResponsePayload)) {
            return false;
        }
        GetLinkWalletDataPayload$GetLinkWalletDataResponsePayload getLinkWalletDataPayload$GetLinkWalletDataResponsePayload = (GetLinkWalletDataPayload$GetLinkWalletDataResponsePayload) obj;
        return Intrinsics.e(this.f65647a, getLinkWalletDataPayload$GetLinkWalletDataResponsePayload.f65647a) && Intrinsics.e(this.b, getLinkWalletDataPayload$GetLinkWalletDataResponsePayload.b) && Intrinsics.e(this.f65648c, getLinkWalletDataPayload$GetLinkWalletDataResponsePayload.f65648c) && Intrinsics.e(this.f65649d, getLinkWalletDataPayload$GetLinkWalletDataResponsePayload.f65649d);
    }

    public final int hashCode() {
        int iB = w.b(this.f65647a.hashCode() * 31, 31, this.b);
        String str = this.f65648c;
        return this.f65649d.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return l.w(w.w("GetLinkWalletDataResponsePayload(code=", this.f65647a, ", defaultNumber=", this.b, ", iconUrl="), this.f65648c, ", displayName=", this.f65649d, ")");
    }

    public GetLinkWalletDataPayload$GetLinkWalletDataResponsePayload(String str, String str2, String str3, String str4) {
        str.getClass();
        str4.getClass();
        this.f65647a = str;
        this.b = str2;
        this.f65648c = str3;
        this.f65649d = str4;
    }
}
