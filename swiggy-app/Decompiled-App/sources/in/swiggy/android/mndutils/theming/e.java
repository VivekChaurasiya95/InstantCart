package in.swiggy.android.mndutils.theming;

import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.listingkit.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BottomBarItemThemeConfig f57451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThemeType f57452d;

    public e(BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
        this.f57451c = bottomBarItemThemeConfig;
        this.f57452d = themeType;
    }

    @Override // in.swiggy.android.listingkit.e
    public final BottomBarItemThemeConfig D() {
        return this.f57451c;
    }

    @Override // in.swiggy.android.listingkit.e
    public final ThemeType E() {
        return this.f57452d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f57451c, eVar.f57451c) && this.f57452d == eVar.f57452d;
    }

    public final int hashCode() {
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.f57451c;
        int iHashCode = (bottomBarItemThemeConfig == null ? 0 : bottomBarItemThemeConfig.hashCode()) * 31;
        ThemeType themeType = this.f57452d;
        return iHashCode + (themeType != null ? themeType.hashCode() : 0);
    }

    public final String toString() {
        return "ThemeDrop(themeConfig=" + this.f57451c + ", themeType=" + this.f57452d + ")";
    }
}
