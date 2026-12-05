package in.swiggy.android.dodigitalmenu.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46031a;
    public final String b;

    public g(int i2, String str) {
        str.getClass();
        this.f46031a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f46031a == gVar.f46031a && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f46031a) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.k(this.f46031a, "UpdateUserConsentResponse(statusCode=", ", statusMessage=", this.b, ")");
    }
}
