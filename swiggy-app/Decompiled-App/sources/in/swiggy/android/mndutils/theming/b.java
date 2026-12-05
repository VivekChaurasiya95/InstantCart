package in.swiggy.android.mndutils.theming;

import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.listingkit.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BottomBarItemThemeConfig f57444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThemeType f57445d;

    public b(BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
        this.f57444c = bottomBarItemThemeConfig;
        this.f57445d = themeType;
    }

    @Override // in.swiggy.android.listingkit.e
    public final BottomBarItemThemeConfig D() {
        return this.f57444c;
    }

    @Override // in.swiggy.android.listingkit.e
    public final ThemeType E() {
        return this.f57445d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f57444c, bVar.f57444c) && this.f57445d == bVar.f57445d;
    }

    public final int hashCode() {
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.f57444c;
        int iHashCode = (bottomBarItemThemeConfig == null ? 0 : bottomBarItemThemeConfig.hashCode()) * 31;
        ThemeType themeType = this.f57445d;
        return (iHashCode + (themeType != null ? themeType.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "Masthead(themeConfig=" + this.f57444c + ", themeType=" + this.f57445d + ", imAddressSelectorTheme=null)";
    }
}
