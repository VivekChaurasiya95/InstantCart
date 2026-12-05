package in.swiggy.android.dodineoutwidgets.models.bookingslots;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f46646a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Padding f46647c;

    public e(b bVar, boolean z, Padding padding) {
        this.f46646a = bVar;
        this.b = z;
        this.f46647c = padding;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f46646a.equals(eVar.f46646a) && this.b == eVar.b && Intrinsics.e(this.f46647c, eVar.f46647c);
    }

    public final int hashCode() {
        int iC = w.c(this.f46646a.hashCode() * 31, 31, this.b);
        Padding padding = this.f46647c;
        return iC + (padding == null ? 0 : padding.hashCode());
    }

    public final String toString() {
        return "DineoutBookingSlotsHeaderUI(text=" + this.f46646a + ", showSeparator=" + this.b + ", padding=" + this.f46647c + ")";
    }
}
