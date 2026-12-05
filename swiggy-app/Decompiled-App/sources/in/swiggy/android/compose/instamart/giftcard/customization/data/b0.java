package in.swiggy.android.compose.instamart.giftcard.customization.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class b0 {

    @NotNull
    public static final a0 Companion = new a0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33194a;
    public final String b;

    public /* synthetic */ b0(int i2, String str, String str2) {
        if ((i2 & 1) == 0) {
            this.f33194a = null;
        } else {
            this.f33194a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.e(this.f33194a, b0Var.f33194a) && Intrinsics.e(this.b, b0Var.b);
    }

    public final int hashCode() {
        String str = this.f33194a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("MobileNumberInputDto(label=", this.f33194a, ", placeholder=", this.b, ")");
    }
}
