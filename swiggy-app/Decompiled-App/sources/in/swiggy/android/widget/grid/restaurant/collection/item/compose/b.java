package in.swiggy.android.widget.grid.restaurant.collection.item.compose;

import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f72852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f72853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f72854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f72855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f72856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72857i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72858j;

    public b(String str, String str2, String str3, String str4, int i2, int i3, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        str2.getClass();
        str3.getClass();
        this.f72851c = str;
        this.f72852d = str2;
        this.f72853e = str3;
        this.f72854f = str4;
        this.f72855g = i2;
        this.f72856h = i3;
        this.f72857i = aVar;
        this.f72858j = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f72851c, bVar.f72851c) && Intrinsics.e(this.f72852d, bVar.f72852d) && Intrinsics.e(this.f72853e, bVar.f72853e) && Intrinsics.e(this.f72854f, bVar.f72854f) && this.f72855g == bVar.f72855g && this.f72856h == bVar.f72856h && Intrinsics.e(this.f72857i, bVar.f72857i) && Intrinsics.e(this.f72858j, bVar.f72858j);
    }

    public final int hashCode() {
        return this.f72858j.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f72857i, androidx.camera.camera2.internal.l.b(this.f72856h, androidx.camera.camera2.internal.l.b(this.f72855g, w.b(w.b(w.b(this.f72851c.hashCode() * 31, 31, this.f72852d), 31, this.f72853e), 31, this.f72854f), 31), 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f72858j;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f72851c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f72857i;
    }

    public final String toString() {
        StringBuilder sbW = w.w("GridRestaurantBrandBannerUiItem(id=", this.f72851c, ", title=", this.f72852d, ", assetId=");
        androidx.compose.ui.unit.a.z(sbW, this.f72853e, ", imageUrl=", this.f72854f, ", imageWidthPx=");
        androidx.camera.camera2.internal.l.B(this.f72855g, this.f72856h, ", imageHeightPx=", ", widthDimension=", sbW);
        sbW.append(this.f72857i);
        sbW.append(", heightDimension=");
        sbW.append(this.f72858j);
        sbW.append(")");
        return sbW.toString();
    }
}
