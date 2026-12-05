package in.swiggy.android.mndutils.theming;

import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.listingkit.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BottomBarItemThemeConfig f57449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThemeType f57450d;

    public d(BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
        this.f57449c = bottomBarItemThemeConfig;
        this.f57450d = themeType;
    }

    @Override // in.swiggy.android.listingkit.e
    public final BottomBarItemThemeConfig D() {
        return this.f57449c;
    }

    @Override // in.swiggy.android.listingkit.e
    public final ThemeType E() {
        return this.f57450d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f57449c, dVar.f57449c) && this.f57450d == dVar.f57450d;
    }

    public final int hashCode() {
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.f57449c;
        int iHashCode = (bottomBarItemThemeConfig == null ? 0 : bottomBarItemThemeConfig.hashCode()) * 31;
        ThemeType themeType = this.f57450d;
        return iHashCode + (themeType != null ? themeType.hashCode() : 0);
    }

    public final String toString() {
        return "Skeleton(themeConfig=" + this.f57449c + ", themeType=" + this.f57450d + ")";
    }
}
