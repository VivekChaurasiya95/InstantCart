package in.swiggy.android.feature.search.facets;

import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;

/* JADX INFO: loaded from: classes6.dex */
public class u implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f50377a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f50378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f50379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThemeType f50380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f50381f;

    public u(float f2, boolean z, boolean z2, boolean z3, ThemeType themeType, float f3, int i2) {
        z = (i2 & 2) != 0 ? false : z;
        z2 = (i2 & 4) != 0 ? false : z2;
        z3 = (i2 & 8) != 0 ? false : z3;
        themeType = (i2 & 16) != 0 ? ThemeType.THEME_TYPE_LIGHT : themeType;
        f3 = (i2 & 32) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f3;
        themeType.getClass();
        this.f50377a = f2;
        this.b = z;
        this.f50378c = z2;
        this.f50379d = z3;
        this.f50380e = themeType;
        this.f50381f = f3;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.j
    public final ThemeType r1() {
        return this.f50380e;
    }
}
