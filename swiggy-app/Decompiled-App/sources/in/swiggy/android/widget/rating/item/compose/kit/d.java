package in.swiggy.android.widget.rating.item.compose.kit;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f76579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f76580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f76581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f76582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f76583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f76584j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f76585k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f76586l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f76587m;

    public d(String str, String str2, String str3, String str4, in.swiggy.android.dls.imageloading.a aVar, int i2, String str5, String str6, boolean z, int i3, int i4) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        this.f76577c = str;
        this.f76578d = str2;
        this.f76579e = str3;
        this.f76580f = str4;
        this.f76581g = aVar;
        this.f76582h = i2;
        this.f76583i = str5;
        this.f76584j = str6;
        this.f76585k = z;
        this.f76586l = i3;
        this.f76587m = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f76577c, dVar.f76577c) && Intrinsics.e(this.f76578d, dVar.f76578d) && Intrinsics.e(this.f76579e, dVar.f76579e) && Intrinsics.e(this.f76580f, dVar.f76580f) && Intrinsics.e(this.f76581g, dVar.f76581g) && this.f76582h == dVar.f76582h && Intrinsics.e(this.f76583i, dVar.f76583i) && Intrinsics.e(this.f76584j, dVar.f76584j) && this.f76585k == dVar.f76585k && this.f76586l == dVar.f76586l && this.f76587m == dVar.f76587m;
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(this.f76577c.hashCode() * 31, 31, this.f76578d), 31, this.f76579e), 31, this.f76580f);
        in.swiggy.android.dls.imageloading.a aVar = this.f76581g;
        return Integer.hashCode(this.f76587m) + l.b(this.f76586l, w.c(w.b(w.b(l.b(this.f76582h, (iB + (aVar == null ? 0 : aVar.hashCode())) * 31, 31), 31, this.f76583i), 31, this.f76584j), 31, this.f76585k), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "rating_item";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76577c;
    }

    public final String toString() {
        StringBuilder sbW = w.w("RatingItemUiItem(id=", this.f76577c, ", title=", this.f76578d, ", description=");
        androidx.compose.ui.unit.a.z(sbW, this.f76579e, ", assetId=", this.f76580f, ", imageBuilder=");
        sbW.append(this.f76581g);
        sbW.append(", rating=");
        sbW.append(this.f76582h);
        sbW.append(", review=");
        androidx.compose.ui.unit.a.z(sbW, this.f76583i, ", reviewHint=", this.f76584j, ", showDivider=");
        h.C(sbW, this.f76585k, ", bottomCornerRadiusDp=", this.f76586l, ", bottomPaddingDp=");
        return l.r(sbW, this.f76587m, ")");
    }
}
