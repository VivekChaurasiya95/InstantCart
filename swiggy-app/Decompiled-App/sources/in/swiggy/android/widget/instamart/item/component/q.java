package in.swiggy.android.widget.instamart.item.component;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f73992a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f73993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f73994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f73995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f73996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f73997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f73998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f73999i;

    public q(in.swiggy.android.dls.imageloading.e eVar, String str, Function0 function0, p pVar, p pVar2, int i2, int i3, String str2, in.swiggy.android.dls.imageloading.e eVar2) {
        this.f73992a = eVar;
        this.b = str;
        this.f73993c = function0;
        this.f73994d = pVar;
        this.f73995e = pVar2;
        this.f73996f = i2;
        this.f73997g = i3;
        this.f73998h = str2;
        this.f73999i = eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f73992a, qVar.f73992a) && Intrinsics.e(this.b, qVar.b) && this.f73993c.equals(qVar.f73993c) && Intrinsics.e(this.f73994d, qVar.f73994d) && Intrinsics.e(this.f73995e, qVar.f73995e) && this.f73996f == qVar.f73996f && this.f73997g == qVar.f73997g && Intrinsics.e(this.f73998h, qVar.f73998h) && Intrinsics.e(this.f73999i, qVar.f73999i);
    }

    public final int hashCode() {
        in.swiggy.android.dls.imageloading.e eVar = this.f73992a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        String str = this.b;
        int iE = androidx.activity.a.e(this.f73993c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        p pVar = this.f73994d;
        int iHashCode2 = (iE + (pVar == null ? 0 : pVar.hashCode())) * 31;
        p pVar2 = this.f73995e;
        int iB = androidx.camera.camera2.internal.l.b(this.f73997g, androidx.camera.camera2.internal.l.b(this.f73996f, (iHashCode2 + (pVar2 == null ? 0 : pVar2.hashCode())) * 31, 31), 31);
        String str2 = this.f73998h;
        int iHashCode3 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar2 = this.f73999i;
        return iHashCode3 + (eVar2 != null ? eVar2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MultiCategoryRecentlyBrowsedItemDataModel(imageData=");
        sb.append(this.f73992a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", onItemClick=");
        sb.append(this.f73993c);
        sb.append(", borderGradient=");
        sb.append(this.f73994d);
        sb.append(", backgroundGradient=");
        sb.append(this.f73995e);
        sb.append(", dimensionWidth=");
        sb.append(this.f73996f);
        sb.append(", dimensionHeight=");
        androidx.compose.ui.unit.a.x(sb, this.f73997g, ", backgroundColor=", this.f73998h, ", backgroundImageData=");
        sb.append(this.f73999i);
        sb.append(")");
        return sb.toString();
    }
}
