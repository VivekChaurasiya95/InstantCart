package in.swiggy.android.tejas.feature.userConsent.model;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class h {

    @NotNull
    public static final g Companion = new g(0);
    private final boolean userConsent;

    public /* synthetic */ h(int i2, boolean z) {
        if (1 == (i2 & 1)) {
            this.userConsent = z;
        } else {
            a2.b(i2, 1, f.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.userConsent == ((h) obj).userConsent;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.userConsent);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("UpdateUserConsentRequest(userConsent=", ")", this.userConsent);
    }

    public h(boolean z) {
        this.userConsent = z;
    }
}
