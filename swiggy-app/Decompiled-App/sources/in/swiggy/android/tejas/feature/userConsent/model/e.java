package in.swiggy.android.tejas.feature.userConsent.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final int statusCode;

    @NotNull
    private final String statusMessage;

    public e(int i2, String str) {
        str.getClass();
        this.statusCode = i2;
        this.statusMessage = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.statusCode == eVar.statusCode && Intrinsics.e(this.statusMessage, eVar.statusMessage);
    }

    public final int hashCode() {
        return this.statusMessage.hashCode() + (Integer.hashCode(this.statusCode) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.k(this.statusCode, "UpdatePhoneConsentResponse(statusCode=", ", statusMessage=", this.statusMessage, ")");
    }
}
