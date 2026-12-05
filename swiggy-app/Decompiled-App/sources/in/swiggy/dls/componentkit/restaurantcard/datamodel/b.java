package in.swiggy.dls.componentkit.restaurantcard.datamodel;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f81766a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dovoucher.di.a f81767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f81768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f81769e;

    public b(m mVar, d dVar, in.swiggy.android.dovoucher.di.a aVar, int i2, int i3) {
        this.f81766a = mVar;
        this.b = dVar;
        this.f81767c = aVar;
        this.f81768d = i2;
        this.f81769e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f81766a.equals(bVar.f81766a) && this.b.equals(bVar.b) && this.f81767c.equals(bVar.f81767c) && this.f81768d == bVar.f81768d && this.f81769e == bVar.f81769e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f81769e) + androidx.camera.camera2.internal.l.b(this.f81768d, (this.f81767c.hashCode() + ((this.b.hashCode() + (this.f81766a.hashCode() * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeliveryInfo(slaInfo=");
        sb.append(this.f81766a);
        sb.append(", freeDelInfo=");
        sb.append(this.b);
        sb.append(", swiggyIcon=");
        sb.append(this.f81767c);
        sb.append(", swiggyOneCircleBackground=");
        sb.append(this.f81768d);
        sb.append(", slaLayoutBackground=");
        return androidx.camera.camera2.internal.l.r(sb, this.f81769e, ")");
    }
}
