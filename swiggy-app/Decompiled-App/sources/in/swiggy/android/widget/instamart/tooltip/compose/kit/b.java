package in.swiggy.android.widget.instamart.tooltip.compose.kit;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74469a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f74470c;

    public b(String str, int i2, boolean z) {
        str.getClass();
        this.f74469a = str;
        this.b = i2;
        this.f74470c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f74469a, bVar.f74469a) && this.b == bVar.b && this.f74470c == bVar.f74470c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f74470c) + l.b(this.b, this.f74469a.hashCode() * 31, 31);
    }

    public final String toString() {
        return w.q(androidx.activity.a.r(this.b, "MaxsaverrLabel(imageUrl=", this.f74469a, ", mov=", ", isUnlocked="), this.f74470c, ")");
    }
}
