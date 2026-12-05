package androidx.activity.compose.internal;

import androidx.activity.compose.n;
import androidx.activity.d0;
import androidx.activity.i0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.navigation.q;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import in.swiggy.android.activities.ForceUpdateActivity;
import in.swiggy.android.activities.PrintActivity;
import in.swiggy.android.activities.SearchActivity;
import in.swiggy.android.commonapp.h;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.dinersone.viewmodel.scenes.i;
import in.swiggy.android.discovery.fragment.HomeDiscoveryFragment;
import in.swiggy.android.docamerapaybill.fragments.PayBillDineoutFragment;
import in.swiggy.android.docamerapaybill.viewmodels.e;
import in.swiggy.android.dorestaurantdetail.ui.DineoutRestaurantDetailFragment;
import in.swiggy.android.feature.print.fragment.PrintPreviewFragment;
import in.swiggy.android.feature.print.viewmodels.z;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.food.pmm.AiSearchPmmAction;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListResultsFragment;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.nux.loginsignup.sharedlogin.SharedLoginOnboardingFragment;
import in.swiggy.android.nux.loginsignup.ui.otp.OtpFragmentV3;
import in.swiggy.android.nux.loginsignup.ui.username.SignUpFragmentV3;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f141a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, int i2) {
        super(true);
        this.f141a = i2;
        this.b = obj;
    }

    @Override // androidx.activity.d0
    public void handleOnBackCancelled() {
        switch (this.f141a) {
            case 0:
                break;
            default:
                super.handleOnBackCancelled();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x009e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.activity.d0
    public final void handleOnBackPressed() {
        i0 onBackPressedDispatcher;
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        FragmentManager supportFragmentManager3;
        int i2 = this.f141a;
        int backStackEntryCount = 0;
        boolean zOnBackPress = false;
        backStackEntryCount = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((n) obj).f152c.invoke();
                return;
            case 1:
                setEnabled(false);
                ((ForceUpdateActivity) obj).onBackPressed();
                return;
            case 2:
                List<Fragment> fragments = ((PrintActivity) obj).getSupportFragmentManager().getFragments();
                fragments.getClass();
                Fragment fragment = (Fragment) CollectionsKt.U(fragments);
                if ((fragment instanceof PrintPreviewFragment) && in.swiggy.android.dodineoutwidgets.di.a.A(fragment)) {
                    ((z) ((PrintPreviewFragment) fragment).u1()).W3();
                    return;
                }
                return;
            case 3:
                SearchActivity searchActivity = (SearchActivity) obj;
                Fragment fragmentFindFragmentById = searchActivity.getSupportFragmentManager().findFragmentById(h.search_frame);
                SearchFragment searchFragment = fragmentFindFragmentById instanceof SearchFragment ? (SearchFragment) fragmentFindFragmentById : null;
                if (searchFragment != null && !searchFragment.F1()) {
                    searchActivity.finish();
                }
                Fragment fragmentFindFragmentByTag = searchActivity.getSupportFragmentManager().findFragmentByTag("SearchFragment");
                if (searchActivity.getSupportFragmentManager().findFragmentByTag("RestaurantListingFragme") != null) {
                    SearchFragment searchFragment2 = fragmentFindFragmentByTag instanceof SearchFragment ? (SearchFragment) fragmentFindFragmentByTag : null;
                    if (searchFragment2 != null) {
                        searchFragment2.F1();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((ComposeHostActivity) obj).f33884j.a();
                return;
            case 5:
                DineoutScenesFragment dineoutScenesFragment = (DineoutScenesFragment) obj;
                i iVar = (i) dineoutScenesFragment.u1();
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) iVar.h4().get();
                in.swiggy.android.commons.utils.gson.c cVar = iVar.e1;
                if (cVar == null) {
                    Intrinsics.l("gson");
                    throw null;
                }
                aVar.d(aVar.s(iVar.f41619d, "go-back", "back-click", 9999, cVar.c(p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID))), iVar.f41627l));
                t tVar = dineoutScenesFragment.p0;
                if (tVar != null) {
                    ((o) tVar).B();
                    return;
                }
                FragmentActivity activity = dineoutScenesFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            case 6:
                setEnabled(false);
                FragmentActivity activity2 = ((HomeDiscoveryFragment) obj).getActivity();
                if (activity2 != null) {
                    activity2.onBackPressed();
                    return;
                }
                return;
            case 7:
                PayBillDineoutFragment payBillDineoutFragment = (PayBillDineoutFragment) obj;
                ((e) payBillDineoutFragment.u1()).n4();
                if (isEnabled()) {
                    setEnabled(false);
                    payBillDineoutFragment.B1(false);
                    FragmentActivity activity3 = payBillDineoutFragment.getActivity();
                    if (activity3 == null || (onBackPressedDispatcher = activity3.getOnBackPressedDispatcher()) == null) {
                        return;
                    }
                    onBackPressedDispatcher.c();
                    return;
                }
                return;
            case 8:
                DineoutRestaurantDetailFragment dineoutRestaurantDetailFragment = (DineoutRestaurantDetailFragment) obj;
                FragmentActivity activity4 = dineoutRestaurantDetailFragment.getActivity();
                if (activity4 != null && (supportFragmentManager2 = activity4.getSupportFragmentManager()) != null) {
                    backStackEntryCount = supportFragmentManager2.getBackStackEntryCount();
                }
                if (backStackEntryCount <= 1) {
                    FragmentActivity activity5 = dineoutRestaurantDetailFragment.getActivity();
                    if (activity5 != null) {
                        activity5.finish();
                        return;
                    }
                    return;
                }
                FragmentActivity activity6 = dineoutRestaurantDetailFragment.getActivity();
                if (activity6 == null || (supportFragmentManager = activity6.getSupportFragmentManager()) == null) {
                    return;
                }
                supportFragmentManager.popBackStack();
                return;
            case 9:
                FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) obj;
                in.swiggy.android.food.pmm.i iVar2 = foodDiscoveryFragment.c2;
                if (iVar2 != null && !iVar2.f51036c) {
                    iVar2.d(AiSearchPmmAction.BACK);
                    return;
                }
                setEnabled(false);
                FragmentActivity activity7 = foodDiscoveryFragment.getActivity();
                if (activity7 != null) {
                    activity7.onBackPressed();
                    return;
                }
                return;
            case 10:
                MiniOverlayWrapperActivity miniOverlayWrapperActivity = (MiniOverlayWrapperActivity) obj;
                List<Fragment> fragments2 = miniOverlayWrapperActivity.getSupportFragmentManager().getFragments();
                fragments2.getClass();
                for (int size = fragments2.size() - 1; -1 < size; size--) {
                    Fragment fragment2 = fragments2.get(size);
                    if ((fragment2 instanceof in.swiggy.android.listingkit.interfaces.h) && ((in.swiggy.android.listingkit.interfaces.h) fragment2).onBackPress()) {
                        return;
                    }
                }
                if (fragments2.isEmpty() || fragments2.size() <= 1) {
                    miniOverlayWrapperActivity.finish();
                    return;
                }
                q1 q1VarBeginTransaction = miniOverlayWrapperActivity.getSupportFragmentManager().beginTransaction();
                q1VarBeginTransaction.i((Fragment) CollectionsKt.c0(fragments2));
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                return;
            case 11:
                IMPdpActivity iMPdpActivity = (IMPdpActivity) obj;
                List<Fragment> fragments3 = iMPdpActivity.getSupportFragmentManager().getFragments();
                fragments3.getClass();
                for (int size2 = fragments3.size() - 1; -1 < size2; size2--) {
                    Fragment fragment3 = fragments3.get(size2);
                    if ((fragment3 instanceof in.swiggy.android.listingkit.interfaces.h) && (zOnBackPress = ((in.swiggy.android.listingkit.interfaces.h) fragment3).onBackPress())) {
                        if (zOnBackPress) {
                            return;
                        }
                        iMPdpActivity.finish();
                        return;
                    }
                }
                if (zOnBackPress) {
                    iMPdpActivity.finish();
                    return;
                }
                return;
            case 12:
                FragmentActivity activity8 = ((ShoppingListResultsFragment) obj).getActivity();
                if (activity8 == null || (supportFragmentManager3 = activity8.getSupportFragmentManager()) == null) {
                    return;
                }
                supportFragmentManager3.popBackStack();
                return;
            case 13:
                in.swiggy.android.imshoppinglist.shoppingListV2.search.service.e eVar = (in.swiggy.android.imshoppinglist.shoppingListV2.search.service.e) obj;
                if (eVar.i().getSupportFragmentManager().getBackStackEntryCount() == 1) {
                    eVar.h();
                    return;
                } else {
                    eVar.i().getSupportFragmentManager().popBackStack();
                    return;
                }
            case 14:
                in.swiggy.android.commonapp.navigator.e eVar2 = SplitPageOverlayFragment.W1;
                ((SplitPageOverlayFragment) obj).B1();
                return;
            case 15:
                ((SharedLoginOnboardingFragment) obj).requireActivity().finish();
                return;
            case 16:
                q qVarS = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.s((OtpFragmentV3) obj);
                if (qVarS == null) {
                    qVarS.d();
                    return;
                } else {
                    NavigationController.navigateUp(qVarS);
                    return;
                }
            case 17:
                FragmentActivity activity9 = ((SignUpFragmentV3) obj).getActivity();
                FragmentActivity fragmentActivity = activity9 != null ? activity9 : null;
                if (fragmentActivity != null) {
                    fragmentActivity.finish();
                    return;
                }
                return;
            default:
                LynxActivity.C0((LynxActivity) obj);
                return;
        }
    }

    @Override // androidx.activity.d0
    public void handleOnBackProgressed(androidx.activity.b bVar) {
        switch (this.f141a) {
            case 0:
                break;
            default:
                super.handleOnBackProgressed(bVar);
                break;
        }
    }

    @Override // androidx.activity.d0
    public void handleOnBackStarted(androidx.activity.b bVar) {
        switch (this.f141a) {
            case 0:
                break;
            default:
                super.handleOnBackStarted(bVar);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(n nVar) {
        super(false);
        this.f141a = 0;
        this.b = nVar;
    }

    private final void a() {
    }

    private final void b(androidx.activity.b bVar) {
    }

    private final void c(androidx.activity.b bVar) {
    }
}
