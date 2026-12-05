package in.swiggy.android.dish.dishviewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dagger.r1;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43562a;
    public final /* synthetic */ i0 b;

    public /* synthetic */ g0(i0 i0Var, int i2) {
        this.f43562a = i2;
        this.b = i0Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f43562a;
        int i3 = 9;
        int i4 = 8;
        i0 i0Var = this.b;
        switch (i2) {
            case 0:
                i0 i0Var2 = this.b;
                g0 g0Var = new g0(i0Var2, i4);
                g0 g0Var2 = new g0(i0Var2, i3);
                GridDishItemViewModel$addButtomDataModel$2$1 gridDishItemViewModel$addButtomDataModel$2$1 = new GridDishItemViewModel$addButtomDataModel$2$1(0, i0Var2, i0.class, "launchCart", "launchCart()V", 0);
                in.swiggy.dls.componentkit.menuitem.i0 i0Var3 = (in.swiggy.dls.componentkit.menuitem.i0) i0Var2.P.b;
                return new in.swiggy.android.dls.addbutton.f(g0Var, g0Var2, gridDishItemViewModel$addButtomDataModel$2$1, "", i0Var3 != null ? i0Var3.f81074a : 0, (ThemeColorMode) i0Var2.W.getF87262a(), 32);
            case 1:
                i0 i0Var4 = this.b;
                g0 g0Var3 = new g0(i0Var4, i4);
                g0 g0Var4 = new g0(i0Var4, i3);
                GridDishItemViewModel$toingActionButton$2$1 gridDishItemViewModel$toingActionButton$2$1 = new GridDishItemViewModel$toingActionButton$2$1(0, i0Var4, i0.class, "launchCart", "launchCart()V", 0);
                in.swiggy.dls.componentkit.menuitem.i0 i0Var5 = (in.swiggy.dls.componentkit.menuitem.i0) i0Var4.P.b;
                int i5 = i0Var5 != null ? i0Var5.f81074a : 0;
                in.swiggy.android.dls.addbutton.s sVar = new in.swiggy.android.dls.addbutton.s(in.swiggy.android.dls.addbutton.t.f43984c);
                dagger.a aVar = i0Var4.w;
                if (aVar != null) {
                    ((in.swiggy.android.differentialapps.b) aVar.get()).getClass();
                    return new in.swiggy.android.dls.addbutton.g(sVar, g0Var3, g0Var4, gridDishItemViewModel$toingActionButton$2$1, "", i5, null, ItemEmphasis.LOW, null, null, ThemeType.DEFAULT, null, null, null, null, null, null, 259904);
                }
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            case 2:
                SharedPreferences sharedPreferences = i0Var.v;
                if (sharedPreferences != null) {
                    return Boolean.valueOf(!com.facebook.appevents.j.O(sharedPreferences.getString("image_decoding_rgb_565_enabled", "true"), true));
                }
                Intrinsics.l("sharedPreferences");
                throw null;
            case 3:
                dagger.a aVar2 = i0Var.x;
                if (aVar2 != null) {
                    return r1.b((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar2.get()));
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 4:
                String str = i0Var.n;
                dagger.a aVar3 = i0Var.x;
                if (aVar3 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar3.get())).a();
                appTypeA.getClass();
                if (str == null || str.length() == 0) {
                    return in.swiggy.android.apputils.c.h(null, appTypeA, null, 29);
                }
                String upperCase = str.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                switch (upperCase.hashCode()) {
                    case -1646729372:
                        if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_BLACK")) {
                            return ThemeColorMode.DigitalMenuBrandBlack;
                        }
                        break;
                    case -1641929112:
                        if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_GREEN")) {
                            return ThemeColorMode.DigitalMenuBrandGreen;
                        }
                        break;
                    case -330214347:
                        if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_BLUE")) {
                            return ThemeColorMode.DigitalMenuBrandBlue;
                        }
                        break;
                    case 868727625:
                        if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_ORANGE")) {
                            return ThemeColorMode.DigitalMenuBrandOrange;
                        }
                        break;
                }
                return in.swiggy.android.apputils.c.h(null, appTypeA, null, 29);
            case 5:
                return new t(i0Var, 1);
            case 6:
                in.swiggy.android.commons.utils.contextservice.c cVarD = i0Var.d();
                in.swiggy.android.mvvm.services.k kVarH = i0Var.h();
                boolean z = i0Var.f43579m;
                return ((in.swiggy.android.commons.utils.contextservice.b) cVarD).z(kVarH.n(z ? in.swiggy.android.commonsui.ui.g.dimen_128dp : in.swiggy.android.commonsui.ui.g.dimen_111dp), i0Var.h().n(z ? in.swiggy.android.commonsui.ui.g.dimen_128dp : in.swiggy.android.commonsui.ui.g.dimen_111dp), i0Var.f43568a.mImagePath, !i0Var.b.q(), true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVarD).r() : null, i0Var.Y, false, false);
            case 7:
                in.swiggy.android.commons.utils.contextservice.c cVarD2 = i0Var.d();
                MenuItem menuItem = i0Var.f43568a;
                return in.swiggy.android.commons.utils.contextservice.c.h(cVarD2, menuItem.mImagePath, (i0Var.b.q() && menuItem.mIsInStock) ? false : true, i0Var.Y);
            case 8:
                Lazy lazy = i0Var.X;
                in.swiggy.dls.componentkit.menuitem.i0 i0Var6 = (in.swiggy.dls.componentkit.menuitem.i0) i0Var.P.b;
                if (i0Var6 == null || i0Var6.f81074a != 0) {
                    ((t) lazy.getF87262a()).c();
                } else {
                    ((t) lazy.getF87262a()).a();
                }
                return Unit.f87273a;
            default:
                ((t) i0Var.X.getF87262a()).b();
                return Unit.f87273a;
        }
    }
}
