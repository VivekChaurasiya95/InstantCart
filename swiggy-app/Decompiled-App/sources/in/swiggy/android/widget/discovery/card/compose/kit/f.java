package in.swiggy.android.widget.discovery.card.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70417a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70419d;

    public f(int i2, String str, String str2, String str3) {
        str3.getClass();
        this.f70417a = i2;
        this.b = str;
        this.f70418c = str2;
        this.f70419d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f70417a == fVar.f70417a && this.b.equals(fVar.b) && this.f70418c.equals(fVar.f70418c) && Intrinsics.e(this.f70419d, fVar.f70419d);
    }

    public final int hashCode() {
        return this.f70419d.hashCode() + w.b(w.b(Integer.hashCode(this.f70417a) * 31, 31, this.b), 31, this.f70418c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(androidx.compose.ui.unit.a.n(this.f70417a, "PlaybackError(errorCode=", ", errorCodeName=", this.b, ", message="), this.f70418c, ", videoUrl=", this.f70419d, ")");
    }
}
