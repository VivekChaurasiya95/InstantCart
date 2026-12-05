package in.swiggy.android.dls.compose.filterchip.dropdown;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f44222a;
    public final androidx.compose.runtime.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.a f44223c;

    public c(boolean z, androidx.compose.runtime.internal.f fVar, in.swiggy.android.dls.a aVar) {
        this.f44222a = z;
        this.b = fVar;
        this.f44223c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f44222a == cVar.f44222a && this.b == cVar.b && this.f44223c.equals(cVar.f44223c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.f44223c.hashCode() + ((this.b.hashCode() + w.c(Boolean.hashCode(this.f44222a) * 31, 31, true)) * 31)) * 31);
    }

    public final String toString() {
        return "Chip(isSelected=" + this.f44222a + ", isEnabled=true, view=" + this.b + ", componentAccessibilityInfo=" + this.f44223c + ", isDropDownChevronVisible=true)";
    }
}
