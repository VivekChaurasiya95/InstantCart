package in.swiggy.android.mndutils.theming;

import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.listingkit.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BottomBarItemThemeConfig f57441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThemeType f57442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.model.b f57443e;

    public a(in.swiggy.android.commonsui.model.b bVar, BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
        this.f57441c = bottomBarItemThemeConfig;
        this.f57442d = themeType;
        this.f57443e = bVar;
    }

    @Override // in.swiggy.android.listingkit.e
    public final BottomBarItemThemeConfig D() {
        return this.f57441c;
    }

    @Override // in.swiggy.android.listingkit.e
    public final ThemeType E() {
        return this.f57442d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f57441c, aVar.f57441c) && this.f57442d == aVar.f57442d && Intrinsics.e(this.f57443e, aVar.f57443e);
    }

    public final int hashCode() {
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.f57441c;
        int iHashCode = (bottomBarItemThemeConfig == null ? 0 : bottomBarItemThemeConfig.hashCode()) * 31;
        ThemeType themeType = this.f57442d;
        int iHashCode2 = (iHashCode + (themeType == null ? 0 : themeType.hashCode())) * 31;
        in.swiggy.android.commonsui.model.b bVar = this.f57443e;
        return iHashCode2 + (bVar != null ? bVar.f32299a.hashCode() : 0);
    }

    public final String toString() {
        return "ClusterCard(themeConfig=" + this.f57441c + ", themeType=" + this.f57442d + ", imAddressSelectorTheme=" + this.f57443e + ")";
    }
}
