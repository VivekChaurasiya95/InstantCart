package in.swiggy.android.compose.instamart.giftcard.customization.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class q0 {

    @NotNull
    public static final p0 Companion = new p0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33229a;
    public final String b;

    public /* synthetic */ q0(int i2, String str, String str2) {
        if ((i2 & 1) == 0) {
            this.f33229a = null;
        } else {
            this.f33229a = str;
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
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return Intrinsics.e(this.f33229a, q0Var.f33229a) && Intrinsics.e(this.b, q0Var.b);
    }

    public final int hashCode() {
        String str = this.f33229a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("ThemeMessageDto(messageId=", this.f33229a, ", bodyText=", this.b, ")");
    }
}
