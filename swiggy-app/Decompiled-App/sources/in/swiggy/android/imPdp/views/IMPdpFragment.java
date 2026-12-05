package in.swiggy.android.imPdp.views;

import android.animation.TimeInterpolator;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.transition.Fade;
import android.transition.TransitionSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.camera2.internal.f2;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.databinding.ObservableArrayList;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.p0;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import com.google.android.material.card.MaterialCardView;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.compose.instamart.giftcard.customization.GiftCardCustomizationLaunchParams;
import in.swiggy.android.compose.instamart.giftcard.customization.data.s;
import in.swiggy.android.dls.utils.AsyncViewStub;
import in.swiggy.android.imCart.crouton.p002enum.Transition;
import in.swiggy.android.imCart.customisation.ui.GiftingIMVariantSelectionFragment;
import in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment;
import in.swiggy.android.imCart.v;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.imPdp.PdpState;
import in.swiggy.android.imPdp.data.SharedViewData;
import in.swiggy.android.imPdp.giftcard.GiftCardCustomizationHybridFragment;
import in.swiggy.android.imPdp.m;
import in.swiggy.android.imPdp.n;
import in.swiggy.android.imPdp.viewmodels.h;
import in.swiggy.android.imPdp.viewmodels.u;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.imPdp.views.IMPdpFragment;
import in.swiggy.android.instamart.pdp.c;
import in.swiggy.android.instamart.pdp.d;
import in.swiggy.android.instamart.pdp.e;
import in.swiggy.android.instamart.pdp.f;
import in.swiggy.android.instamart.pdp.g;
import in.swiggy.android.instamart.pdp.i;
import in.swiggy.android.instamart.pdp.j;
import in.swiggy.android.instamart.pdp.k;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayBundle;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mndutils.navigation.d2;
import in.swiggy.android.mndutils.navigation.g2;
import in.swiggy.android.mndutils.navigation.i3;
import in.swiggy.android.mndutils.navigation.k3;
import in.swiggy.android.mndutils.navigation.u4;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0001\bB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lin/swiggy/android/imPdp/views/IMPdpFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/imPdp/viewmodels/h;", "Lin/swiggy/android/imPdp/databinding/d;", "Lin/swiggy/android/listingkit/interfaces/h;", "", "<init>", "()V", "in/swiggy/android/commonapp/navigator/a", "instamart-pdp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class IMPdpFragment extends BaseFragment implements in.swiggy.android.listingkit.interfaces.h {
    public static final in.swiggy.android.commonapp.navigator.a g2;
    public in.swiggy.android.commons.utils.contextservice.c A0;
    public dagger.a A1;
    public in.swiggy.android.widget.instamart.item.kit.pdp.a C0;
    public dagger.a C1;
    public final ViewModelLazy T1;
    public final Lazy U1;
    public in.swiggy.android.commonapp_kit.databinding.b V1;
    public in.swiggy.android.widget.instamart.item.kit.pdp.b W1;
    public int[] X1;
    public boolean Y1;
    public boolean Z1;
    public boolean a2;
    public boolean b2;
    public final /* synthetic */ com.google.android.gms.dynamic.d c0;
    public dagger.a c1;
    public String c2;
    public final Lazy d2;
    public dagger.a e1;
    public final Lazy e2;
    public boolean f2;
    public in.swiggy.android.mvvm.services.k g1;
    public boolean p0;
    public dagger.a p1;
    public in.swiggy.android.commonapp_kit.feature.header.location.a x1;
    public dagger.a y1;

    static {
        q.f87457a.getClass();
        g2 = new in.swiggy.android.commonapp.navigator.a(23);
    }

    public IMPdpFragment() {
        super(n.im_pdp_fragment, q.a(in.swiggy.android.imPdp.viewmodels.h.class));
        this.c0 = new com.google.android.gms.dynamic.d((byte) 0, 26);
        this.p0 = true;
        this.T1 = new ViewModelLazy(q.a(in.swiggy.android.imPdp.viewmodels.a.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.imPdp.views.IMPdpFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.imPdp.views.IMPdpFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.imPdp.views.IMPdpFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        });
        this.U1 = LazyKt.lazy(new h(this, 1));
        this.d2 = LazyKt.lazy(new in.swiggy.android.imOverlay.multivariant.viewmodel.j(17));
        this.e2 = LazyKt.lazy(new h(this, 2));
    }

    public static final void A1(IMPdpFragment iMPdpFragment, boolean z) {
        IMPdpActivity iMPdpActivity;
        if (z) {
            iMPdpFragment.p0 = false;
            FragmentActivity activity = iMPdpFragment.getActivity();
            iMPdpActivity = activity instanceof IMPdpActivity ? (IMPdpActivity) activity : null;
            if (iMPdpActivity != null) {
                iMPdpActivity.Y0(PdpState.FULL_SCREEN);
                return;
            }
            return;
        }
        boolean z2 = ((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).S.b;
        if (z2 && !iMPdpFragment.p0) {
            FragmentActivity activity2 = iMPdpFragment.getActivity();
            iMPdpActivity = activity2 instanceof IMPdpActivity ? (IMPdpActivity) activity2 : null;
            if (iMPdpActivity != null) {
                iMPdpActivity.Y0(PdpState.POPUP);
            }
        }
        if (z2) {
            iMPdpFragment.p0 = true;
        }
    }

    public final int B1() {
        int iD = (((in.swiggy.android.commons.utils.contextservice.b) E1()).b.d() - ((in.swiggy.android.imPdp.databinding.d) t1()).F.getPaddingStart()) - ((in.swiggy.android.imPdp.databinding.d) t1()).F.getPaddingEnd();
        if (iD < 1) {
            return 1;
        }
        return iD;
    }

    public final void C1(float f2, float f3, Function0 function0) {
        ((in.swiggy.android.imPdp.databinding.d) t1()).E.animate().scaleX(f2).scaleY(f3).setDuration(40L).withEndAction(new g(0, this, function0)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D1() {
        IMPdpFragment iMPdpFragment;
        FragmentManager supportFragmentManager;
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        ref$LongRef.f87428a = 200L;
        ViewModelLazy viewModelLazy = this.T1;
        ((in.swiggy.android.imPdp.viewmodels.a) viewModelLazy.getF87262a()).f52828d = "";
        if (this.b2) {
            iMPdpFragment = this;
            iMPdpFragment.C1(1.01f, 1.01f, new IMPdpFragment$endFragment$1(0, iMPdpFragment, IMPdpFragment.class, "doOutAnimation", "doOutAnimation()V", 0));
        } else {
            iMPdpFragment = this;
            ref$LongRef.f87428a = 0L;
        }
        FragmentActivity activity = iMPdpFragment.getActivity();
        List<Fragment> fragments = (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.getFragments();
        if ((fragments != null ? fragments.size() : 0) <= 1) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope((in.swiggy.android.imPdp.viewmodels.a) viewModelLazy.getF87262a()), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new IMPdpFragment$endFragment$$inlined$launch$1(null, ref$LongRef, iMPdpFragment), 2);
        } else {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope((in.swiggy.android.imPdp.viewmodels.a) viewModelLazy.getF87262a()), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new IMPdpFragment$endFragment$$inlined$launch$2(null, ref$LongRef, iMPdpFragment), 2);
        }
    }

    public final in.swiggy.android.commons.utils.contextservice.c E1() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.A0;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final int[] F1() {
        int[] iArr = this.X1;
        if (iArr != null) {
            return iArr;
        }
        Intrinsics.l("viewConfig");
        throw null;
    }

    public final void H1(String str) {
        int i2;
        if (!((in.swiggy.android.imPdp.databinding.d) t1()).E.f52983j && !((in.swiggy.android.imPdp.viewmodels.h) u1()).S.b) {
            I1(str);
            return;
        }
        this.c2 = str;
        IMPdpChildLayout iMPdpChildLayout = ((in.swiggy.android.imPdp.databinding.d) t1()).E;
        h hVar = new h(this, 0);
        if (!iMPdpChildLayout.s || (i2 = iMPdpChildLayout.f52978e) >= 100) {
            hVar.invoke();
        } else {
            iMPdpChildLayout.t(i2, 100, hVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00ee  */
    public final void I1(String str) {
        v vVarC;
        Fragment fragmentPrevious;
        View viewC;
        View viewFindViewById;
        RecyclerView recyclerView;
        Object objW = CollectionsKt.W(((in.swiggy.android.imPdp.viewmodels.h) u1()).f52871i.b, ((in.swiggy.android.imPdp.viewmodels.h) u1()).f52867e);
        View view = null;
        u uVar = objW instanceof u ? (u) objW : null;
        if (uVar == null || (vVarC = in.swiggy.android.swiggylynx.utils.f.C(str)) == null) {
            return;
        }
        String str2 = vVarC.f52490a;
        String str3 = uVar.P3;
        ArrayList arrayList = uVar.Y1;
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity == null) {
            return;
        }
        GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParams = new GiftCardCustomizationLaunchParams(str2, true, s.a(str3), arrayList);
        int i2 = ((in.swiggy.android.imPdp.viewmodels.h) u1()).f52871i.b;
        if (appCompatActivity.isDestroyed() || appCompatActivity.isFinishing()) {
            return;
        }
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (supportFragmentManager.isStateSaved()) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GiftCardCustomizationHybridFragment");
        if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
            List<Fragment> fragments = supportFragmentManager.getFragments();
            fragments.getClass();
            ListIterator<Fragment> listIterator = fragments.listIterator(fragments.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    fragmentPrevious = null;
                    break;
                }
                fragmentPrevious = listIterator.previous();
                Fragment fragment = fragmentPrevious;
                if (!Intrinsics.e(fragment.getTag(), "GiftCardCustomizationHybridFragment") && fragment.getView() != null) {
                    break;
                }
            }
            Fragment fragment2 = fragmentPrevious;
            View view2 = fragment2 != null ? fragment2.getView() : null;
            if (view2 == null || (recyclerView = (RecyclerView) view2.findViewById(in.swiggy.android.imPdp.m.items)) == null) {
                viewC = null;
            } else {
                w1 w1VarL = recyclerView.L(i2);
                if (w1VarL == null || (viewC = w1VarL.f11577a) == null) {
                    d1 layoutManager = recyclerView.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    viewC = linearLayoutManager != null ? linearLayoutManager.C(i2) : null;
                }
                if (viewC == null || !in.swiggy.android.listingkit.e.I(viewC)) {
                    viewC = null;
                }
            }
            View viewFindViewById2 = viewC != null ? viewC.findViewById(in.swiggy.android.imPdp.m.top_view) : null;
            GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment = new GiftCardCustomizationHybridFragment();
            Bundle bundle = new Bundle();
            bundle.putString("arg_spin_id", giftCardCustomizationLaunchParams.f33176a);
            bundle.putBoolean("arg_launched_from_pdp", giftCardCustomizationLaunchParams.b);
            bundle.putParcelable("arg_customize_item_widget", giftCardCustomizationLaunchParams.f33177c);
            ArrayList arrayList2 = giftCardCustomizationLaunchParams.f33178d;
            if (arrayList2 != null) {
                bundle.putSerializable("arg_parent_data", arrayList2);
            }
            giftCardCustomizationHybridFragment.setArguments(bundle);
            if (viewC != null && (viewFindViewById = viewC.findViewById(in.swiggy.android.imPdp.m.image_container)) != null && in.swiggy.android.listingkit.e.I(viewFindViewById)) {
                view = viewFindViewById;
            }
            in.swiggy.android.listingkit.e.r(view2);
            q1 q1VarBeginTransaction = supportFragmentManager.beginTransaction();
            q1VarBeginTransaction.p = true;
            if (view != null) {
                WeakHashMap weakHashMap = x0.f10008a;
                o0.n(view, "gift_card_image_transition");
                q1VarBeginTransaction.c(view, "gift_card_image_transition");
            }
            if (viewFindViewById2 != null && in.swiggy.android.listingkit.e.I(viewFindViewById2)) {
                WeakHashMap weakHashMap2 = x0.f10008a;
                o0.n(viewFindViewById2, "gift_card_toolbar_transition");
                q1VarBeginTransaction.c(viewFindViewById2, "gift_card_toolbar_transition");
            }
            if (fragment2 != null) {
                TransitionSet transitionSet = new TransitionSet();
                transitionSet.setDuration(350L);
                transitionSet.setInterpolator((TimeInterpolator) new androidx.interpolator.view.animation.b());
                transitionSet.addTransition(new Fade(2));
                fragment2.setExitTransition(transitionSet);
            }
            if (fragment2 != null) {
                TransitionSet transitionSet2 = new TransitionSet();
                transitionSet2.setDuration(350L);
                transitionSet2.setInterpolator((TimeInterpolator) new androidx.interpolator.view.animation.b());
                transitionSet2.addTransition(new Fade(1));
                fragment2.setReenterTransition(transitionSet2);
            }
            q1VarBeginTransaction.g(in.swiggy.android.imPdp.m.im_pdp_container, giftCardCustomizationHybridFragment, "GiftCardCustomizationHybridFragment", 1);
            if (fragment2 != null) {
                q1VarBeginTransaction.h(fragment2);
            }
            q1VarBeginTransaction.d("GiftCardCustomizationHybridFragment");
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
    }

    public final void J1(int i2, int i3, final LinearLayoutManager linearLayoutManager, final p0 p0Var) {
        final IMPdpFragment iMPdpFragment;
        final int i4;
        Exception exc;
        if (i2 == i3) {
            return;
        }
        v0 adapter = ((in.swiggy.android.imPdp.databinding.d) t1()).B.getAdapter();
        int iE = 0;
        if (i3 >= (adapter != null ? adapter.e() : 0)) {
            return;
        }
        try {
            v0 adapter2 = ((in.swiggy.android.imPdp.databinding.d) t1()).B.getAdapter();
            if (adapter2 != null) {
                try {
                    iE = adapter2.e();
                } catch (Exception e2) {
                    exc = e2;
                    iMPdpFragment = this;
                    i4 = i3;
                    LifecycleOwner viewLifecycleOwner = iMPdpFragment.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new IMPdpFragment$handleFooterScrollException$1(iMPdpFragment, i4, exc, null), 3);
                }
            }
            if (iE <= i3) {
                return;
            }
            try {
                try {
                    final RecyclerView recyclerView = ((in.swiggy.android.imPdp.databinding.d) t1()).B;
                    recyclerView.getClass();
                    recyclerView.u0(i3);
                    iMPdpFragment = this;
                    i4 = i3;
                    try {
                        recyclerView.post(new Runnable() { // from class: in.swiggy.android.imPdp.views.j
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i5;
                                IMPdpFragment iMPdpFragment2 = this.f53032a;
                                RecyclerView recyclerView2 = recyclerView;
                                int i6 = i4;
                                p0 p0Var2 = p0Var;
                                LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                                in.swiggy.android.commonapp.navigator.a aVar = IMPdpFragment.g2;
                                try {
                                    if (iMPdpFragment2.getView() != null && ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment2.t1()).B.s) {
                                        w1 w1VarL = recyclerView2.L(i6);
                                        View view = w1VarL != null ? w1VarL.f11577a : null;
                                        if (view == null || (i5 = p0Var2.c(linearLayoutManager2, view)[0]) == 0) {
                                            return;
                                        }
                                        recyclerView2.x0(i5, 0, null);
                                    }
                                } catch (Exception e3) {
                                    LifecycleOwner viewLifecycleOwner2 = iMPdpFragment2.getViewLifecycleOwner();
                                    viewLifecycleOwner2.getClass();
                                    kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new IMPdpFragment$handleFooterScrollException$1(iMPdpFragment2, i6, e3, null), 3);
                                }
                            }
                        });
                    } catch (Exception e3) {
                        e = e3;
                        exc = e;
                        LifecycleOwner viewLifecycleOwner2 = iMPdpFragment.getViewLifecycleOwner();
                        viewLifecycleOwner2.getClass();
                        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new IMPdpFragment$handleFooterScrollException$1(iMPdpFragment, i4, exc, null), 3);
                    }
                } catch (Exception e4) {
                    e = e4;
                    iMPdpFragment = this;
                    i4 = i3;
                }
            } catch (Exception e5) {
                e = e5;
                iMPdpFragment = this;
                i4 = i3;
            }
        } catch (Exception e6) {
            iMPdpFragment = this;
            i4 = i3;
            exc = e6;
        }
    }

    public final void L1() {
        RecyclerView recyclerView = ((in.swiggy.android.imPdp.databinding.d) t1()).x;
        recyclerView.getClass();
        recyclerView.setVisibility(8);
        ((in.swiggy.android.imPdp.databinding.d) t1()).E.setAlpha(1.0f);
        ((in.swiggy.android.imPdp.databinding.d) t1()).B.setAlpha(1.0f);
        ((in.swiggy.android.imPdp.databinding.d) t1()).C.setAlpha(1.0f);
        ((in.swiggy.android.imPdp.databinding.d) t1()).B.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ((in.swiggy.android.imPdp.databinding.d) t1()).C.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ((in.swiggy.android.imPdp.databinding.d) t1()).w.setAlpha(1.0f);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "browse_pdp";
    }

    @Override // in.swiggy.android.listingkit.interfaces.h
    public final boolean onBackPress() {
        D1();
        return true;
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        in.swiggy.android.commonapp_kit.databinding.b bVar = this.V1;
        if (bVar != null) {
            bVar.J(null);
        }
        this.V1 = null;
        if (!this.f2) {
            try {
                ((in.swiggy.android.imPdp.databinding.d) t1()).F.p();
                ((in.swiggy.android.imPdp.databinding.d) t1()).F.setAdapter(null);
                ((in.swiggy.android.imPdp.databinding.d) t1()).B.p();
                ((in.swiggy.android.imPdp.databinding.d) t1()).B.setOnFlingListener(null);
                ((in.swiggy.android.imPdp.databinding.d) t1()).B.setAdapter(null);
                ((in.swiggy.android.imPdp.databinding.d) t1()).x.p();
                ((in.swiggy.android.imPdp.databinding.d) t1()).x.setAdapter(null);
                this.W1 = null;
                this.f2 = true;
            } catch (Exception e2) {
                w.l("IMPdpFragment", e2);
            }
        }
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            in.swiggy.android.perfkit.jankstats.b bVar = in.swiggy.android.perfkit.jankstats.b.f61864a;
            in.swiggy.android.perfkit.jankstats.b.b(activity, null);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        Lazy lazy = this.d2;
        in.swiggy.android.widget.instamart.item.kit.pdp.b bVar = this.W1;
        if (bVar != null) {
            in.swiggy.android.widget.instamart.item.kit.pdp.a aVar = this.C0;
            if (aVar == null) {
                Intrinsics.l("imPdpCallbacksObservable");
                throw null;
            }
            if (!Intrinsics.e(bVar, aVar.f74444a)) {
                aVar.f74444a = bVar;
            }
        }
        super.onResume();
        Context applicationContext = requireContext().getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            String str = in.swiggy.android.analytics.mixpanel.b.f30074a;
            IFeatureFlags iFeatureFlagsX3 = ((in.swiggy.android.imPdp.viewmodels.h) u1()).X3();
            dagger.a aVar2 = ((in.swiggy.android.imPdp.viewmodels.h) u1()).N;
            if (aVar2 == null) {
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            }
            in.swiggy.android.repositories.interfaces.a aVar3 = (in.swiggy.android.repositories.interfaces.a) aVar2.get();
            dagger.a aVar4 = this.A1;
            if (aVar4 == null) {
                Intrinsics.l("buildConfigDataProvider");
                throw null;
            }
            ((in.swiggy.android.commoninterfaces.d) aVar4.get()).getClass();
            in.swiggy.android.analytics.mixpanel.b.g("instamart_pdp", application, iFeatureFlagsX3, aVar3);
        }
        dagger.a aVar5 = this.C1;
        if (aVar5 == null) {
            Intrinsics.l("screenshotRecorder");
            throw null;
        }
        dagger.a aVar6 = ((in.swiggy.android.imPdp.viewmodels.h) u1()).N;
        if (aVar6 == null) {
            Intrinsics.l(LogSubCategory.Action.USER);
            throw null;
        }
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar6.get())).T();
        in.swiggy.android.imPdp.viewmodels.h hVar = (in.swiggy.android.imPdp.viewmodels.h) u1();
        boolean zJ = com.bumptech.glide.e.J(hVar.X3().getValue("screenshot_capture_kill_switch"), hVar.X3().getValue("screenshot_capture_config"));
        boolean zBooleanValue = ((Boolean) lazy.getF87262a()).booleanValue();
        if (zT && zJ && !zBooleanValue) {
            Object obj = aVar5.get();
            obj.getClass();
            ((in.swiggy.android.screenshotcapture.internal.recording.d) obj).e(getActivity(), "store-item-view-instamart");
        }
        in.swiggy.android.perfkit.jankstats.b bVar2 = in.swiggy.android.perfkit.jankstats.b.f61864a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        Boolean bool = (Boolean) lazy.getF87262a();
        bool.booleanValue();
        in.swiggy.android.perfkit.jankstats.b.f(fragmentActivityRequireActivity, new in.swiggy.android.perfkit.jankstats.d(4, "browse_pdp", kotlin.collections.p0.g(new Pair("is_low_end_device", bool), new Pair("pdp_open_mode", (String) this.U1.getF87262a()))));
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0108  */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        in.swiggy.android.widget.instamart.item.kit.pdp.b bVar;
        int[] iArrC;
        String string;
        View view2;
        view.getClass();
        Bundle arguments = getArguments();
        IMProductWithAnalytics iMProductWithAnalytics = arguments != null ? (IMProductWithAnalytics) arguments.getParcelable("KEY_ITEM") : null;
        Bundle arguments2 = getArguments();
        final int i2 = 0;
        final int i3 = 1;
        this.b2 = (iMProductWithAnalytics == null || Intrinsics.e(arguments2 != null ? Boolean.valueOf(arguments2.getBoolean("KEY_OPEN_FULL_SCREEN", false)) : null, Boolean.TRUE)) ? false : true;
        ((in.swiggy.android.imPdp.viewmodels.h) u1()).T = !this.b2;
        super.onViewCreated(view, bundle);
        dagger.a aVar = this.C1;
        if (aVar == null) {
            Intrinsics.l("screenshotRecorder");
            throw null;
        }
        dagger.a aVar2 = ((in.swiggy.android.imPdp.viewmodels.h) u1()).N;
        if (aVar2 == null) {
            Intrinsics.l(LogSubCategory.Action.USER);
            throw null;
        }
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar2.get())).T();
        in.swiggy.android.imPdp.viewmodels.h hVar = (in.swiggy.android.imPdp.viewmodels.h) u1();
        boolean zJ = com.bumptech.glide.e.J(hVar.X3().getValue("screenshot_capture_kill_switch"), hVar.X3().getValue("screenshot_capture_config"));
        boolean zBooleanValue = ((Boolean) this.d2.getF87262a()).booleanValue();
        if (zT && zJ && !zBooleanValue) {
            Object obj = aVar.get();
            obj.getClass();
            ((in.swiggy.android.screenshotcapture.internal.recording.d) obj).c();
        }
        Bundle arguments3 = getArguments();
        SharedViewData sharedViewData = arguments3 != null ? (SharedViewData) arguments3.getParcelable("shared_view") : null;
        if (sharedViewData == null) {
            sharedViewData = null;
        }
        if (sharedViewData == null) {
            sharedViewData = new SharedViewData(0, 0, 0, 0);
        }
        if (this.b2) {
            in.swiggy.android.widget.instamart.item.kit.pdp.a aVar3 = this.C0;
            if (aVar3 == null) {
                Intrinsics.l("imPdpCallbacksObservable");
                throw null;
            }
            bVar = (in.swiggy.android.widget.instamart.item.kit.pdp.b) aVar3.f74444a;
        } else {
            bVar = null;
        }
        this.W1 = bVar;
        int height = sharedViewData.getHeight();
        int[] iArr = {sharedViewData.getPositionX(), sharedViewData.getPositionY(), sharedViewData.getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.CSS.WIDTH java.lang.String(), height};
        if (iArr[2] <= 0 || height <= 0) {
            iArr = null;
        }
        if (iArr == null) {
            in.swiggy.android.widget.instamart.item.kit.pdp.b bVar2 = this.W1;
            if (bVar2 != null) {
                iArrC = bVar2.c();
                if (iArrC.length < 4 || iArrC[2] <= 0 || iArrC[3] <= 0) {
                    iArrC = null;
                }
            } else {
                iArrC = null;
            }
            if (iArrC == null) {
                iArrC = new int[]{0, 0, 0, 0};
            }
        } else {
            iArrC = iArr;
        }
        this.X1 = iArrC;
        boolean z = iArr != null;
        in.swiggy.android.widget.instamart.item.kit.pdp.b bVar3 = this.W1;
        if (bVar3 != null) {
            string = Arrays.toString(bVar3.c());
            string.getClass();
        } else {
            string = null;
        }
        String string2 = Arrays.toString(F1());
        string2.getClass();
        LogInstrumentation.d("IMPdpFragment", "transition shared=" + sharedViewData + " supplied=" + z + " renderer=" + string + " chosen=" + string2);
        int iIntValue = ((Number) ((in.swiggy.android.imPdp.viewmodels.h) u1()).c1.getF87262a()).intValue();
        if (iIntValue > 0) {
            ((in.swiggy.android.imPdp.databinding.d) t1()).F.setPaddingRelative(iIntValue, ((in.swiggy.android.imPdp.databinding.d) t1()).F.getPaddingTop(), iIntValue, ((in.swiggy.android.imPdp.databinding.d) t1()).F.getPaddingBottom());
            ((in.swiggy.android.imPdp.databinding.d) t1()).E.setPeekHorizontalPadding(iIntValue);
        }
        if (((in.swiggy.android.imPdp.viewmodels.h) u1()).i4()) {
            ((in.swiggy.android.imPdp.databinding.d) t1()).F.setItemViewCacheSize(1);
            d1 layoutManager = ((in.swiggy.android.imPdp.databinding.d) t1()).F.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null && linearLayoutManager.f11426i) {
                linearLayoutManager.f11426i = false;
                linearLayoutManager.f11427j = 0;
                RecyclerView recyclerView = linearLayoutManager.b;
                if (recyclerView != null) {
                    recyclerView.f11348c.n();
                }
            }
        }
        in.swiggy.android.widget.instamart.item.kit.pdp.b bVar4 = this.W1;
        if (bVar4 != null) {
            in.swiggy.android.imPdp.viewmodels.h hVar2 = (in.swiggy.android.imPdp.viewmodels.h) u1();
            List listK = a0.k(bVar4.f());
            hVar2.getClass();
            listK.getClass();
            ObservableArrayList observableArrayList = hVar2.f52870h;
            observableArrayList.clear();
            Iterator it = listK.iterator();
            while (it.hasNext()) {
                observableArrayList.add((in.swiggy.android.mvvm.base.a) it.next());
            }
        }
        ((in.swiggy.android.imPdp.databinding.d) t1()).E.setMotionListener(new in.swiggy.android.dls.titleBar.delegate.f(this, 6));
        if (!this.b2) {
            ((in.swiggy.android.imPdp.databinding.d) t1()).w.setAlpha(1.0f);
            IMPdpChildLayout iMPdpChildLayout = ((in.swiggy.android.imPdp.databinding.d) t1()).E;
            iMPdpChildLayout.getClass();
            iMPdpChildLayout.setVisibility(0);
            MaterialCardView materialCardView = ((in.swiggy.android.imPdp.databinding.d) t1()).C;
            materialCardView.getClass();
            materialCardView.setVisibility(8);
            RecyclerView recyclerView2 = ((in.swiggy.android.imPdp.databinding.d) t1()).B;
            recyclerView2.getClass();
            recyclerView2.setVisibility(8);
            ((in.swiggy.android.imPdp.databinding.d) t1()).E.setAlpha(1.0f);
            RecyclerView recyclerView3 = ((in.swiggy.android.imPdp.databinding.d) t1()).x;
            recyclerView3.getClass();
            recyclerView3.setVisibility(8);
            IMPdpChildLayout iMPdpChildLayout2 = ((in.swiggy.android.imPdp.databinding.d) t1()).E;
            iMPdpChildLayout2.f52983j = false;
            iMPdpChildLayout2.s = false;
            iMPdpChildLayout2.f52978e = 100;
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(u1()), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new IMPdpFragment$openWithOutTransition$$inlined$launch$1(this, null), 2);
        } else if (F1().length < 4 || F1()[2] <= 0 || F1()[3] <= 0) {
            L1();
        } else {
            ((in.swiggy.android.imPdp.databinding.d) t1()).x.setTranslationX(F1()[0]);
            RecyclerView recyclerView4 = ((in.swiggy.android.imPdp.databinding.d) t1()).x;
            float f2 = F1()[1];
            Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) E1()).u().z();
            numZ.getClass();
            recyclerView4.setTranslationY(f2 - numZ.floatValue());
            ((in.swiggy.android.imPdp.databinding.d) t1()).E.setTranslationX(F1()[0]);
            IMPdpChildLayout iMPdpChildLayout3 = ((in.swiggy.android.imPdp.databinding.d) t1()).E;
            float f3 = F1()[1];
            Integer numZ2 = ((in.swiggy.android.commons.utils.contextservice.b) E1()).u().z();
            numZ2.getClass();
            iMPdpChildLayout3.setTranslationY(f3 - numZ2.floatValue());
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new IMPdpFragment$setTransitionPosition$1(this, null), 3);
        }
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(requireContext(), 0, false);
        ((in.swiggy.android.imPdp.databinding.d) t1()).B.setLayoutManager(linearLayoutManager2);
        in.swiggy.android.widget.instamart.item.kit.pdp.b bVar5 = this.W1;
        int iE = bVar5 != null ? bVar5.e() : ((in.swiggy.android.imPdp.viewmodels.h) u1()).f52872j;
        p0 p0Var = new p0();
        p0Var.b(((in.swiggy.android.imPdp.databinding.d) t1()).B);
        in.swiggy.android.mvvm.services.k kVar = this.g1;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_64dp);
        int iD = ((in.swiggy.android.commons.utils.contextservice.b) E1()).b.d();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        DisplayMetrics displayMetrics = contextRequireContext.getResources().getDisplayMetrics();
        in.swiggy.android.mxn.instamart.pdp.b bVar6 = new in.swiggy.android.mxn.instamart.pdp.b(iD, iN, displayMetrics.density <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? false : in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) / displayMetrics.density)));
        ((in.swiggy.android.imPdp.databinding.d) t1()).B.h(bVar6);
        if (((Number) ((in.swiggy.android.imPdp.viewmodels.h) u1()).e1.getF87262a()).intValue() == 0) {
            new p0().b(((in.swiggy.android.imPdp.databinding.d) t1()).F);
        }
        ((in.swiggy.android.imPdp.databinding.d) t1()).F.u0(iE);
        ((in.swiggy.android.imPdp.databinding.d) t1()).B.u0(iE);
        ((in.swiggy.android.imPdp.databinding.d) t1()).B.setOnFlingListener(new k(linearLayoutManager2, this));
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.f87427a = -1;
        ((in.swiggy.android.imPdp.databinding.d) t1()).B.l(new l(this, p0Var, linearLayoutManager2, ref$IntRef, bVar6));
        ((in.swiggy.android.imPdp.databinding.d) t1()).F.l(new m(this, linearLayoutManager2, p0Var));
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new IMPdpFragment$setupFooterSync$1(this, iE, p0Var, linearLayoutManager2, null), 3);
        ((in.swiggy.android.imPdp.viewmodels.h) u1()).p.observe(getViewLifecycleOwner(), new in.swiggy.android.imOverlay.ui.c(i3, new i(this, linearLayoutManager2, p0Var)));
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        String strF = ((in.swiggy.android.imPdp.viewmodels.h) u1()).f4().f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "";
        }
        dagger.a aVar4 = this.y1;
        if (aVar4 == null) {
            Intrinsics.l("instamartOverlayScreenNav");
            throw null;
        }
        viewLifecycleOwner3.getClass();
        aVar4.getClass();
        final f2 f2Var = new f2();
        f2Var.f1067a = this;
        f2Var.b = viewLifecycleOwner3;
        f2Var.f1068c = strF;
        f2Var.f1069d = aVar4;
        f2Var.f1070e = ((in.swiggy.android.imPdp.clicknavigation.b) ((in.swiggy.android.imPdp.viewmodels.h) u1()).Z3().get()).b;
        dagger.a aVar5 = ((in.swiggy.android.imPdp.viewmodels.h) u1()).B;
        if (aVar5 == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        f2Var.f1071f = ((p) aVar5.get()).f();
        ((MutableLiveData) f2Var.f1070e).observe(viewLifecycleOwner3, new in.swiggy.android.commons.utils.m(new Function1() { // from class: in.swiggy.android.imPdp.clicknavigation.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                FragmentActivity activity;
                FrameLayout frameLayout;
                FrameLayout frameLayout2;
                FrameLayout frameLayout3;
                int i4 = i2;
                f2 f2Var2 = f2Var;
                switch (i4) {
                    case 0:
                        IMPdpFragment iMPdpFragment = (IMPdpFragment) f2Var2.f1067a;
                        j jVar = (j) obj2;
                        jVar.getClass();
                        if (jVar instanceof d) {
                            iMPdpFragment.D1();
                        } else if (jVar instanceof in.swiggy.android.instamart.pdp.b) {
                            if (((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.f52983j) {
                                in.swiggy.android.instamart.pdp.b bVar7 = (in.swiggy.android.instamart.pdp.b) jVar;
                                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.w(bVar7.f54030a, bVar7.b);
                            }
                            h hVar3 = (h) iMPdpFragment.u1();
                            in.swiggy.android.instamart.pdp.b bVar8 = (in.swiggy.android.instamart.pdp.b) jVar;
                            int i5 = bVar8.f54030a;
                            int i6 = bVar8.b;
                            boolean z2 = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.f52983j;
                            hVar3.getClass();
                            if (!z2) {
                                hVar3.Y3().n.f(Transition.UP.ordinal());
                                hVar3.Y3().n.b();
                            } else if (i5 != i6 && i6 > 0) {
                                hVar3.F0();
                                hVar3.Y3().n.f(Transition.UP.ordinal());
                                hVar3.Y3().n.b();
                                h.n4(hVar3, 1);
                            }
                        } else if (jVar instanceof e) {
                            in.swiggy.android.commonapp_kit.databinding.b bVar9 = iMPdpFragment.V1;
                            if (bVar9 != null && (frameLayout3 = bVar9.z) != null) {
                                coil3.svg.internal.a.C(frameLayout3, Transition.UP.ordinal(), true);
                            }
                        } else if (jVar instanceof g) {
                            in.swiggy.android.commonapp_kit.databinding.b bVar10 = iMPdpFragment.V1;
                            if (bVar10 != null && (frameLayout2 = bVar10.z) != null) {
                                coil3.svg.internal.a.C(frameLayout2, Transition.DOWN.ordinal(), true);
                            }
                        } else if (jVar instanceof f) {
                            in.swiggy.android.commonapp_kit.databinding.b bVar11 = iMPdpFragment.V1;
                            if (bVar11 != null && (frameLayout = bVar11.z) != null) {
                                coil3.svg.internal.a.C(frameLayout, Transition.DOWN.ordinal(), true);
                            }
                        } else if (jVar instanceof in.swiggy.android.instamart.pdp.h) {
                            in.swiggy.android.tejas.commons.feature.e eVar = ((in.swiggy.android.instamart.pdp.h) jVar).f54036a;
                            eVar.getClass();
                            in.swiggy.android.tejas.commons.feature.a cta = eVar.getCta();
                            if (cta != null) {
                                dagger.a aVar6 = iMPdpFragment.p1;
                                if (aVar6 == null) {
                                    Intrinsics.l("multiVariantImageHalfCardNavigator");
                                    throw null;
                                }
                                in.swiggy.android.imOverlay.multivariant.a aVar7 = (in.swiggy.android.imOverlay.multivariant.a) aVar6.get();
                                FragmentManager parentFragmentManager = iMPdpFragment.getParentFragmentManager();
                                parentFragmentManager.getClass();
                                String uri = cta.getUri();
                                String text = cta.getText();
                                aVar7.getClass();
                                in.swiggy.android.imOverlay.multivariant.a.a(parentFragmentManager, uri, text);
                            }
                        } else if (jVar instanceof c) {
                            in.swiggy.android.commonapp_kit.feature.header.location.a aVar8 = iMPdpFragment.x1;
                            if (aVar8 == null) {
                                Intrinsics.l("locationHeaderService");
                                throw null;
                            }
                            in.swiggy.android.commonapp_kit.feature.header.location.a.a(aVar8, false, BusinessLine.Instamart, 4);
                        } else if (jVar instanceof i) {
                            k kVar2 = ((i) jVar).f54037a;
                            FragmentActivity activity2 = iMPdpFragment.getActivity();
                            if ((activity2 == null || !activity2.isDestroyed()) && (((activity = iMPdpFragment.getActivity()) == null || !activity.isFinishing()) && in.swiggy.android.dodineoutwidgets.di.a.z(iMPdpFragment))) {
                                FragmentManager childFragmentManager = iMPdpFragment.getChildFragmentManager();
                                SplitPageOverlayFragment.W1.getClass();
                                String str = SplitPageOverlayFragment.Y1;
                                if (childFragmentManager.findFragmentByTag(str) == null) {
                                    SplitPageOverlayFragment splitPageOverlayFragmentI = in.swiggy.android.commonapp.navigator.e.i(new SplitPageOverlayBundle(kVar2.f54038a, null, null, null, kVar2.f54039c, kVar2.f54040d, kVar2.f54041e, kVar2.b, "IMPdpFragment", null, 512));
                                    FragmentManager childFragmentManager2 = iMPdpFragment.getChildFragmentManager();
                                    childFragmentManager2.getClass();
                                    if (in.swiggy.android.dodineoutwidgets.di.a.h(childFragmentManager2)) {
                                        try {
                                            q1 q1VarBeginTransaction = childFragmentManager2.beginTransaction();
                                            q1VarBeginTransaction.getClass();
                                            q1VarBeginTransaction.g(m.im_pdp_split_card_container, splitPageOverlayFragmentI, str, 1);
                                            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                                            break;
                                        } catch (IllegalStateException unused) {
                                        }
                                    }
                                }
                            }
                        }
                        return Unit.f87273a;
                    default:
                        IMPdpFragment iMPdpFragment2 = (IMPdpFragment) f2Var2.f1067a;
                        u4 u4Var = (u4) obj2;
                        u4Var.getClass();
                        if (u4Var instanceof k3) {
                            k3 k3Var = (k3) u4Var;
                            IMProductWithAnalytics iMProductWithAnalytics2 = k3Var.f57314a;
                            ArrayList arrayList = k3Var.b;
                            HashMap map = k3Var.f57315c;
                            List list = k3Var.f57316d;
                            boolean z3 = k3Var.f57317e;
                            FragmentActivity activity3 = iMPdpFragment2.getActivity();
                            if (activity3 != null && !activity3.isDestroyed() && !activity3.isFinishing() && iMPdpFragment2.getView() != null && iMPdpFragment2.isAdded()) {
                                int i7 = IMPdpActivity.C;
                                FragmentActivity fragmentActivityRequireActivity = iMPdpFragment2.requireActivity();
                                fragmentActivityRequireActivity.getClass();
                                in.swiggy.android.commonapp.navigator.e.w(fragmentActivityRequireActivity, iMProductWithAnalytics2, iMProductWithAnalytics2.getItem().getProductId(), arrayList, map, list, z3, null, 0);
                            }
                        } else if (u4Var instanceof g2) {
                            g2 g2Var = (g2) u4Var;
                            IMProductWithAnalytics iMProductWithAnalytics3 = g2Var.f57282a;
                            ArrayList arrayList2 = g2Var.f57283c;
                            HashMap map2 = g2Var.f57284d;
                            if (iMPdpFragment2.requireActivity().getSupportFragmentManager().findFragmentByTag("InstamartVariantSelectionFragment") == null) {
                                int i8 = InstamartVariantSelectionFragment.c2;
                                in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.accounts.utils.b.p(iMProductWithAnalytics3, Boolean.FALSE, "store-item-view-instamart", (String) f2Var2.f1068c, arrayList2, map2), iMPdpFragment2.requireActivity().getSupportFragmentManager(), "InstamartVariantSelectionFragment", false);
                            }
                        } else if (u4Var instanceof in.swiggy.android.mndutils.navigation.f2) {
                            in.swiggy.android.mndutils.navigation.f2 f2Var3 = (in.swiggy.android.mndutils.navigation.f2) u4Var;
                            IMProductWithAnalytics iMProductWithAnalytics4 = f2Var3.f57267a;
                            String str2 = f2Var3.b;
                            ArrayList arrayList3 = f2Var3.f57269d;
                            HashMap map3 = f2Var3.f57270e;
                            Bundle bundle2 = new Bundle();
                            in.swiggy.android.instamart_widgets.di.a.F(bundle2, "KEY_ITEM", iMProductWithAnalytics4);
                            in.swiggy.android.instamart_widgets.di.a.F(bundle2, "product_id", iMProductWithAnalytics4.getItem().getProductId());
                            String parentProductId = iMProductWithAnalytics4.getItem().getParentProductId();
                            if (parentProductId == null) {
                                parentProductId = "";
                            }
                            in.swiggy.android.instamart_widgets.di.a.F(bundle2, "parentProductId", parentProductId);
                            if (str2 == null) {
                                str2 = "";
                            }
                            in.swiggy.android.instamart_widgets.di.a.F(bundle2, "spinId", str2);
                            in.swiggy.android.instamart_widgets.di.a.F(bundle2, "screen_name", "store-item-view-instamart");
                            in.swiggy.android.instamart_widgets.di.a.F(bundle2, "pageId", "variants");
                            if (arrayList3 != null) {
                                in.swiggy.android.instamart_widgets.di.a.F(bundle2, "parentData", arrayList3);
                            }
                            in.swiggy.android.instamart_widgets.di.a.F(bundle2, "parentWidgetData", map3);
                            FragmentActivity activity4 = iMPdpFragment2.getActivity();
                            if (activity4 != null) {
                                ((in.swiggy.android.imOverlay.dagger.screenNavigation.a) ((dagger.a) f2Var2.f1069d).get()).getClass();
                                int i9 = MiniOverlayWrapperActivity.y;
                                in.swiggy.android.feature.home.bookinghud.f.J(activity4, bundle2);
                            }
                        } else if (u4Var instanceof i3) {
                            i3 i3Var = (i3) u4Var;
                            HashMap map4 = i3Var.f57300a;
                            ArrayList arrayList4 = i3Var.b;
                            FragmentActivity fragmentActivityRequireActivity2 = iMPdpFragment2.requireActivity();
                            fragmentActivityRequireActivity2.getClass();
                            in.swiggy.android.menupage.fragment.g.y(map4, arrayList4, fragmentActivityRequireActivity2);
                        } else if (u4Var instanceof d2) {
                            IMProductWithAnalytics iMProductWithAnalytics5 = ((d2) u4Var).f57249a;
                            FragmentActivity fragmentActivityRequireActivity3 = iMPdpFragment2.requireActivity();
                            if (fragmentActivityRequireActivity3.getSupportFragmentManager().findFragmentByTag("GiftingIMVariantSelectionFragment") == null) {
                                int i10 = GiftingIMVariantSelectionFragment.b2;
                                Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics5.getItem().getVariations());
                                GiftingIMVariantSelectionFragment giftingIMVariantSelectionFragmentB = in.swiggy.android.widget.list.expandable.cta.di.a.B(iMProductWithAnalytics5, "store-item-view-gifting", variation != null ? variation.getStoreId() : null);
                                FragmentManager supportFragmentManager = fragmentActivityRequireActivity3.getSupportFragmentManager();
                                supportFragmentManager.getClass();
                                in.swiggy.android.dodineoutwidgets.di.a.O(giftingIMVariantSelectionFragmentB, supportFragmentManager, "GiftingIMVariantSelectionFragment");
                            }
                        }
                        return Unit.f87273a;
                }
            }
        }));
        ((LiveData) f2Var.f1071f).observe(viewLifecycleOwner3, new in.swiggy.android.commons.utils.m(new Function1() { // from class: in.swiggy.android.imPdp.clicknavigation.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                FragmentActivity activity;
                FrameLayout frameLayout;
                FrameLayout frameLayout2;
                FrameLayout frameLayout3;
                int i4 = i3;
                f2 f2Var2 = f2Var;
                switch (i4) {
                    case 0:
                        IMPdpFragment iMPdpFragment = (IMPdpFragment) f2Var2.f1067a;
                        j jVar = (j) obj2;
                        jVar.getClass();
                        if (jVar instanceof d) {
                            iMPdpFragment.D1();
                        } else if (jVar instanceof in.swiggy.android.instamart.pdp.b) {
                            if (((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.f52983j) {
                                in.swiggy.android.instamart.pdp.b bVar7 = (in.swiggy.android.instamart.pdp.b) jVar;
                                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.w(bVar7.f54030a, bVar7.b);
                            }
                            h hVar3 = (h) iMPdpFragment.u1();
                            in.swiggy.android.instamart.pdp.b bVar8 = (in.swiggy.android.instamart.pdp.b) jVar;
                            int i5 = bVar8.f54030a;
                            int i6 = bVar8.b;
                            boolean z2 = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.f52983j;
                            hVar3.getClass();
                            if (!z2) {
                                hVar3.Y3().n.f(Transition.UP.ordinal());
                                hVar3.Y3().n.b();
                            } else if (i5 != i6 && i6 > 0) {
                                hVar3.F0();
                                hVar3.Y3().n.f(Transition.UP.ordinal());
                                hVar3.Y3().n.b();
                                h.n4(hVar3, 1);
                            }
                        } else if (jVar instanceof e) {
                            in.swiggy.android.commonapp_kit.databinding.b bVar9 = iMPdpFragment.V1;
                            if (bVar9 != null && (frameLayout3 = bVar9.z) != null) {
                                coil3.svg.internal.a.C(frameLayout3, Transition.UP.ordinal(), true);
                            }
                        } else if (jVar instanceof g) {
                            in.swiggy.android.commonapp_kit.databinding.b bVar10 = iMPdpFragment.V1;
                            if (bVar10 != null && (frameLayout2 = bVar10.z) != null) {
                                coil3.svg.internal.a.C(frameLayout2, Transition.DOWN.ordinal(), true);
                            }
                        } else if (jVar instanceof f) {
                            in.swiggy.android.commonapp_kit.databinding.b bVar11 = iMPdpFragment.V1;
                            if (bVar11 != null && (frameLayout = bVar11.z) != null) {
                                coil3.svg.internal.a.C(frameLayout, Transition.DOWN.ordinal(), true);
                            }
                        } else if (jVar instanceof in.swiggy.android.instamart.pdp.h) {
                            in.swiggy.android.tejas.commons.feature.e eVar = ((in.swiggy.android.instamart.pdp.h) jVar).f54036a;
                            eVar.getClass();
                            in.swiggy.android.tejas.commons.feature.a cta = eVar.getCta();
                            if (cta != null) {
                                dagger.a aVar6 = iMPdpFragment.p1;
                                if (aVar6 == null) {
                                    Intrinsics.l("multiVariantImageHalfCardNavigator");
                                    throw null;
                                }
                                in.swiggy.android.imOverlay.multivariant.a aVar7 = (in.swiggy.android.imOverlay.multivariant.a) aVar6.get();
                                FragmentManager parentFragmentManager = iMPdpFragment.getParentFragmentManager();
                                parentFragmentManager.getClass();
                                String uri = cta.getUri();
                                String text = cta.getText();
                                aVar7.getClass();
                                in.swiggy.android.imOverlay.multivariant.a.a(parentFragmentManager, uri, text);
                            }
                        } else if (jVar instanceof c) {
                            in.swiggy.android.commonapp_kit.feature.header.location.a aVar8 = iMPdpFragment.x1;
                            if (aVar8 == null) {
                                Intrinsics.l("locationHeaderService");
                                throw null;
                            }
                            in.swiggy.android.commonapp_kit.feature.header.location.a.a(aVar8, false, BusinessLine.Instamart, 4);
                        } else if (jVar instanceof i) {
                            k kVar2 = ((i) jVar).f54037a;
                            FragmentActivity activity2 = iMPdpFragment.getActivity();
                            if ((activity2 == null || !activity2.isDestroyed()) && (((activity = iMPdpFragment.getActivity()) == null || !activity.isFinishing()) && in.swiggy.android.dodineoutwidgets.di.a.z(iMPdpFragment))) {
                                FragmentManager childFragmentManager = iMPdpFragment.getChildFragmentManager();
                                SplitPageOverlayFragment.W1.getClass();
                                String str = SplitPageOverlayFragment.Y1;
                                if (childFragmentManager.findFragmentByTag(str) == null) {
                                    SplitPageOverlayFragment splitPageOverlayFragmentI = in.swiggy.android.commonapp.navigator.e.i(new SplitPageOverlayBundle(kVar2.f54038a, null, null, null, kVar2.f54039c, kVar2.f54040d, kVar2.f54041e, kVar2.b, "IMPdpFragment", null, 512));
                                    FragmentManager childFragmentManager2 = iMPdpFragment.getChildFragmentManager();
                                    childFragmentManager2.getClass();
                                    if (in.swiggy.android.dodineoutwidgets.di.a.h(childFragmentManager2)) {
                                        try {
                                            q1 q1VarBeginTransaction = childFragmentManager2.beginTransaction();
                                            q1VarBeginTransaction.getClass();
                                            q1VarBeginTransaction.g(m.im_pdp_split_card_container, splitPageOverlayFragmentI, str, 1);
                                            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                                            break;
                                        } catch (IllegalStateException unused) {
                                        }
                                    }
                                }
                            }
                        }
                        return Unit.f87273a;
                    default:
                        IMPdpFragment iMPdpFragment2 = (IMPdpFragment) f2Var2.f1067a;
                        u4 u4Var = (u4) obj2;
                        u4Var.getClass();
                        if (u4Var instanceof k3) {
                            k3 k3Var = (k3) u4Var;
                            IMProductWithAnalytics iMProductWithAnalytics2 = k3Var.f57314a;
                            ArrayList arrayList = k3Var.b;
                            HashMap map = k3Var.f57315c;
                            List list = k3Var.f57316d;
                            boolean z3 = k3Var.f57317e;
                            FragmentActivity activity3 = iMPdpFragment2.getActivity();
                            if (activity3 != null && !activity3.isDestroyed() && !activity3.isFinishing() && iMPdpFragment2.getView() != null && iMPdpFragment2.isAdded()) {
                                int i7 = IMPdpActivity.C;
                                FragmentActivity fragmentActivityRequireActivity = iMPdpFragment2.requireActivity();
                                fragmentActivityRequireActivity.getClass();
                                in.swiggy.android.commonapp.navigator.e.w(fragmentActivityRequireActivity, iMProductWithAnalytics2, iMProductWithAnalytics2.getItem().getProductId(), arrayList, map, list, z3, null, 0);
                            }
                        } else if (u4Var instanceof g2) {
                            g2 g2Var = (g2) u4Var;
                            IMProductWithAnalytics iMProductWithAnalytics3 = g2Var.f57282a;
                            ArrayList arrayList2 = g2Var.f57283c;
                            HashMap map2 = g2Var.f57284d;
                            if (iMPdpFragment2.requireActivity().getSupportFragmentManager().findFragmentByTag("InstamartVariantSelectionFragment") == null) {
                                int i8 = InstamartVariantSelectionFragment.c2;
                                in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.accounts.utils.b.p(iMProductWithAnalytics3, Boolean.FALSE, "store-item-view-instamart", (String) f2Var2.f1068c, arrayList2, map2), iMPdpFragment2.requireActivity().getSupportFragmentManager(), "InstamartVariantSelectionFragment", false);
                            }
                        } else if (u4Var instanceof in.swiggy.android.mndutils.navigation.f2) {
                            in.swiggy.android.mndutils.navigation.f2 f2Var3 = (in.swiggy.android.mndutils.navigation.f2) u4Var;
                            IMProductWithAnalytics iMProductWithAnalytics4 = f2Var3.f57267a;
                            String str2 = f2Var3.b;
                            ArrayList arrayList3 = f2Var3.f57269d;
                            HashMap map3 = f2Var3.f57270e;
                            Bundle bundle2 = new Bundle();
                            in.swiggy.android.instamart_widgets.di.a.F(bundle2, "KEY_ITEM", iMProductWithAnalytics4);
                            in.swiggy.android.instamart_widgets.di.a.F(bundle2, "product_id", iMProductWithAnalytics4.getItem().getProductId());
                            String parentProductId = iMProductWithAnalytics4.getItem().getParentProductId();
                            if (parentProductId == null) {
                                parentProductId = "";
                            }
                            in.swiggy.android.instamart_widgets.di.a.F(bundle2, "parentProductId", parentProductId);
                            if (str2 == null) {
                                str2 = "";
                            }
                            in.swiggy.android.instamart_widgets.di.a.F(bundle2, "spinId", str2);
                            in.swiggy.android.instamart_widgets.di.a.F(bundle2, "screen_name", "store-item-view-instamart");
                            in.swiggy.android.instamart_widgets.di.a.F(bundle2, "pageId", "variants");
                            if (arrayList3 != null) {
                                in.swiggy.android.instamart_widgets.di.a.F(bundle2, "parentData", arrayList3);
                            }
                            in.swiggy.android.instamart_widgets.di.a.F(bundle2, "parentWidgetData", map3);
                            FragmentActivity activity4 = iMPdpFragment2.getActivity();
                            if (activity4 != null) {
                                ((in.swiggy.android.imOverlay.dagger.screenNavigation.a) ((dagger.a) f2Var2.f1069d).get()).getClass();
                                int i9 = MiniOverlayWrapperActivity.y;
                                in.swiggy.android.feature.home.bookinghud.f.J(activity4, bundle2);
                            }
                        } else if (u4Var instanceof i3) {
                            i3 i3Var = (i3) u4Var;
                            HashMap map4 = i3Var.f57300a;
                            ArrayList arrayList4 = i3Var.b;
                            FragmentActivity fragmentActivityRequireActivity2 = iMPdpFragment2.requireActivity();
                            fragmentActivityRequireActivity2.getClass();
                            in.swiggy.android.menupage.fragment.g.y(map4, arrayList4, fragmentActivityRequireActivity2);
                        } else if (u4Var instanceof d2) {
                            IMProductWithAnalytics iMProductWithAnalytics5 = ((d2) u4Var).f57249a;
                            FragmentActivity fragmentActivityRequireActivity3 = iMPdpFragment2.requireActivity();
                            if (fragmentActivityRequireActivity3.getSupportFragmentManager().findFragmentByTag("GiftingIMVariantSelectionFragment") == null) {
                                int i10 = GiftingIMVariantSelectionFragment.b2;
                                Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics5.getItem().getVariations());
                                GiftingIMVariantSelectionFragment giftingIMVariantSelectionFragmentB = in.swiggy.android.widget.list.expandable.cta.di.a.B(iMProductWithAnalytics5, "store-item-view-gifting", variation != null ? variation.getStoreId() : null);
                                FragmentManager supportFragmentManager = fragmentActivityRequireActivity3.getSupportFragmentManager();
                                supportFragmentManager.getClass();
                                in.swiggy.android.dodineoutwidgets.di.a.O(giftingIMVariantSelectionFragmentB, supportFragmentManager, "GiftingIMVariantSelectionFragment");
                            }
                        }
                        return Unit.f87273a;
                }
            }
        }));
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new IMPdpFragment$listenCartFailures$1(this, null), 3);
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new IMPdpFragment$listenCouponLessOffers$1(this, null), 3);
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new IMPdpFragment$listenToFlashSaleRedemption$1(this, null), 3);
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new IMPdpFragment$listenToFlashSaleRedemption$2(this, null), 3);
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new IMPdpFragment$listenToFlashSaleRedemption$3(this, null), 3);
        AsyncViewStub asyncViewStub = ((in.swiggy.android.imPdp.databinding.d) t1()).D;
        if (asyncViewStub == null) {
            asyncViewStub = null;
        }
        if (asyncViewStub != null) {
            asyncViewStub.a(new com.phonepe.intent.sdk.api.c(9, this, asyncViewStub.getLayoutParams()));
        }
        FragmentActivity activity = getActivity();
        IMPdpActivity iMPdpActivity = activity instanceof IMPdpActivity ? (IMPdpActivity) activity : null;
        if (iMPdpActivity != null) {
            iMPdpActivity.Y0(this.p0 ? PdpState.POPUP : PdpState.FULL_SCREEN);
        }
        in.swiggy.android.commonapp_kit.databinding.b bVar7 = this.V1;
        if (bVar7 != null && (view2 = bVar7.f10142e) != null) {
            in.swiggy.android.feature.logout.a.c(view2);
        }
        FrameLayout frameLayout = ((in.swiggy.android.imPdp.databinding.d) t1()).G;
        frameLayout.getClass();
        in.swiggy.android.feature.logout.a.c(frameLayout);
        ((in.swiggy.android.imPdp.viewmodels.h) u1()).r.observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 12)));
    }
}
