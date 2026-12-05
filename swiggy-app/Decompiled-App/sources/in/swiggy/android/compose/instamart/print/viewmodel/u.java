package in.swiggy.android.compose.instamart.print.viewmodel;

/* JADX INFO: loaded from: classes5.dex */
public final class u implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33713a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33714c;

    public u(String str, String str2, String str3) {
        this.f33713a = str;
        this.b = str2;
        this.f33714c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f33713a.equals(uVar.f33713a) && this.b.equals(uVar.b) && this.f33714c.equals(uVar.f33714c);
    }

    public final int hashCode() {
        return this.f33714c.hashCode() + defpackage.w.b(this.f33713a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("ValidationFailed(title=", this.f33713a, ", description=", this.b, ", errorType="), this.f33714c, ")");
    }
}
