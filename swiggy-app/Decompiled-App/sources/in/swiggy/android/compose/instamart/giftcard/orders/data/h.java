package in.swiggy.android.compose.instamart.giftcard.orders.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33396a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33398d;

    public h(String str, String str2, String str3, String str4) {
        this.f33396a = str;
        this.b = str2;
        this.f33397c = str3;
        this.f33398d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f33396a.equals(hVar.f33396a) && this.b.equals(hVar.b) && this.f33397c.equals(hVar.f33397c) && this.f33398d.equals(hVar.f33398d);
    }

    public final int hashCode() {
        return this.f33398d.hashCode() + w.b(w.b(this.f33396a.hashCode() * 31, 31, this.b), 31, this.f33397c);
    }

    public final String toString() {
        return l.w(w.w("OrderDetail(label=", this.f33396a, ", value=", this.b, ", deeplink="), this.f33397c, ", ctaType=", this.f33398d, ")");
    }
}
