package in.swiggy.android.compose.instamart.giftcard.customization.data;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class k0 {

    @NotNull
    public static final j0 Companion = new j0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33215a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33217d;

    public /* synthetic */ k0(String str, String str2, int i2, String str3, boolean z) {
        if ((i2 & 1) == 0) {
            this.f33215a = null;
        } else {
            this.f33215a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f33216c = null;
        } else {
            this.f33216c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f33217d = false;
        } else {
            this.f33217d = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return Intrinsics.e(this.f33215a, k0Var.f33215a) && Intrinsics.e(this.b, k0Var.b) && Intrinsics.e(this.f33216c, k0Var.f33216c) && this.f33217d == k0Var.f33217d;
    }

    public final int hashCode() {
        String str = this.f33215a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f33216c;
        return Boolean.hashCode(this.f33217d) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return x0.n(defpackage.w.w("TextInputDto(label=", this.f33215a, ", placeholder=", this.b, ", inputType="), this.f33216c, ", isOptional=", this.f33217d, ")");
    }
}
