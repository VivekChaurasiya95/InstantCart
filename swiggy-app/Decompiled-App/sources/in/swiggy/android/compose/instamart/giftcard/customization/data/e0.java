package in.swiggy.android.compose.instamart.giftcard.customization.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class e0 {

    @NotNull
    public static final d0 Companion = new d0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33201a;
    public final boolean b;

    public /* synthetic */ e0(int i2, String str, boolean z) {
        this.f33201a = (i2 & 1) == 0 ? null : str;
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.f33201a, e0Var.f33201a) && this.b == e0Var.b;
    }

    public final int hashCode() {
        String str = this.f33201a;
        return Boolean.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("RadioInputDto(label=", this.f33201a, ", isSelected=", this.b, ")");
    }
}
