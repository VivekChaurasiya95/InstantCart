package in.swiggy.android.tejas.im.userPrefrence;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final boolean isWishListed;

    @NotNull
    private final String productId;

    @NotNull
    private final String spinId;

    public b(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.spinId = str;
        this.productId = str2;
        this.isWishListed = z;
    }

    public static b a(b bVar, boolean z) {
        String str = bVar.spinId;
        String str2 = bVar.productId;
        bVar.getClass();
        str.getClass();
        str2.getClass();
        return new b(str, str2, z);
    }

    public final String b() {
        return this.productId;
    }

    public final String c() {
        return this.spinId;
    }

    public final boolean d() {
        return this.isWishListed;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.spinId, bVar.spinId) && Intrinsics.e(this.productId, bVar.productId) && this.isWishListed == bVar.isWishListed;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isWishListed) + w.b(this.spinId.hashCode() * 31, 31, this.productId);
    }

    public final String toString() {
        String str = this.spinId;
        String str2 = this.productId;
        return w.q(w.w("InstamartWishlistItem(spinId=", str, ", productId=", str2, ", isWishListed="), this.isWishListed, ")");
    }
}
