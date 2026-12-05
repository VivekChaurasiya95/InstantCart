package in.swiggy.android.feature.collection;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.viewpager2.widget.ViewPager2;
import com.newrelic.agent.android.instrumentation.Instrumented;
import in.swiggy.android.commonapp.databinding.a2;
import in.swiggy.android.commonapp.databinding.i3;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\bB\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/feature/collection/CollectionViewPagerFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/feature/collection/s0;", "Lin/swiggy/android/commonapp/databinding/a2;", "Lin/swiggy/android/mndutils/interfaces/w;", "Lin/swiggy/android/discovery/tabs/c;", "Lin/swiggy/android/commonsui/ui/arch/f;", "Lin/swiggy/android/apputils/interfaces/b;", "Lin/swiggy/android/discovery/interfaces/a;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class CollectionViewPagerFragment extends BaseFragment implements in.swiggy.android.mndutils.interfaces.w, in.swiggy.android.discovery.tabs.c, in.swiggy.android.commonsui.ui.arch.f, in.swiggy.android.apputils.interfaces.b, in.swiggy.android.discovery.interfaces.a {
    public static final /* synthetic */ int U1 = 0;
    public in.swiggy.android.commons.utils.contextservice.c A0;
    public in.swiggy.android.commonsui.viewpager.b A1;
    public in.swiggy.android.analytics.interfaces.a C0;
    public dagger.a C1;
    public boolean T1;
    public in.swiggy.android.discovery.tabs.a c0;
    public in.swiggy.android.feature.landing.service.g c1;
    public in.swiggy.android.discovery.services.a e1;
    public dagger.a g1;
    public in.swiggy.android.discovery.tabs.b p0;
    public dagger.a p1;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b x1;
    public androidx.camera.view.c y1;

    public CollectionViewPagerFragment() {
        super(in.swiggy.android.commonapp.i.fragment_pager_collection, kotlin.jvm.internal.q.a(s0.class));
    }

    public final i3 A1() {
        ViewStub viewStub;
        androidx.compose.runtime.internal.b bVar = ((a2) t1()).I;
        bVar.getClass();
        if (!bVar.m() && (viewStub = (ViewStub) bVar.f6552a) != null) {
            viewStub.inflate();
        }
        androidx.databinding.z zVar = (androidx.databinding.z) bVar.b;
        i3 i3Var = zVar instanceof i3 ? (i3) zVar : null;
        if (i3Var != null) {
            i3Var.Z(((s0) u1()).S3());
        }
        return i3Var;
    }

    public final ObservableInt B1() {
        in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e eVarI1;
        in.swiggy.android.commonsui.viewpager.b bVar = this.A1;
        Fragment fragmentE = bVar != null ? bVar.E(((a2) t1()).z.getCurrentItem()) : null;
        LynxFragment lynxFragment = fragmentE instanceof LynxFragment ? (LynxFragment) fragmentE : null;
        if (lynxFragment == null || (eVarI1 = lynxFragment.I1()) == null) {
            return null;
        }
        return eVarI1.R3();
    }

    public final in.swiggy.android.analytics.interfaces.a C1() {
        in.swiggy.android.analytics.interfaces.a aVar = this.C0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final void D1() {
        View view;
        if (!((a2) t1()).I.m() || (view = (View) ((a2) t1()).I.f6553c) == null) {
            return;
        }
        view.setVisibility(8);
    }

    public final void E1(String str) {
        in.swiggy.android.discovery.tabs.a aVar = this.c0;
        if (aVar == null) {
            Intrinsics.l("tabsFragmentMapper");
            throw null;
        }
        if (aVar.a(str)) {
            ((s0) u1()).b4();
            ((h1) ((s0) u1()).V3().get()).c().observe(getViewLifecycleOwner(), new u(1, new p0(this, 4)));
        }
    }

    @Override // in.swiggy.android.apputils.interfaces.b
    public final String a1() {
        return ((s0) u1()).j();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "CollectionViewPagerFragment";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.f
    public final boolean m() {
        if (((s0) u1()).X3().i()) {
            return true;
        }
        in.swiggy.android.commonsui.viewpager.b bVar = this.A1;
        if (!((bVar != null ? bVar.E(((a2) t1()).z.getCurrentItem()) : null) instanceof LynxFragment)) {
            return false;
        }
        in.swiggy.android.commonsui.viewpager.b bVar2 = this.A1;
        Fragment fragmentE = bVar2 != null ? bVar2.E(((a2) t1()).z.getCurrentItem()) : null;
        fragmentE.getClass();
        return ((LynxFragment) fragmentE).J1();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) v1()).a();
        appTypeA.getClass();
        if (com.bumptech.glide.d.c0(appTypeA)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = appTypeA == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ViewStub viewStub;
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.feature.landing.service.g gVar = this.c1;
        if (gVar == null) {
            Intrinsics.l("landingCollectionFragmentService");
            throw null;
        }
        in.swiggy.android.discovery.services.a aVar = this.e1;
        if (aVar == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(this, gVar, aVar).P(((s0) u1()).Y3());
        in.swiggy.android.discovery.tabs.b bVar = this.p0;
        if (bVar == null) {
            Intrinsics.l("tabsFragmentSwapperFactory");
            throw null;
        }
        ViewPager2 viewPager2 = ((a2) t1()).z;
        viewPager2.getClass();
        in.swiggy.android.discovery.tabs.a aVar2 = this.c0;
        if (aVar2 == null) {
            Intrinsics.l("tabsFragmentMapper");
            throw null;
        }
        com.google.common.base.k kVarT3 = ((s0) u1()).T3();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.A0;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        androidx.camera.view.c cVarA = bVar.a(viewPager2, aVar2, kVarT3, cVar, new p0(this, 0));
        cVarA.g(((s0) u1()).W3());
        this.y1 = cVarA;
        ((s0) u1()).Z3().observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new p0(this, 1)));
        Window window = requireActivity().getWindow();
        com.facebook.appevents.c.b0(window, false);
        window.setNavigationBarColor(-1);
        window.setStatusBarColor(0);
        in.swiggy.android.widget.grid.rxcards.view.di.b.g0(requireActivity(), true);
        this.A1 = new in.swiggy.android.commonsui.viewpager.b(this);
        ((a2) t1()).z.setAdapter(this.A1);
        ((a2) t1()).z.setPageTransformer(new in.swiggy.android.docamerapaybill.fragments.a(5));
        String strC = ((s0) u1()).T3().c();
        if (strC == null) {
            strC = ((s0) u1()).S3().S3();
        }
        androidx.camera.view.c cVar2 = this.y1;
        if (cVar2 == null) {
            Intrinsics.l("swapper");
            throw null;
        }
        Bundle arguments = getArguments();
        in.swiggy.android.discovery.tabs.a aVar3 = this.c0;
        if (aVar3 == null) {
            Intrinsics.l("tabsFragmentMapper");
            throw null;
        }
        cVar2.h(strC, arguments, aVar3.a(strC));
        E1(strC);
        if (((s0) u1()).S3().V3()) {
            if (!((a2) t1()).G.m() && (viewStub = (ViewStub) ((a2) t1()).G.f6552a) != null) {
                viewStub.inflate();
            }
            View view2 = (View) ((a2) t1()).G.f6553c;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            ((a2) t1()).F.f10142e.setVisibility(8);
        }
        kotlinx.coroutines.flow.q0 q0Var = ((s0) u1()).X3().x1;
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        Lifecycle lifecycle = getLifecycle();
        lifecycle.getClass();
        new in.swiggy.dls.componentkit.basecrouton.ui.j(q0Var, lifecycleScope, lifecycle, new p0(this, 2));
        kotlinx.coroutines.flow.q0 q0Var2 = ((s0) u1()).X3().A1;
        LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(this);
        Lifecycle lifecycle2 = getLifecycle();
        lifecycle2.getClass();
        new in.swiggy.dls.componentkit.basecrouton.ui.j(q0Var2, lifecycleScope2, lifecycle2, new p0(this, 3));
    }
}
