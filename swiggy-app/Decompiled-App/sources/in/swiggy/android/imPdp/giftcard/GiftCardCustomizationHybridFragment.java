package in.swiggy.android.imPdp.giftcard;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.view.Display;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.core.view.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.appsflyer.internal.k;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j;
import in.swiggy.android.imPdp.m;
import in.swiggy.android.imPdp.n;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/imPdp/giftcard/GiftCardCustomizationHybridFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/compose/instamart/giftcard/customization/viewmodel/j;", "Lin/swiggy/android/imPdp/databinding/a;", "Lin/swiggy/android/listingkit/interfaces/h;", "<init>", "()V", "androidx/camera/core/impl/utils/executor/i", "instamart-pdp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GiftCardCustomizationHybridFragment extends BaseFragment implements in.swiggy.android.listingkit.interfaces.h {
    public static final /* synthetic */ int c1 = 0;
    public View A0;
    public final b C0;
    public boolean c0;
    public boolean p0;

    /* JADX WARN: Type inference failed for: r0v1, types: [in.swiggy.android.imPdp.giftcard.b] */
    public GiftCardCustomizationHybridFragment() {
        super(n.fragment_gift_card_customization_hybrid, q.a(j.class));
        this.C0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: in.swiggy.android.imPdp.giftcard.b
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int i2 = GiftCardCustomizationHybridFragment.c1;
                GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment = this.f52755a;
                if (giftCardCustomizationHybridFragment.isAdded()) {
                    FrameLayout frameLayout = ((in.swiggy.android.imPdp.databinding.a) giftCardCustomizationHybridFragment.t1()).y;
                    frameLayout.getClass();
                    Rect rect = new Rect();
                    frameLayout.getWindowVisibleDisplayFrame(rect);
                    Point point = new Point();
                    Display display = frameLayout.getDisplay();
                    if (display != null) {
                        display.getRealSize(point);
                        int i3 = point.y;
                        int i4 = rect.bottom;
                        if (i3 - i4 > i3 * 0.15f) {
                            ComposeView composeView = ((in.swiggy.android.imPdp.databinding.a) giftCardCustomizationHybridFragment.t1()).w;
                            composeView.getClass();
                            View viewFindFocus = composeView.findFocus();
                            if (viewFindFocus == null) {
                                return;
                            }
                            Rect rect2 = new Rect();
                            viewFindFocus.getFocusedRect(rect2);
                            if (rect2.isEmpty()) {
                                return;
                            }
                            int[] iArr = new int[2];
                            composeView.getLocationOnScreen(iArr);
                            int i5 = ((iArr[1] + rect2.bottom) - i4) + ((int) (giftCardCustomizationHybridFragment.getResources().getDisplayMetrics().density * 18.0f));
                            if (i5 > 0) {
                                ((in.swiggy.android.imPdp.databinding.a) giftCardCustomizationHybridFragment.t1()).B.u(0, i5, false);
                            }
                        }
                    }
                }
            }
        };
    }

    public static final void A1(GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment) {
        View view = giftCardCustomizationHybridFragment.getView();
        if (view == null || giftCardCustomizationHybridFragment.c0) {
            return;
        }
        giftCardCustomizationHybridFragment.c0 = true;
        z.a(view, new in.swiggy.android.commonsui.utils.itemanimators.c(view, giftCardCustomizationHybridFragment, false, 3));
    }

    public static TransitionSet B1() {
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.setDuration(350L);
        transitionSet.setInterpolator((TimeInterpolator) new androidx.interpolator.view.animation.b());
        com.google.android.material.transition.platform.g gVar = new com.google.android.material.transition.platform.g();
        gVar.f22599a = false;
        gVar.f22600c = -1;
        gVar.f22601d = -1;
        gVar.f22606i = -1.0f;
        gVar.f22607j = -1.0f;
        gVar.b = m.im_pdp_container;
        gVar.f22602e = 0;
        gVar.f22603f = 2;
        gVar.f22604g = 1;
        gVar.f22605h = false;
        gVar.addTarget("gift_card_image_transition");
        transitionSet.addTransition(gVar);
        transitionSet.addTransition(new Fade().addTarget("gift_card_toolbar_transition"));
        return transitionSet;
    }

    public final void C1() {
        Fragment fragmentPrevious;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        if (!isAdded() || this.p0) {
            return;
        }
        FragmentManager parentFragmentManager = getParentFragmentManager();
        parentFragmentManager.getClass();
        if (parentFragmentManager.isStateSaved()) {
            return;
        }
        this.p0 = true;
        if (parentFragmentManager.getBackStackEntryCount() <= 1) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        final float f2 = getResources().getDisplayMetrics().density * 22.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.setInterpolator(new androidx.interpolator.view.animation.b());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.imPdp.giftcard.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2 = GiftCardCustomizationHybridFragment.c1;
                float fFloatValue = ((Float) k.f(valueAnimator)).floatValue();
                GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment = this.f52756a;
                ComposeView composeView = ((in.swiggy.android.imPdp.databinding.a) giftCardCustomizationHybridFragment.t1()).w;
                float f3 = f2;
                composeView.setTranslationY((-f3) * fFloatValue);
                ((in.swiggy.android.imPdp.databinding.a) giftCardCustomizationHybridFragment.t1()).x.setTranslationY(f3 * 0.58f * fFloatValue);
            }
        });
        valueAnimatorOfFloat.start();
        if (!parentFragmentManager.popBackStackImmediate("GiftCardCustomizationHybridFragment", 1)) {
            this.p0 = false;
            return;
        }
        List<Fragment> fragments = parentFragmentManager.getFragments();
        fragments.getClass();
        ListIterator<Fragment> listIterator = fragments.listIterator(fragments.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                fragmentPrevious = null;
                break;
            }
            fragmentPrevious = listIterator.previous();
            Fragment fragment = fragmentPrevious;
            if (fragment.isAdded() && fragment != this) {
                break;
            }
        }
        Fragment fragment2 = fragmentPrevious;
        if (fragment2 == null) {
            return;
        }
        View view = fragment2.getView();
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        View view2 = fragment2.getView();
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.h
    public final boolean onBackPress() {
        C1();
        return true;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setSharedElementEnterTransition(B1());
        setSharedElementReturnTransition(B1());
        Fade fade = new Fade(1);
        fade.setDuration(350L);
        fade.setInterpolator(new androidx.interpolator.view.animation.b());
        setEnterTransition(fade);
        Fade fade2 = new Fade(2);
        fade2.setDuration(350L);
        fade2.setInterpolator(new androidx.interpolator.view.animation.b());
        setReturnTransition(fade2);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ((in.swiggy.android.imPdp.databinding.a) t1()).y.getViewTreeObserver().removeOnGlobalLayoutListener(this.C0);
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        super.onPause();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        Window window;
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(16);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        this.c0 = false;
        postponeEnterTransition(1L, TimeUnit.SECONDS);
        Object enterTransition = getEnterTransition();
        Transition transition = enterTransition instanceof Transition ? (Transition) enterTransition : null;
        if (transition != null) {
            transition.addListener(new i(this));
        }
        ((in.swiggy.android.imPdp.databinding.a) t1()).E.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.imPdp.giftcard.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i2 = GiftCardCustomizationHybridFragment.c1;
                this.f52757a.C1();
            }
        });
        ((in.swiggy.android.imPdp.databinding.a) t1()).B.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: in.swiggy.android.imPdp.giftcard.e
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view2, int i2, int i3, int i4, int i5) {
                int i6 = GiftCardCustomizationHybridFragment.c1;
                ((in.swiggy.android.imPdp.databinding.a) this.f52758a.t1()).F.setElevation(i3 > 0 ? 4.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
        });
        ((in.swiggy.android.imPdp.databinding.a) t1()).y.getViewTreeObserver().addOnGlobalLayoutListener(this.C0);
        ComposeView composeView = ((in.swiggy.android.imPdp.databinding.a) t1()).w;
        n2 n2Var = n2.f8101a;
        composeView.setViewCompositionStrategy(n2Var);
        ((in.swiggy.android.imPdp.databinding.a) t1()).x.setViewCompositionStrategy(n2Var);
        ((in.swiggy.android.imPdp.databinding.a) t1()).w.setContent(new androidx.compose.runtime.internal.f(new f(this, 2), true, 169894339));
        ((in.swiggy.android.imPdp.databinding.a) t1()).x.setContent(new androidx.compose.runtime.internal.f(new f(this, 3), true, -1370272262));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new GiftCardCustomizationHybridFragment$observeImage$1(this, null), 3);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new GiftCardCustomizationHybridFragment$observeNavigation$1(this, null), 3);
    }
}
