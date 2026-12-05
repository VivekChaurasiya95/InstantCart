package in.swiggy.android.widget.primary.filters.compose.kit;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76379a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f76381d;

    public h(int i2, int i3, String str, boolean z) {
        this.f76379a = i2;
        this.b = i3;
        this.f76380c = str;
        this.f76381d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f76379a == hVar.f76379a && this.b == hVar.b && Intrinsics.e(this.f76380c, hVar.f76380c) && this.f76381d == hVar.f76381d;
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f76379a) * 31, 31);
        String str = this.f76380c;
        return Boolean.hashCode(this.f76381d) + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return x0.n(w.u("HorizontalScroll(scrollOffsetPx=", ", firstVisibleItemIndex=", this.f76379a, this.b, ", firstVisibleItemId="), this.f76380c, ", isAtEnd=", this.f76381d, ")");
    }
}
