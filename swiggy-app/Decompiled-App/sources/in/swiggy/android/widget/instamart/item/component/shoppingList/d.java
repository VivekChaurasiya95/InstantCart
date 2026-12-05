package in.swiggy.android.widget.instamart.item.component.shoppingList;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f74072a;
    public final ItemStyle b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f74074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74075e;

    public d(in.swiggy.android.dls.imageloading.e eVar, ItemStyle itemStyle, int i2, boolean z, String str) {
        this.f74072a = eVar;
        this.b = itemStyle;
        this.f74073c = i2;
        this.f74074d = z;
        this.f74075e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f74072a.equals(dVar.f74072a) && Intrinsics.e(this.b, dVar.b) && this.f74073c == dVar.f74073c && this.f74074d == dVar.f74074d && Intrinsics.e(this.f74075e, dVar.f74075e);
    }

    public final int hashCode() {
        int iHashCode = this.f74072a.hashCode() * 31;
        ItemStyle itemStyle = this.b;
        int iC = w.c(l.b(this.f74073c, (iHashCode + (itemStyle == null ? 0 : itemStyle.hashCode())) * 31, 31), 31, this.f74074d);
        String str = this.f74075e;
        return iC + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageDataModel(imageData=");
        sb.append(this.f74072a);
        sb.append(", imageStyle=");
        sb.append(this.b);
        sb.append(", overlapPercentage=");
        com.swiggy.gandalf.widgets.v2.h.B(sb, this.f74073c, ", isAnimated=", this.f74074d, ", themeBackgroundColor=");
        return l.v(sb, this.f74075e, ")");
    }
}
