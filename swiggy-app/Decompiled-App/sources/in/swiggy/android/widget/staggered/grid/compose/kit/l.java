package in.swiggy.android.widget.staggered.grid.compose.kit;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78723a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f78727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f78728g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f78729h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f78730i;

    public l(String str, float f2, float f3, float f4, float f5, e eVar, String str2, float f6, k kVar) {
        this.f78723a = str;
        this.b = f2;
        this.f78724c = f3;
        this.f78725d = f4;
        this.f78726e = f5;
        this.f78727f = eVar;
        this.f78728g = str2;
        this.f78729h = f6;
        this.f78730i = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f78723a.equals(lVar.f78723a) && Float.compare(this.b, lVar.b) == 0 && Float.compare(this.f78724c, lVar.f78724c) == 0 && Float.compare(this.f78725d, lVar.f78725d) == 0 && Float.compare(this.f78726e, lVar.f78726e) == 0 && this.f78727f.equals(lVar.f78727f) && Intrinsics.e(this.f78728g, lVar.f78728g) && Float.compare(this.f78729h, lVar.f78729h) == 0 && this.f78730i.equals(lVar.f78730i);
    }

    public final int hashCode() {
        int iHashCode = (this.f78727f.hashCode() + a1.c(this.f78726e, a1.c(this.f78725d, a1.c(this.f78724c, a1.c(this.b, this.f78723a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        String str = this.f78728g;
        return this.f78730i.hashCode() + a1.c(this.f78729h, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("StaggeredTileUi(id=", this.f78723a, ", widthFraction=", this.b, ", heightFraction=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f78724c, ", leftFraction=", this.f78725d, ", topFraction=");
        sbJ.append(this.f78726e);
        sbJ.append(", corner=");
        sbJ.append(this.f78727f);
        sbJ.append(", borderColorHex=");
        sbJ.append(this.f78728g);
        sbJ.append(", borderWidthDp=");
        sbJ.append(this.f78729h);
        sbJ.append(", content=");
        sbJ.append(this.f78730i);
        sbJ.append(")");
        return sbJ.toString();
    }
}
