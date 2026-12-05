package in.swiggy.android.splashcommon.models;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64517a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f64518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f64519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f64520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f64521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f64522g;

    public a(int i2, int i3, int i4, int i5, int i6, int i7, Integer num) {
        this.f64517a = i2;
        this.b = i3;
        this.f64518c = i4;
        this.f64519d = i5;
        this.f64520e = i6;
        this.f64521f = i7;
        this.f64522g = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f64517a == aVar.f64517a && this.b == aVar.b && this.f64518c == aVar.f64518c && this.f64519d == aVar.f64519d && this.f64520e == aVar.f64520e && this.f64521f == aVar.f64521f && this.f64522g.equals(aVar.f64522g);
    }

    public final int hashCode() {
        return this.f64522g.hashCode() + l.b(this.f64521f, l.b(this.f64520e, l.b(this.f64519d, l.b(this.f64518c, l.b(this.b, Integer.hashCode(this.f64517a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("SplashAppAssetReference(splashColor=", ", android12AndAboveNewAsset=", this.f64517a, this.b, ", splashImageLayerWithWhiteBackground=");
        l.B(this.f64518c, this.f64519d, ", ic_swiggy_splash_android_11_and_below=", ", ic_swiggy_splash_android_12_and_above=", sbU);
        l.B(this.f64520e, this.f64521f, ", splashImageLayer=", ", dummyMap=", sbU);
        return a1.l(sbU, this.f64522g, ")");
    }
}
