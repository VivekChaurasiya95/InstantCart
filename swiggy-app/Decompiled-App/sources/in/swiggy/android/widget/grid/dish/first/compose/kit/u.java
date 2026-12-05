package in.swiggy.android.widget.grid.dish.first.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72262a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72263c;

    public u(String str, String str2, String str3, int i2) {
        str = (i2 & 1) != 0 ? null : str;
        str3 = (i2 & 4) != 0 ? null : str3;
        this.f72262a = str;
        this.b = str2;
        this.f72263c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f72262a, uVar.f72262a) && this.b.equals(uVar.b) && Intrinsics.e(this.f72263c, uVar.f72263c);
    }

    public final int hashCode() {
        String str = this.f72262a;
        int iB = defpackage.w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.f72263c;
        return iB + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("GridDishFirstOfferOverlayUi(overline=", this.f72262a, ", title=", this.b, ", description="), this.f72263c, ")");
    }
}
