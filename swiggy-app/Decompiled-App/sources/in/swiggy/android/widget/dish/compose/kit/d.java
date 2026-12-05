package in.swiggy.android.widget.dish.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70872a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f70873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f70874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f70876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f70877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f70878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f70879i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f70880j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f70881k;

    public d(String str, String str2, int i2, int i3, String str3, int i4, int i5, int i6, boolean z, String str4, boolean z2) {
        str.getClass();
        str2.getClass();
        this.f70872a = str;
        this.b = str2;
        this.f70873c = i2;
        this.f70874d = i3;
        this.f70875e = str3;
        this.f70876f = i4;
        this.f70877g = i5;
        this.f70878h = i6;
        this.f70879i = z;
        this.f70880j = str4;
        this.f70881k = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f70872a, dVar.f70872a) && Intrinsics.e(this.b, dVar.b) && this.f70873c == dVar.f70873c && this.f70874d == dVar.f70874d && Intrinsics.e(this.f70875e, dVar.f70875e) && this.f70876f == dVar.f70876f && this.f70877g == dVar.f70877g && this.f70878h == dVar.f70878h && this.f70879i == dVar.f70879i && Intrinsics.e(this.f70880j, dVar.f70880j) && this.f70881k == dVar.f70881k;
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f70874d, androidx.camera.camera2.internal.l.b(this.f70873c, defpackage.w.b(this.f70872a.hashCode() * 31, 31, this.b), 31), 31);
        String str = this.f70875e;
        int iC = defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f70878h, androidx.camera.camera2.internal.l.b(this.f70877g, androidx.camera.camera2.internal.l.b(this.f70876f, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31, this.f70879i);
        String str2 = this.f70880j;
        return Boolean.hashCode(this.f70881k) + ((iC + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("DishCartQuantityChangedHostEvent(dishId=", this.f70872a, ", anchorPlacementKey=", this.b, ", previousQuantity=");
        androidx.camera.camera2.internal.l.B(this.f70873c, this.f70874d, ", currentQuantity=", ", category=", sbW);
        androidx.compose.ui.unit.a.y(sbW, this.f70875e, ", slotPosition=", this.f70876f, ", anchorHorizontalPosition=");
        androidx.camera.camera2.internal.l.B(this.f70877g, this.f70878h, ", anchorHorizontalSpan=", ", showCrossSellBottomDivider=", sbW);
        androidx.compose.ui.unit.a.B(sbW, this.f70879i, ", anchorDishName=", this.f70880j, ", isUserInitiatedAdd=");
        return defpackage.w.q(sbW, this.f70881k, ")");
    }

    public /* synthetic */ d(String str, String str2, int i2, int i3, String str3, int i4, int i5, int i6, boolean z, String str4, boolean z2, int i7) {
        this(str, str2, i2, i3, str3, i4, (i7 & 64) != 0 ? 0 : i5, (i7 & 128) != 0 ? 1 : i6, (i7 & 256) != 0 ? true : z, str4, (i7 & 1024) != 0 ? false : z2);
    }
}
