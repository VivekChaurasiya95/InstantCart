package in.swiggy.android.dls.tilt.model;

import androidx.appcompat.widget.a1;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f45263a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f45264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f45265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f45266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f45267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f45268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f45269h;

    public b(float f2, float f3, Float f4, Float f5, boolean z, boolean z2, float f6, a aVar) {
        this.f45263a = f2;
        this.b = f3;
        this.f45264c = f4;
        this.f45265d = f5;
        this.f45266e = z;
        this.f45267f = z2;
        this.f45268g = f6;
        this.f45269h = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.f45263a, bVar.f45263a) == 0 && Float.compare(this.b, bVar.b) == 0 && Intrinsics.e(this.f45264c, bVar.f45264c) && Intrinsics.e(this.f45265d, bVar.f45265d) && this.f45266e == bVar.f45266e && this.f45267f == bVar.f45267f && Float.compare(this.f45268g, bVar.f45268g) == 0 && Intrinsics.e(this.f45269h, bVar.f45269h);
    }

    public final int hashCode() {
        int iC = a1.c(this.b, Float.hashCode(this.f45263a) * 31, 31);
        Float f2 = this.f45264c;
        int iHashCode = (iC + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f45265d;
        int iC2 = a1.c(this.f45268g, w.c(w.c((iHashCode + (f3 == null ? 0 : f3.hashCode())) * 31, 31, this.f45266e), 31, this.f45267f), 31);
        a aVar = this.f45269h;
        return iC2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = w.t("TiltEffect(intensity=", this.f45263a, ", sensitivity=", this.b, ", sensitivityX=");
        sbT.append(this.f45264c);
        sbT.append(", sensitivityY=");
        sbT.append(this.f45265d);
        sbT.append(", enableX=");
        com.airbnb.lottie.compose.a.A(sbT, this.f45266e, ", enableY=", this.f45267f, ", smoothing=");
        sbT.append(this.f45268g);
        sbT.append(", holographic=");
        sbT.append(this.f45269h);
        sbT.append(")");
        return sbT.toString();
    }
}
