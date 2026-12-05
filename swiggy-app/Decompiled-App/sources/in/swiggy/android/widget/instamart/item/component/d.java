package in.swiggy.android.widget.instamart.item.component;

import in.swiggy.dls.im.componentkit.items.k1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f73931a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.grid.viewModel.e f73934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k1 f73935f;

    public d(in.swiggy.android.dls.imageloading.e eVar, List list, String str, String str2, in.swiggy.android.widget.instamart.item.grid.viewModel.e eVar2, k1 k1Var) {
        list.getClass();
        this.f73931a = eVar;
        this.b = list;
        this.f73932c = str;
        this.f73933d = str2;
        this.f73934e = eVar2;
        this.f73935f = k1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f73931a.equals(dVar.f73931a) && this.b.equals(dVar.b) && Intrinsics.e(this.f73932c, dVar.f73932c) && Intrinsics.e(this.f73933d, dVar.f73933d) && Float.compare(0.4f, 0.4f) == 0 && this.f73934e == dVar.f73934e && Intrinsics.e(this.f73935f, dVar.f73935f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(this.f73931a.hashCode() * 31, 31, this.b);
        String str = this.f73932c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f73933d;
        int iHashCode2 = (this.f73934e.hashCode() + androidx.appcompat.widget.a1.c(0.4f, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 923521, 31)) * 31;
        k1 k1Var = this.f73935f;
        return iHashCode2 + (k1Var != null ? k1Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BasicItemDataModel(imageData=");
        sb.append(this.f73931a);
        sb.append(", imageIds=");
        sb.append(this.b);
        sb.append(", title=");
        androidx.compose.ui.unit.a.z(sb, this.f73932c, ", description=", this.f73933d, ", imageWidth=null, imageHeight=null, padding=null, alpha=0.4, onItemClick=");
        sb.append(this.f73934e);
        sb.append(", viewSimilarDataModel=");
        sb.append(this.f73935f);
        sb.append(")");
        return sb.toString();
    }
}
