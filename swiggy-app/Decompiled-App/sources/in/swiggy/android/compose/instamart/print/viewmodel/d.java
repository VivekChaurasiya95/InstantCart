package in.swiggy.android.compose.instamart.print.viewmodel;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33672a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33673c;

    public d(int i2, int i3, int i4) {
        this.f33672a = i2;
        this.b = i3;
        this.f33673c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f33672a == dVar.f33672a && this.b == dVar.b && this.f33673c == dVar.f33673c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f33673c) + androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f33672a) * 31, 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(defpackage.w.u("Stepper(currentValue=", ", minValue=", this.f33672a, this.b, ", maxValue="), this.f33673c, ")");
    }
}
