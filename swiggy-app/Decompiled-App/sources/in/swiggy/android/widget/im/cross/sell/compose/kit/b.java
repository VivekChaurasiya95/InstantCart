package in.swiggy.android.widget.im.cross.sell.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73516a;
    public final boolean b;

    public b(String str, boolean z) {
        this.f73516a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f73516a.equals(bVar.f73516a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f73516a.hashCode() * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("IMCrossSellHeaderImage(imageId=", this.f73516a, ", visible=", this.b, ")");
    }
}
