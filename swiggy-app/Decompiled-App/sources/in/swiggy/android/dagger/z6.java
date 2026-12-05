package in.swiggy.android.dagger;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40712a;
    public final /* synthetic */ AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j9 f40713c;

    public /* synthetic */ z6(AppCompatActivity appCompatActivity, j9 j9Var, int i2) {
        this.f40712a = i2;
        this.b = appCompatActivity;
        this.f40713c = j9Var;
    }

    public final void a(MenuComboItem menuComboItem, AnalyticsData analyticsData) {
        int i2 = this.f40712a;
        j9 j9Var = this.f40713c;
        AppCompatActivity appCompatActivity = this.b;
        menuComboItem.getClass();
        switch (i2) {
            case 0:
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                if (!supportFragmentManager.isDestroyed() && supportFragmentManager.findFragmentByTag("MenuComboPdpFragment") == null) {
                    MenuComboPdpFragment.a2.getClass();
                    in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.e.g(menuComboItem, analyticsData, j9Var), supportFragmentManager, "MenuComboPdpFragment", true);
                    break;
                }
                break;
            default:
                FragmentManager supportFragmentManager2 = appCompatActivity.getSupportFragmentManager();
                supportFragmentManager2.getClass();
                if (!supportFragmentManager2.isDestroyed() && supportFragmentManager2.findFragmentByTag("MenuComboPdpFragment") == null) {
                    MenuComboPdpFragment.a2.getClass();
                    in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.e.g(menuComboItem, analyticsData, j9Var), supportFragmentManager2, "MenuComboPdpFragment", false);
                    break;
                }
                break;
        }
    }
}
