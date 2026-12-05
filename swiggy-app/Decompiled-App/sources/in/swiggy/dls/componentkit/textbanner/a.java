package in.swiggy.dls.componentkit.textbanner;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82173a;
    public final String b;

    public a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f82173a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f82173a, aVar.f82173a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f82173a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("GradientColor(startColor=", this.f82173a, ", endColor=", this.b, ")");
    }
}
