package in.swiggy.android.widget.menu.header.compose.kit;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuHeaderBackgroundKind f75490a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f75491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f75492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f75493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MenuHeaderGradientDirection f75494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f75495g;

    public c(MenuHeaderBackgroundKind menuHeaderBackgroundKind, String str, float f2, ArrayList arrayList, List list, MenuHeaderGradientDirection menuHeaderGradientDirection, boolean z, int i2) {
        menuHeaderBackgroundKind = (i2 & 1) != 0 ? MenuHeaderBackgroundKind.Default : menuHeaderBackgroundKind;
        str = (i2 & 2) != 0 ? "" : str;
        f2 = (i2 & 4) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2;
        List list2 = (i2 & 8) != 0 ? EmptyList.f87280a : arrayList;
        list = (i2 & 16) != 0 ? EmptyList.f87280a : list;
        menuHeaderGradientDirection = (i2 & 32) != 0 ? MenuHeaderGradientDirection.TopToBottom : menuHeaderGradientDirection;
        z = (i2 & 64) != 0 ? false : z;
        menuHeaderBackgroundKind.getClass();
        str.getClass();
        list2.getClass();
        list.getClass();
        menuHeaderGradientDirection.getClass();
        this.f75490a = menuHeaderBackgroundKind;
        this.b = str;
        this.f75491c = f2;
        this.f75492d = list2;
        this.f75493e = list;
        this.f75494f = menuHeaderGradientDirection;
        this.f75495g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f75490a == cVar.f75490a && Intrinsics.e(this.b, cVar.b) && Float.compare(this.f75491c, cVar.f75491c) == 0 && Intrinsics.e(this.f75492d, cVar.f75492d) && Intrinsics.e(this.f75493e, cVar.f75493e) && this.f75494f == cVar.f75494f && this.f75495g == cVar.f75495g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f75495g) + ((this.f75494f.hashCode() + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.appcompat.widget.a1.c(this.f75491c, defpackage.w.b(this.f75490a.hashCode() * 31, 31, this.b), 31), 31, this.f75492d), 31, this.f75493e)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuHeaderBackgroundUiData(kind=");
        sb.append(this.f75490a);
        sb.append(", overlayColor=");
        sb.append(this.b);
        sb.append(", overlayOpacity=");
        sb.append(this.f75491c);
        sb.append(", overlayGradientColors=");
        sb.append(this.f75492d);
        sb.append(", overlayGradientStops=");
        sb.append(this.f75493e);
        sb.append(", overlayGradientDirection=");
        sb.append(this.f75494f);
        sb.append(", fadeLeadingGradientColorsOverImage=");
        return defpackage.w.q(sb, this.f75495g, ")");
    }
}
