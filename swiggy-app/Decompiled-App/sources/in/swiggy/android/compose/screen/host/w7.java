package in.swiggy.android.compose.screen.host;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.DineoutOfferDetailsBottomSheetFragment;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.foodcart.partialcart.PartialCartWebBridgeFragment;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.ExclusivityCommsBottomSheetFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class w7 extends androidx.fragment.app.a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35835a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w7(Object obj, int i2) {
        this.f35835a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.a1
    public void a(FragmentManager fragmentManager, Fragment fragment) {
        Object failure;
        org.jose4j.jwa.e c0;
        switch (this.f35835a) {
            case 5:
                fragmentManager.getClass();
                fragment.getClass();
                in.swiggy.android.perfkit.jankstats.internal.i iVar = (in.swiggy.android.perfkit.jankstats.internal.i) this.b;
                String simpleName = fragment.getClass().getSimpleName();
                try {
                    kotlin.k kVar = Result.b;
                    if ((fragment instanceof in.swiggy.android.perfkit.utils.a) && (c0 = ((in.swiggy.android.perfkit.utils.a) fragment).getF2()) != null) {
                        c0.f90186c = new in.swiggy.android.dochatbot.databinding.b(iVar, 15);
                    }
                    failure = Unit.f87273a;
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                Throwable thA = Result.a(failure);
                if (thA != null) {
                    iVar.q("lifecycle_callback_failed", PerfkitLogLevel.ERROR, "fragment_created failed safely", simpleName, thA);
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.a1
    public void b(FragmentManager fragmentManager, Fragment fragment) {
        Object failure;
        org.jose4j.jwa.e c0;
        String strG;
        int i2 = this.f35835a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                fragmentManager.getClass();
                fragment.getClass();
                if ((fragment instanceof in.swiggy.android.mndutils.interfaces.q) || (fragment instanceof DineoutOfferDetailsBottomSheetFragment) || (fragment instanceof VoucherDetailCardFragment)) {
                    ((in.swiggy.android.discovery.services.d) obj).f42389c = false;
                }
                break;
            case 3:
                fragmentManager.getClass();
                fragment.getClass();
                if (fragmentManager.getFragments().isEmpty()) {
                    ((MiniOverlayWrapperActivity) obj).finish();
                }
                break;
            case 4:
                fragmentManager.getClass();
                fragment.getClass();
                if (fragment instanceof ExclusivityCommsBottomSheetFragment) {
                    MenuFragmentV4 menuFragmentV4 = (MenuFragmentV4) obj;
                    menuFragmentV4.e2 = true;
                    in.swiggy.android.menupage.fragment.b bVar = menuFragmentV4.b2;
                    if (bVar != null) {
                        bVar.invoke();
                    }
                    break;
                }
                break;
            case 5:
                fragmentManager.getClass();
                fragment.getClass();
                in.swiggy.android.perfkit.jankstats.internal.i iVar = (in.swiggy.android.perfkit.jankstats.internal.i) obj;
                String simpleName = fragment.getClass().getSimpleName();
                try {
                    kotlin.k kVar = Result.b;
                    FragmentActivity activity = fragment.getActivity();
                    String strI = in.swiggy.android.perfkit.jankstats.internal.i.i(fragment);
                    in.swiggy.android.perfkit.utils.b bVar2 = iVar.f61897e;
                    LinkedHashMap linkedHashMap = iVar.f61902j;
                    in.swiggy.android.perfkit.jankstats.internal.b bVar3 = (in.swiggy.android.perfkit.jankstats.internal.b) linkedHashMap.get(strI);
                    in.swiggy.android.perfkit.jankstats.internal.h hVar = bVar3 != null ? bVar3.f61879c : null;
                    WeakReference weakReference = iVar.f61900h;
                    if (Intrinsics.e(weakReference != null ? (Fragment) weakReference.get() : null, fragment)) {
                        iVar.D(fragment);
                    }
                    String strM = hVar != null ? hVar.f61885a : in.swiggy.android.perfkit.jankstats.internal.i.m(fragment);
                    if (bVar2 != null) {
                        bVar2.b(PerfkitLogLevel.DEBUG, "Fragment destroyed: ".concat(strM));
                    }
                    iVar.u(strI);
                    linkedHashMap.remove(strI);
                    in.swiggy.android.accounts.fragmentservices.impl.e eVar = iVar.b;
                    if (eVar != null) {
                        eVar.m(strI);
                    }
                    WeakReference weakReference2 = iVar.f61900h;
                    if (Intrinsics.e(weakReference2 != null ? (Fragment) weakReference2.get() : null, fragment)) {
                        iVar.f61900h = null;
                    }
                    in.swiggy.android.perfkit.recyclerview.f fVar = iVar.f61894a;
                    if (fVar != null) {
                        if (hVar != null) {
                            strG = hVar.f61893j;
                        } else {
                            strG = in.swiggy.android.perfkit.jankstats.internal.i.g(fragment);
                            if (strG == null) {
                                strG = "";
                            }
                        }
                        fVar.j(strM, strG);
                    }
                    if ((fragment instanceof in.swiggy.android.perfkit.utils.a) && (c0 = ((in.swiggy.android.perfkit.utils.a) fragment).getF2()) != null) {
                        c0.f90186c = null;
                    }
                    if (bVar2 != null) {
                        bVar2.b(PerfkitLogLevel.DEBUG, "Cleaned up fragment state for: ".concat(strM));
                    }
                    if (activity != null) {
                        iVar.x(activity);
                    }
                    failure = Unit.f87273a;
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                Throwable thA = Result.a(failure);
                if (thA != null) {
                    iVar.q("lifecycle_callback_failed", PerfkitLogLevel.ERROR, "fragment_destroyed failed safely", simpleName, thA);
                }
                break;
        }
    }

    @Override // androidx.fragment.app.a1
    public void c(FragmentManager fragmentManager, Fragment fragment) {
        switch (this.f35835a) {
            case 5:
                fragmentManager.getClass();
                fragment.getClass();
                FragmentActivity activity = fragment.getActivity();
                if (activity != null) {
                    ((in.swiggy.android.perfkit.jankstats.internal.i) this.b).x(activity);
                }
                break;
        }
    }

    @Override // androidx.fragment.app.a1
    public void d(FragmentManager fragmentManager, Fragment fragment, Context context) {
        switch (this.f35835a) {
            case 2:
                fragmentManager.getClass();
                fragment.getClass();
                context.getClass();
                if (((PartialCartWebBridgeFragment) this.b).N == null) {
                    androidx.fragment.app.q1 q1VarBeginTransaction = fragmentManager.beginTransaction();
                    q1VarBeginTransaction.i(fragment);
                    q1VarBeginTransaction.f();
                }
                break;
        }
    }

    @Override // androidx.fragment.app.a1
    public void e(FragmentManager fragmentManager, Fragment fragment) {
        switch (this.f35835a) {
            case 5:
                fragmentManager.getClass();
                fragment.getClass();
                FragmentActivity activity = fragment.getActivity();
                if (activity != null) {
                    ((in.swiggy.android.perfkit.jankstats.internal.i) this.b).x(activity);
                }
                break;
        }
    }

    @Override // androidx.fragment.app.a1
    public void h(FragmentManager fragmentManager, Fragment fragment, View view) {
        switch (this.f35835a) {
            case 0:
                x7 x7Var = (x7) this.b;
                fragmentManager.getClass();
                fragment.getClass();
                view.getClass();
                if ((fragment instanceof DialogFragment) && ((DialogFragment) fragment).getShowsDialog()) {
                    x7Var.f35869e.getClass();
                    if (!Intrinsics.e(fragment.getTag(), TooltipHighlightFragment.C0) && x7Var.n.add(fragment)) {
                        x7Var.c(true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // androidx.fragment.app.a1
    public void i(FragmentManager fragmentManager, Fragment fragment) {
        switch (this.f35835a) {
            case 0:
                fragmentManager.getClass();
                fragment.getClass();
                x7 x7Var = (x7) this.b;
                Set set = x7Var.n;
                if (set.remove(fragment) && set.isEmpty()) {
                    x7Var.c(false);
                }
                break;
        }
    }
}
