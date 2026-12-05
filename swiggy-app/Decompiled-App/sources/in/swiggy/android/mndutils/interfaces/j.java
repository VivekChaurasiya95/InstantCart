package in.swiggy.android.mndutils.interfaces;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57142a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57143c;

    public j(String str, String str2, String str3) {
        this.f57142a = str;
        this.b = str2;
        this.f57143c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f57142a.equals(jVar.f57142a) && this.b.equals(jVar.b) && this.f57143c.equals(jVar.f57143c);
    }

    public final int hashCode() {
        return this.f57143c.hashCode() + defpackage.w.b(this.f57142a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("LaunchFullScreenVideo(url=", this.f57142a, ", thumbnailUrl=", this.b, ", id="), this.f57143c, ")");
    }
}
