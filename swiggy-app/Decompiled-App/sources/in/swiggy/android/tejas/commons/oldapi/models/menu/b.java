package in.swiggy.android.tejas.commons.oldapi.models.menu;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private String comboHash;

    @NotNull
    private final String comboId;
    private int quantity;

    public b(String str, String str2, int i2) {
        str.getClass();
        this.comboId = str;
        this.comboHash = str2;
        this.quantity = i2;
    }

    public final String a() {
        return this.comboHash;
    }

    public final String b() {
        return this.comboId;
    }

    public final int c() {
        return this.quantity;
    }

    public final void d(int i2) {
        this.quantity = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.comboId, bVar.comboId) && Intrinsics.e(this.comboHash, bVar.comboHash) && this.quantity == bVar.quantity;
    }

    public final int hashCode() {
        return Integer.hashCode(this.quantity) + w.b(this.comboId.hashCode() * 31, 31, this.comboHash);
    }

    public final String toString() {
        String str = this.comboId;
        String str2 = this.comboHash;
        return l.r(w.w("ComboInfo(comboId=", str, ", comboHash=", str2, ", quantity="), this.quantity, ")");
    }
}
