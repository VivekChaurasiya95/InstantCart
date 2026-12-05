package in.swiggy.android.widget.presearchquery.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76167a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76168c;

    public e(int i2, int i3, int i4) {
        this.f76167a = i2;
        this.b = i3;
        this.f76168c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f76167a == eVar.f76167a && this.b == eVar.b && this.f76168c == eVar.f76168c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f76168c) + androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f76167a) * 31, 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(defpackage.w.u("PreSearchFlowPlacement(index=", ", start=", this.f76167a, this.b, ", top="), this.f76168c, ")");
    }
}
