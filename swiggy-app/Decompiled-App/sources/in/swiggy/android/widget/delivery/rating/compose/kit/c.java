package in.swiggy.android.widget.delivery.rating.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70235a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f70236c;

    public c(String str, String str2, boolean z) {
        this.f70235a = str;
        this.b = str2;
        this.f70236c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f70235a.equals(cVar.f70235a) && this.b.equals(cVar.b) && this.f70236c == cVar.f70236c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f70236c) + w.b(this.f70235a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return w.q(w.w("DeliveryRatingDisposition(id=", this.f70235a, ", title=", this.b, ", isSelected="), this.f70236c, ")");
    }
}
