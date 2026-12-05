package in.swiggy.android.widget.menu.category.footer.compose.kit;

import androidx.appcompat.widget.a1;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f74891d = 16.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f74892e = 24.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f74893f = 16.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f74894g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k2 f74895h = new k2(1.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l2 f74896i = l2.b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f74897j = "MenuCategoryDividerUiItem";

    public a(String str) {
        this.f74890c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f74890c, aVar.f74890c) && Float.compare(this.f74891d, aVar.f74891d) == 0 && Float.compare(this.f74892e, aVar.f74892e) == 0 && Float.compare(this.f74893f, aVar.f74893f) == 0 && Float.compare(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) == 0 && Float.compare(this.f74894g, aVar.f74894g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f74894g) + a1.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a1.c(this.f74893f, a1.c(this.f74892e, a1.c(this.f74891d, this.f74890c.hashCode() * 31, 31), 31), 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f74897j;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f74896i;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f74890c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f74895h;
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("MenuCategoryDividerUiItem(id=", this.f74890c, ", paddingStartDp=", this.f74891d, ", paddingTopDp=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f74892e, ", paddingEndDp=", this.f74893f, ", paddingBottomDp=0.0, heightDp=");
        return androidx.activity.a.h(this.f74894g, ")", sbJ);
    }
}
