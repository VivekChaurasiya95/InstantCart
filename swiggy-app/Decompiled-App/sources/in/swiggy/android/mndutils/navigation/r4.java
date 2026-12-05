package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class r4 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThemeType f57373a;
    public final in.swiggy.android.commonsui.model.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BottomBarItemThemeConfig f57374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f57375d;

    public r4(ThemeType themeType, in.swiggy.android.commonsui.model.b bVar, BottomBarItemThemeConfig bottomBarItemThemeConfig, boolean z) {
        this.f57373a = themeType;
        this.b = bVar;
        this.f57374c = bottomBarItemThemeConfig;
        this.f57375d = z;
    }

    public final boolean a() {
        return this.f57375d;
    }

    public final in.swiggy.android.commonsui.model.b b() {
        return this.b;
    }

    public final BottomBarItemThemeConfig c() {
        return this.f57374c;
    }

    public final ThemeType d() {
        return this.f57373a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r4)) {
            return false;
        }
        r4 r4Var = (r4) obj;
        return this.f57373a == r4Var.f57373a && Intrinsics.e(this.b, r4Var.b) && Intrinsics.e(this.f57374c, r4Var.f57374c) && this.f57375d == r4Var.f57375d;
    }

    public final int hashCode() {
        ThemeType themeType = this.f57373a;
        int iHashCode = (themeType == null ? 0 : themeType.hashCode()) * 31;
        in.swiggy.android.commonsui.model.b bVar = this.b;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.f32299a.hashCode())) * 31;
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.f57374c;
        return Boolean.hashCode(this.f57375d) + ((iHashCode2 + (bottomBarItemThemeConfig != null ? bottomBarItemThemeConfig.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "UpdateLocationHeaderTheme(themeType=" + this.f57373a + ", imAddressSelectorTheme=" + this.b + ", themeConfig=" + this.f57374c + ", animate=" + this.f57375d + ")";
    }
}
