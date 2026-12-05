package in.swiggy.android.widget.dish.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70960a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f70962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f70963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f70964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f70965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f70966h;

    public /* synthetic */ u(String str, String str2, String str3, int i2, int i3, boolean z, String str4, int i4) {
        this(str, str2, str3, i2, (i4 & 16) != 0 ? 0 : i3, 1, (i4 & 64) != 0 ? true : z, str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f70960a, uVar.f70960a) && Intrinsics.e(this.b, uVar.b) && Intrinsics.e(this.f70961c, uVar.f70961c) && this.f70962d == uVar.f70962d && this.f70963e == uVar.f70963e && this.f70964f == uVar.f70964f && this.f70965g == uVar.f70965g && Intrinsics.e(this.f70966h, uVar.f70966h);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f70960a.hashCode() * 31, 31, this.b);
        String str = this.f70961c;
        int iC = defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f70964f, androidx.camera.camera2.internal.l.b(this.f70963e, androidx.camera.camera2.internal.l.b(this.f70962d, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31, this.f70965g);
        String str2 = this.f70966h;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("DishPdpCrossSellAnchor(dishId=", this.f70960a, ", anchorPlacementKey=", this.b, ", category=");
        androidx.compose.ui.unit.a.y(sbW, this.f70961c, ", slotPosition=", this.f70962d, ", anchorHorizontalPosition=");
        androidx.camera.camera2.internal.l.B(this.f70963e, this.f70964f, ", anchorHorizontalSpan=", ", showCrossSellBottomDivider=", sbW);
        sbW.append(this.f70965g);
        sbW.append(", anchorDishName=");
        sbW.append(this.f70966h);
        sbW.append(")");
        return sbW.toString();
    }

    public u(String str, String str2, String str3, int i2, int i3, int i4, boolean z, String str4) {
        str2.getClass();
        this.f70960a = str;
        this.b = str2;
        this.f70961c = str3;
        this.f70962d = i2;
        this.f70963e = i3;
        this.f70964f = i4;
        this.f70965g = z;
        this.f70966h = str4;
    }
}
