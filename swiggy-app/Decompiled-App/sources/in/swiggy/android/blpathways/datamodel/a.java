package in.swiggy.android.blpathways.datamodel;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f30568a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f30571e;

    public a(in.swiggy.android.dls.imageloading.e eVar, int i2, int i3, int i4, float f2) {
        this.f30568a = eVar;
        this.b = i2;
        this.f30569c = i3;
        this.f30570d = i4;
        this.f30571e = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f30568a.equals(aVar.f30568a) && this.b == aVar.b && this.f30569c == aVar.f30569c && this.f30570d == aVar.f30570d && Float.compare(this.f30571e, aVar.f30571e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f30571e) + l.b(this.f30570d, l.b(this.f30569c, l.b(this.b, this.f30568a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Image(imageData=");
        sb.append(this.f30568a);
        sb.append(", tintColor=");
        sb.append(this.b);
        sb.append(", width=");
        l.B(this.f30569c, this.f30570d, ", height=", ", alpha=", sb);
        return androidx.activity.a.h(this.f30571e, ")", sb);
    }
}
