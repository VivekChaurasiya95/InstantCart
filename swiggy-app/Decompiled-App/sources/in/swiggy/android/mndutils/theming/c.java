package in.swiggy.android.mndutils.theming;

import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.listingkit.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BottomBarItemThemeConfig f57446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThemeType f57447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.model.b f57448e;

    public c(in.swiggy.android.commonsui.model.b bVar, BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
        this.f57446c = bottomBarItemThemeConfig;
        this.f57447d = themeType;
        this.f57448e = bVar;
    }

    @Override // in.swiggy.android.listingkit.e
    public final BottomBarItemThemeConfig D() {
        return this.f57446c;
    }

    @Override // in.swiggy.android.listingkit.e
    public final ThemeType E() {
        return this.f57447d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f57446c.equals(cVar.f57446c) && this.f57447d == cVar.f57447d && Intrinsics.e(this.f57448e, cVar.f57448e);
    }

    public final int hashCode() {
        int iHashCode = this.f57446c.hashCode() * 31;
        ThemeType themeType = this.f57447d;
        int iHashCode2 = (iHashCode + (themeType == null ? 0 : themeType.hashCode())) * 31;
        in.swiggy.android.commonsui.model.b bVar = this.f57448e;
        return iHashCode2 + (bVar != null ? bVar.f32299a.hashCode() : 0);
    }

    public final String toString() {
        return "Pathway(themeConfig=" + this.f57446c + ", themeType=" + this.f57447d + ", imAddressSelectorTheme=" + this.f57448e + ")";
    }
}
