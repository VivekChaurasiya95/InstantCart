package in.swiggy.dls.componentkit.basecrouton.models;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80152a;
    public final in.swiggy.android.dls.imageloading.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f80153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f80154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f80155e;

    public t0(String str, in.swiggy.android.dls.imageloading.a aVar, Integer num, Integer num2, Float f2) {
        this.f80152a = str;
        this.b = aVar;
        this.f80153c = num;
        this.f80154d = num2;
        this.f80155e = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f80152a.equals(t0Var.f80152a) && this.b.equals(t0Var.b) && Intrinsics.e(this.f80153c, t0Var.f80153c) && Intrinsics.e(this.f80154d, t0Var.f80154d) && Intrinsics.e(this.f80155e, t0Var.f80155e);
    }

    public final int hashCode() {
        int iB = x0.b(this.b, this.f80152a.hashCode() * 31, 31);
        Integer num = this.f80153c;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f80154d;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f2 = this.f80155e;
        return iHashCode2 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailingIconAssetData(assetId=");
        sb.append(this.f80152a);
        sb.append(", imageBuilder=");
        sb.append(this.b);
        sb.append(", widthPx=");
        a1.A(sb, this.f80153c, ", heightPx=", this.f80154d, ", cornerRadiusPx=");
        sb.append(this.f80155e);
        sb.append(")");
        return sb.toString();
    }
}
