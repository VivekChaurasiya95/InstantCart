package in.swiggy.android.dls.compose.filterchip.dropdown;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44220a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f44221c;

    public b(String str, boolean z, boolean z2) {
        str.getClass();
        this.f44220a = str;
        this.b = z;
        this.f44221c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f44220a, bVar.f44220a) && this.b == bVar.b && this.f44221c == bVar.f44221c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f44221c) + w.c(this.f44220a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return w.q(com.airbnb.lottie.compose.a.r("CheckboxItem(label=", this.f44220a, ", isEnabled=", this.b, ", isChecked="), this.f44221c, ")");
    }
}
