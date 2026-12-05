package in.swiggy.android.partialcart;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61664a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f61665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f61667e;

    public d(String str, int i2, boolean z, String str2, a aVar) {
        this.f61664a = str;
        this.b = i2;
        this.f61665c = z;
        this.f61666d = str2;
        this.f61667e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f61664a.equals(dVar.f61664a) && this.b == dVar.b && this.f61665c == dVar.f61665c && this.f61666d.equals(dVar.f61666d) && this.f61667e.equals(dVar.f61667e);
    }

    public final int hashCode() {
        return this.f61667e.hashCode() + defpackage.w.b(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.b, this.f61664a.hashCode() * 31, 31), 31, this.f61665c), 31, this.f61666d);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "ItemCap(menuItemId=", this.f61664a, ", serverQty=", ", disableIncreaseQty=");
        androidx.compose.ui.unit.a.B(sbR, this.f61665c, ", message=", this.f61666d, ", key=");
        sbR.append(this.f61667e);
        sbR.append(")");
        return sbR.toString();
    }
}
