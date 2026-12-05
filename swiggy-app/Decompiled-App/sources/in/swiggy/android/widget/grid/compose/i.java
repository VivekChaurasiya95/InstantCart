package in.swiggy.android.widget.grid.compose;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71610a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GridBackgroundMediaUi f71611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GridBackgroundScaleUi f71612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f71613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f71614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f71615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f71616h;

    public i(String str, String str2, GridBackgroundMediaUi gridBackgroundMediaUi, GridBackgroundScaleUi gridBackgroundScaleUi, boolean z, float f2, List list, int i2) {
        gridBackgroundMediaUi.getClass();
        gridBackgroundScaleUi.getClass();
        list.getClass();
        this.f71610a = str;
        this.b = str2;
        this.f71611c = gridBackgroundMediaUi;
        this.f71612d = gridBackgroundScaleUi;
        this.f71613e = z;
        this.f71614f = f2;
        this.f71615g = list;
        this.f71616h = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f71610a, iVar.f71610a) && Intrinsics.e(this.b, iVar.b) && this.f71611c == iVar.f71611c && this.f71612d == iVar.f71612d && this.f71613e == iVar.f71613e && Float.compare(this.f71614f, iVar.f71614f) == 0 && Intrinsics.e(this.f71615g, iVar.f71615g) && this.f71616h == iVar.f71616h;
    }

    public final int hashCode() {
        String str = this.f71610a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return Integer.hashCode(this.f71616h) + androidx.camera.camera2.internal.l.d(androidx.appcompat.widget.a1.c(this.f71614f, defpackage.w.c((this.f71612d.hashCode() + ((this.f71611c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.f71613e), 31), 31, this.f71615g);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("GridBackgroundUiModel(colorHex=", this.f71610a, ", imageUrl=", this.b, ", mediaType=");
        sbW.append(this.f71611c);
        sbW.append(", scale=");
        sbW.append(this.f71612d);
        sbW.append(", blur=");
        sbW.append(this.f71613e);
        sbW.append(", opacity=");
        sbW.append(this.f71614f);
        sbW.append(", gradientColorsHex=");
        sbW.append(this.f71615g);
        sbW.append(", gradientAngleDegrees=");
        sbW.append(this.f71616h);
        sbW.append(")");
        return sbW.toString();
    }
}
