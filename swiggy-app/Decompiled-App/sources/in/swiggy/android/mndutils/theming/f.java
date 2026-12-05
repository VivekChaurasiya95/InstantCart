package in.swiggy.android.mndutils.theming;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.mndutils.navigation.r4;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarBackgroundDetails;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f57453a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.listingkit.e[] f57454c = new in.swiggy.android.listingkit.e[5];

    public f(MutableLiveData mutableLiveData, in.swiggy.android.food.pageviewmodels.e eVar) {
        this.f57453a = mutableLiveData;
        this.b = eVar;
    }

    public static void a(f fVar) {
        fVar.g(fVar.b(), false, true);
    }

    public final in.swiggy.android.listingkit.e b() {
        in.swiggy.android.listingkit.e[] eVarArr = this.f57454c;
        int length = eVarArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                return null;
            }
            in.swiggy.android.listingkit.e eVar = eVarArr[i2];
            if ((eVar != null ? eVar.D() : null) == null) {
                if ((eVar != null ? eVar.E() : null) == null) {
                    i2++;
                }
            }
            return eVar;
        }
    }

    public final boolean c() {
        return b() instanceof a;
    }

    public final boolean d() {
        in.swiggy.android.listingkit.e eVarB = b();
        return (eVarB != null ? eVarB.E() : null) != ThemeType.THEME_TYPE_DARK;
    }

    public final boolean e() {
        return b() instanceof e;
    }

    public final void f(BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
        this.f57454c[4] = new d(bottomBarItemThemeConfig, themeType);
        g(b(), false, true);
    }

    public final void g(in.swiggy.android.listingkit.e eVar, boolean z, boolean z2) {
        ThemeType themeTypeE;
        in.swiggy.android.commonsui.model.b bVar;
        BottomBarItemThemeConfig bottomBarItemThemeConfig;
        BottomBarBackgroundDetails selectedBackgroundDetails;
        BottomBarItemThemeConfig bottomBarItemThemeConfig2;
        if (eVar == null || (themeTypeE = eVar.E()) == null) {
            themeTypeE = ThemeType.THEME_TYPE_LIGHT;
        }
        String color = null;
        BottomBarItemThemeConfig bottomBarItemThemeConfigD = eVar != null ? eVar.D() : null;
        in.swiggy.android.listingkit.e[] eVarArr = this.f57454c;
        in.swiggy.android.listingkit.e eVar2 = eVarArr[1];
        a aVar = eVar2 instanceof a ? (a) eVar2 : null;
        if (aVar == null || (bVar = aVar.f57443e) == null) {
            in.swiggy.android.listingkit.e eVar3 = eVarArr[2];
            c cVar = eVar3 instanceof c ? (c) eVar3 : null;
            bVar = cVar != null ? cVar.f57448e : null;
            if (bVar == null) {
                in.swiggy.android.listingkit.e eVar4 = eVarArr[3];
                bVar = null;
            }
        }
        if (z2) {
            boolean z3 = eVar instanceof b;
            b bVar2 = z3 ? (b) eVar : null;
            String selectedTextColor = (bVar2 == null || (bottomBarItemThemeConfig2 = bVar2.f57444c) == null) ? null : bottomBarItemThemeConfig2.getSelectedTextColor();
            b bVar3 = z3 ? (b) eVar : null;
            if (bVar3 != null && (bottomBarItemThemeConfig = bVar3.f57444c) != null && (selectedBackgroundDetails = bottomBarItemThemeConfig.getSelectedBackgroundDetails()) != null) {
                color = selectedBackgroundDetails.getColor();
            }
            Function2 function2 = this.b;
            if (function2 != null) {
                if (selectedTextColor == null) {
                    selectedTextColor = "";
                }
                if (color == null) {
                    color = "";
                }
                function2.invoke(selectedTextColor, color);
            }
        }
        MutableLiveData mutableLiveData = this.f57453a;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(new l(new r4(themeTypeE, bVar, bottomBarItemThemeConfigD, z)));
        }
    }
}
