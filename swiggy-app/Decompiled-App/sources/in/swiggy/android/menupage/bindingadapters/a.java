package in.swiggy.android.menupage.bindingadapters;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f56190a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f56191c;

    public a(float f2, float f3, boolean z) {
        this.f56190a = f2;
        this.b = f3;
        this.f56191c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f56190a, aVar.f56190a) == 0 && Float.compare(this.b, aVar.b) == 0 && this.f56191c == aVar.f56191c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f56191c) + a1.c(this.b, Float.hashCode(this.f56190a) * 31, 31);
    }

    public final String toString() {
        return w.q(w.t("CardChrome(cardElevation=", this.f56190a, ", maxCardElevation=", this.b, ", useCompatPadding="), this.f56191c, ")");
    }
}
