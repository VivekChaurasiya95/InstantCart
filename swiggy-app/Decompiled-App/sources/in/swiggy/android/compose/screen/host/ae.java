package in.swiggy.android.compose.screen.host;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.ProgressiveProfilingMenuBottomSheetFragment;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.feature.home.model.progressivebanner.Banner;
import in.swiggy.android.tejas.feature.relevance.model.MenuToggleIdentifier;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final class ae implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34651a;
    public final /* synthetic */ fe b;

    public /* synthetic */ ae(fe feVar, int i2) {
        this.f34651a = i2;
        this.b = feVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f34651a;
        fe feVar = this.b;
        switch (i2) {
            case 0:
                rb rbVar = (rb) obj;
                if (rbVar == null) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                in.swiggy.android.dagger.u7 u7Var = feVar.f34934h;
                in.swiggy.android.widget.compose.kit.k kVar = rbVar.f35519a;
                u7Var.f40392a.Q(u7Var.b, kVar.f69913a, kVar.b, kVar.f69914c, kVar.f69915d, kVar.f69916e, true);
                return Unit.f87273a;
            case 1:
                ff ffVar = (ff) obj;
                if (ffVar == null) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                in.swiggy.android.dagger.y7 y7Var = feVar.f34935i;
                df dfVar = ffVar.f34940a;
                MenuToggleIdentifier menuToggleIdentifier = ffVar.b;
                AppCompatActivity appCompatActivity = y7Var.f40649a;
                in.swiggy.android.dagger.j9 j9Var = y7Var.b;
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                if (!appCompatActivity.isFinishing() && !supportFragmentManager.isDestroyed() && supportFragmentManager.findFragmentByTag("ProgressiveProfilingMenuBottomSheetFragment") == null) {
                    in.swiggy.android.commonapp.navigator.a aVar = ProgressiveProfilingMenuBottomSheetFragment.d2;
                    Banner banner = dfVar.f34832a;
                    String str = dfVar.b;
                    String strName = menuToggleIdentifier.name();
                    aVar.getClass();
                    ProgressiveProfilingMenuBottomSheetFragment progressiveProfilingMenuBottomSheetFragmentK = in.swiggy.android.commonapp.navigator.a.k(banner, str, strName);
                    progressiveProfilingMenuBottomSheetFragmentK.y1 = j9Var;
                    in.swiggy.android.dodineoutwidgets.di.a.M(progressiveProfilingMenuBottomSheetFragmentK, supportFragmentManager, "ProgressiveProfilingMenuBottomSheetFragment", false);
                }
                return Unit.f87273a;
            default:
                qe qeVar = (qe) obj;
                if (qeVar == null) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                in.swiggy.android.dagger.g8 g8Var = feVar.f34932f;
                MenuItemV2Entity menuItemV2Entity = qeVar.f35486a;
                AppCompatActivity appCompatActivity2 = g8Var.f39675a;
                in.swiggy.android.cartkit.interfaces.a aVar2 = g8Var.b;
                in.swiggy.android.listingkit.interfaces.k kVar2 = g8Var.f39676c;
                in.swiggy.android.dagger.j9 j9Var2 = g8Var.f39677d;
                in.swiggy.android.dish.impl.c cVar = g8Var.f39678e;
                FragmentManager supportFragmentManager2 = appCompatActivity2.getSupportFragmentManager();
                supportFragmentManager2.getClass();
                if (!supportFragmentManager2.isDestroyed() && supportFragmentManager2.findFragmentByTag("MenuItemDetailsBottomSheetV4Fragment") == null) {
                    int i3 = MenuItemDetailsBottomSheetV4Fragment.j2;
                    MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4FragmentM = in.swiggy.android.commonapp.navigator.a.m(menuItemV2Entity.getData().getMenuItem(), menuItemV2Entity.getData().getRestaurant(), menuItemV2Entity.getAnalyticsData(), aVar2, false, null, null, null, null, null, null, null, false, null, kVar2, 131056);
                    menuItemDetailsBottomSheetV4FragmentM.i2 = cVar;
                    menuItemDetailsBottomSheetV4FragmentM.y1 = j9Var2;
                    in.swiggy.android.dodineoutwidgets.di.a.M(menuItemDetailsBottomSheetV4FragmentM, supportFragmentManager2, "MenuItemDetailsBottomSheetV4Fragment", false);
                }
                return Unit.f87273a;
        }
    }
}
