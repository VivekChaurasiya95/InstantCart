package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarBackgroundDetails;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mndutils.theming.f f42816a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f42817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f42819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f42820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f42821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f42822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f42823i;

    public f(in.swiggy.android.mndutils.theming.f fVar, b2 b2Var, boolean z) {
        fVar.getClass();
        this.f42816a = fVar;
        this.b = b2Var;
        this.f42817c = z;
        this.f42818d = -1;
        this.f42819e = new ObservableInt(0);
        this.f42820f = "#000000";
        this.f42821g = new ObservableBoolean(false);
        this.f42822h = new ObservableBoolean(false);
        this.f42823i = new ObservableBoolean(true);
    }

    public final void a() {
        if (this.f42818d == Integer.MIN_VALUE) {
            return;
        }
        this.f42818d = Integer.MIN_VALUE;
        BottomBarItemThemeConfig bottomBarItemThemeConfig = in.swiggy.android.widget.clustercard.kit.a.f69459a;
        in.swiggy.android.commonsui.model.b bVar = new in.swiggy.android.commonsui.model.b(bottomBarItemThemeConfig.getSelectedTextColor());
        int iQ = com.facebook.appevents.internal.e.Q(bottomBarItemThemeConfig.getSelectedBackgroundDetails().getColor(), 0);
        this.f42822h.f(true);
        this.f42821g.f(false);
        this.f42819e.f(iQ);
        ThemeType themeType = ThemeType.THEME_TYPE_LIGHT;
        in.swiggy.android.mndutils.theming.f fVar = this.f42816a;
        fVar.f57454c[1] = new in.swiggy.android.mndutils.theming.a(bVar, bottomBarItemThemeConfig, themeType);
        fVar.g(fVar.b(), false, true);
        c(bottomBarItemThemeConfig.getSelectedTextColor());
    }

    public final void b(int i2, ArrayList arrayList) {
        BottomBarBackgroundDetails selectedBackgroundDetails;
        String selectedTextColor;
        arrayList.getClass();
        if (this.f42817c) {
            a();
            return;
        }
        if (i2 < 0 || i2 >= arrayList.size() || i2 == this.f42818d) {
            return;
        }
        in.swiggy.android.mndutils.theming.f fVar = this.f42816a;
        boolean z = fVar.b() instanceof in.swiggy.android.mndutils.theming.a;
        this.f42818d = i2;
        BottomBarItemThemeConfig bottomBarItemThemeConfigB = ((in.swiggy.android.tejas.im.clustercard.data.h) arrayList.get(i2)).b();
        in.swiggy.android.commonsui.model.b bVar = (bottomBarItemThemeConfigB == null || (selectedTextColor = bottomBarItemThemeConfigB.getSelectedTextColor()) == null) ? null : new in.swiggy.android.commonsui.model.b(selectedTextColor);
        int iQ = com.facebook.appevents.internal.e.Q((bottomBarItemThemeConfigB == null || (selectedBackgroundDetails = bottomBarItemThemeConfigB.getSelectedBackgroundDetails()) == null) ? null : selectedBackgroundDetails.getColor(), 0);
        this.f42822h.f(true);
        this.f42821g.f(z);
        this.f42819e.f(iQ);
        fVar.f57454c[1] = new in.swiggy.android.mndutils.theming.a(bVar, bottomBarItemThemeConfigB, bottomBarItemThemeConfigB != null ? ThemeType.THEME_TYPE_LIGHT : null);
        fVar.g(fVar.b(), z, true);
        c(bottomBarItemThemeConfigB != null ? bottomBarItemThemeConfigB.getSelectedTextColor() : null);
    }

    public final void c(String str) {
        b2 b2Var = this.b;
        if (b2Var == null || !b2Var.f42790k.b) {
            return;
        }
        if (str == null) {
            b2Var.R3();
            return;
        }
        this.f42820f = str;
        if (b2Var.f42783d) {
            b2Var.n.f(in.swiggy.android.foodcartcommons.services.c.N(str, 0));
            b2Var.f42792m.f(in.swiggy.android.foodcartcommons.services.c.N("#00000000", 0));
            int iN = in.swiggy.android.foodcartcommons.services.c.N(str, 0);
            in.swiggy.android.commons.utils.w.e("WishlistTheme", "Icon color: " + str + ", parsed: " + iN);
            b2Var.o.f(Integer.valueOf(iN));
        }
    }

    public final void d() {
        b2 b2Var;
        ObservableBoolean observableBoolean = this.f42822h;
        if (observableBoolean.b && (b2Var = this.b) != null) {
            b2Var.R3();
        }
        this.f42818d = -1;
        observableBoolean.f(false);
        this.f42821g.f(false);
        this.f42819e.f(0);
        this.f42823i.f(true);
        in.swiggy.android.mndutils.theming.f fVar = this.f42816a;
        fVar.f57454c[1] = null;
        fVar.g(fVar.b(), false, true);
        this.f42820f = "#000000";
    }
}
