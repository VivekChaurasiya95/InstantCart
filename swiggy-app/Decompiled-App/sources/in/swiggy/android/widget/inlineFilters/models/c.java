package in.swiggy.android.widget.inlineFilters.models;

import defpackage.w;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73566a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73567c;

    public /* synthetic */ c(int i2, int i3, boolean z, boolean z2) {
        this.f73566a = (i2 & 1) == 0 ? 5 : i3;
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i2 & 4) == 0) {
            this.f73567c = true;
        } else {
            this.f73567c = z2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f73566a == cVar.f73566a && this.b == cVar.b && this.f73567c == cVar.f73567c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f73567c) + w.c(Integer.hashCode(this.f73566a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InlineFilterConfig(maxFacetsForATab=");
        sb.append(this.f73566a);
        sb.append(", multiSelectionEnabled=");
        sb.append(this.b);
        sb.append(", viewAllCtaVisible=");
        return w.q(sb, this.f73567c, ")");
    }

    public c() {
        this.f73566a = 5;
        this.b = false;
        this.f73567c = true;
    }
}
