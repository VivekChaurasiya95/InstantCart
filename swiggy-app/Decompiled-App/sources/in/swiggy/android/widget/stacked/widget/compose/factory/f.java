package in.swiggy.android.widget.stacked.widget.compose.factory;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78388a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f78389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f78390d;

    public f(int i2, String str, String str2, String str3) {
        this.f78388a = str;
        this.b = str2;
        this.f78389c = i2;
        this.f78390d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f78388a.equals(fVar.f78388a) && this.b.equals(fVar.b) && this.f78389c == fVar.f78389c && this.f78390d.equals(fVar.f78390d);
    }

    public final int hashCode() {
        return this.f78390d.hashCode() + l.b(this.f78389c, w.b(this.f78388a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.h(w.w("StackedWidgetImpression(objectName=", this.f78388a, ", objectValue=", this.b, ", position="), this.f78389c, ", context=", this.f78390d, ")");
    }
}
