package in.swiggy.android.compose.instamart.print.viewmodel;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33707a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33709d;

    public p(int i2, int i3, int i4, boolean z) {
        this.f33707a = i2;
        this.b = z;
        this.f33708c = i3;
        this.f33709d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f33707a == pVar.f33707a && this.b == pVar.b && this.f33708c == pVar.f33708c && this.f33709d == pVar.f33709d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f33709d) + androidx.camera.camera2.internal.l.b(this.f33708c, defpackage.w.c(Integer.hashCode(this.f33707a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InProgress(progress=");
        sb.append(this.f33707a);
        sb.append(", isValidationPhase=");
        sb.append(this.b);
        sb.append(", totalDocuments=");
        return androidx.compose.ui.unit.a.h(this.f33708c, this.f33709d, ", completedCount=", ")", sb);
    }
}
