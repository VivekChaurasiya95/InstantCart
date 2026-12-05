package in.swiggy.android.partialcart;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61655a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61656c;

    public a(String str, String str2, String str3) {
        this.f61655a = str;
        this.b = str2;
        this.f61656c = str3;
    }

    public final String a() {
        return this.f61655a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f61655a.equals(aVar.f61655a) && this.b.equals(aVar.b) && this.f61656c.equals(aVar.f61656c);
    }

    public final int hashCode() {
        return this.f61656c.hashCode() + defpackage.w.b(this.f61655a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("AipCartLineKey(menuItemId=", this.f61655a, ", addonSignature=", this.b, ", variantSignature="), this.f61656c, ")");
    }
}
