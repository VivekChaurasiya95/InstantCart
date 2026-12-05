package in.swiggy.android.nux.loginsignup.phonenumber;

import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f60775a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f60776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f60777d;

    public b(int i2, int i3, int i4, boolean z) {
        this.f60775a = i2;
        this.b = z;
        this.f60776c = i3;
        this.f60777d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f60775a == bVar.f60775a && this.b == bVar.b && this.f60776c == bVar.f60776c && this.f60777d == bVar.f60777d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f60777d) + androidx.camera.camera2.internal.l.b(this.f60776c, w.c(Integer.hashCode(this.f60775a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OnboardingMastheadImage(state=");
        sb.append(this.f60775a);
        sb.append(", isSmallSize=");
        sb.append(this.b);
        sb.append(", smallMastheadImage=");
        return androidx.compose.ui.unit.a.h(this.f60776c, this.f60777d, ", bigMastheadImage=", ")", sb);
    }
}
