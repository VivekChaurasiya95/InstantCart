package in.swiggy.android.swiggylynx.model;

import com.swiggy.lynx.model.request.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.json.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/model/WebViewLastState;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class WebViewLastState extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f64862a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f64863c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/model/WebViewLastState$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/model/WebViewLastState;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return WebViewLastState$$serializer.INSTANCE;
        }
    }

    public WebViewLastState(int i2, l lVar, l lVar2, String str) {
        if ((i2 & 1) == 0) {
            this.f64862a = null;
        } else {
            this.f64862a = lVar;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = lVar2;
        }
        if ((i2 & 4) == 0) {
            this.f64863c = null;
        } else {
            this.f64863c = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0021 A[RETURN] */
    public final PaymentType a() {
        for (PaymentType paymentType : PaymentType.values()) {
            if (x.q(paymentType.getIdentifier(), this.f64863c, true)) {
                if (paymentType == null) {
                    return PaymentType.NONE;
                }
                return paymentType;
            }
        }
        paymentType = null;
        if (paymentType == null) {
            return PaymentType.NONE;
        }
        return paymentType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebViewLastState)) {
            return false;
        }
        WebViewLastState webViewLastState = (WebViewLastState) obj;
        return Intrinsics.e(this.f64862a, webViewLastState.f64862a) && Intrinsics.e(this.b, webViewLastState.b) && Intrinsics.e(this.f64863c, webViewLastState.f64863c);
    }

    public final int hashCode() {
        l lVar = this.f64862a;
        int iHashCode = (lVar == null ? 0 : lVar.hashCode()) * 31;
        l lVar2 = this.b;
        int iHashCode2 = (iHashCode + (lVar2 == null ? 0 : lVar2.hashCode())) * 31;
        String str = this.f64863c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebViewLastState(state=");
        sb.append(this.f64862a);
        sb.append(", infoObject=");
        sb.append(this.b);
        sb.append(", paymentCode=");
        return androidx.camera.camera2.internal.l.v(sb, this.f64863c, ")");
    }
}
