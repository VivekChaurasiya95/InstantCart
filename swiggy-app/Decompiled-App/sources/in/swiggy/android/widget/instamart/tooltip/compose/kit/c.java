package in.swiggy.android.widget.instamart.tooltip.compose.kit;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74471a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f74473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f74474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f74475f;

    public c(String str, String str2, String str3, int i2, int i3, int i4) {
        str.getClass();
        str2.getClass();
        this.f74471a = str;
        this.b = str2;
        this.f74472c = str3;
        this.f74473d = i2;
        this.f74474e = i3;
        this.f74475f = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f74471a, cVar.f74471a) && Intrinsics.e(this.b, cVar.b) && this.f74472c.equals(cVar.f74472c) && this.f74473d == cVar.f74473d && this.f74474e == cVar.f74474e && this.f74475f == cVar.f74475f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f74475f) + l.b(this.f74474e, l.b(this.f74473d, w.b(w.b(this.f74471a.hashCode() * 31, 31, this.b), 31, this.f74472c), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SwitchLabel(backgroundUrl=", this.f74471a, ", logoUrl=", this.b, ", description=");
        androidx.compose.ui.unit.a.y(sbW, this.f74472c, ", leftArrowColor=", this.f74473d, ", middleArrowColor=");
        return androidx.compose.ui.unit.a.h(this.f74474e, this.f74475f, ", rightArrowColor=", ")", sbW);
    }
}
