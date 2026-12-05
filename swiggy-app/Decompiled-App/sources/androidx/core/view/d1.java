package androidx.core.view;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.swiggylocation.animator.MarkerPositionAnimator;
import in.swiggy.dls.componentkit.tabs.TabsComponent;
import in.swiggy.dls.componentkit.tabs.TabsComponentV2;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui.SideNavigationMenuBarWidget;
import in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d1 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9894a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9895c;

    public /* synthetic */ d1(int i2, View view, Object obj) {
        this.f9894a = i2;
        this.f9895c = view;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        in.swiggy.android.discovery.contextualtrigger.triggers.d dVarM4;
        int i2 = this.f9894a;
        Object obj = this.f9895c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((View) ((androidx.appcompat.app.z0) ((com.google.android.gms.auth.api.signin.internal.h) obj2).b).f344d.getParent()).invalidate();
                break;
            case 1:
                DiscoveryWrapperFragment discoveryWrapperFragment = (DiscoveryWrapperFragment) obj2;
                in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) obj;
                int i3 = DiscoveryWrapperFragment.g2;
                valueAnimator.getClass();
                if (discoveryWrapperFragment.getView() != null && kVar != null && (dVarM4 = kVar.m4()) != null) {
                    dVarM4.f41724i = ((in.swiggy.android.commonapp.databinding.s1) discoveryWrapperFragment.t1()).w.getTranslationY();
                    dVarM4.d();
                    break;
                }
                break;
            case 2:
                View view = (View) obj;
                Function0 function0 = (Function0) obj2;
                valueAnimator.getClass();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                layoutParams.height = ((Integer) animatedValue).intValue();
                view.requestLayout();
                if (Intrinsics.e(valueAnimator.getAnimatedValue(), 0)) {
                    function0.invoke();
                }
                break;
            case 3:
                View view2 = (View) obj;
                ValueAnimator valueAnimator2 = (ValueAnimator) obj2;
                valueAnimator.getClass();
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                layoutParams2.height = ((Integer) animatedValue2).intValue();
                view2.requestLayout();
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                animatedValue3.getClass();
                if (((Integer) animatedValue3).intValue() == view2.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_40dp)) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
                    animatorSet.play(valueAnimator2);
                    animatorSet.setStartDelay(100L);
                    animatorSet.start();
                }
                break;
            case 4:
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj2;
                MarkerPositionAnimator markerPositionAnimator = (MarkerPositionAnimator) obj;
                int iIntValue = ((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue();
                if (ref$IntRef.f87427a < iIntValue) {
                    ref$IntRef.f87427a = iIntValue;
                    com.google.android.gms.maps.model.g gVar = markerPositionAnimator.b;
                    List list = markerPositionAnimator.f64720d;
                    if (gVar != null && list != null) {
                        List list2 = list;
                        List listA = gVar.a();
                        listA.getClass();
                        listA.removeAll(list2.subList(0, (list2.size() * iIntValue) / 100));
                        gVar.d(listA);
                        break;
                    }
                }
                break;
            case 5:
                valueAnimator.getClass();
                in.swiggy.android.widget.stackedDiscovery.animation.i iVarE = ((in.swiggy.android.widget.stackedDiscovery.animation.g) obj).e();
                float animatedFraction = valueAnimator.getAnimatedFraction();
                iVarE.getClass();
                ((in.swiggy.android.widget.stackedDiscovery.animation.d) obj2).a(in.swiggy.android.widget.stackedDiscovery.animation.i.b(animatedFraction));
                break;
            case 6:
                in.swiggy.dls.common_component_kit.util.viewAnimationHelper.a aVar = (in.swiggy.dls.common_component_kit.util.viewAnimationHelper.a) obj2;
                ValueAnimator valueAnimator3 = (ValueAnimator) obj;
                valueAnimator.getClass();
                if (!aVar.f79775a.isAttachedToWindow()) {
                    valueAnimator3.cancel();
                } else {
                    Object animatedValue4 = valueAnimator.getAnimatedValue();
                    animatedValue4.getClass();
                    aVar.a(((Integer) animatedValue4).intValue());
                }
                break;
            case 7:
                TabsComponent tabsComponent = (TabsComponent) obj2;
                int i4 = TabsComponent.f82112j;
                valueAnimator.getClass();
                MaterialCardView materialCardView = (MaterialCardView) tabsComponent.f82115d.f44986e;
                Object animatedValue5 = ((ValueAnimator) obj).getAnimatedValue();
                animatedValue5.getClass();
                materialCardView.setX(((Float) animatedValue5).floatValue());
                tabsComponent.invalidate();
                break;
            case 8:
                TabsComponentV2 tabsComponentV2 = (TabsComponentV2) obj2;
                int i5 = TabsComponentV2.f82121k;
                valueAnimator.getClass();
                FrameLayout frameLayout = (FrameLayout) tabsComponentV2.f82124d.f32424g;
                Object animatedValue6 = ((ValueAnimator) obj).getAnimatedValue();
                animatedValue6.getClass();
                frameLayout.setX(((Float) animatedValue6).floatValue());
                tabsComponentV2.invalidate();
                break;
            case 9:
                Ref$IntRef ref$IntRef2 = (Ref$IntRef) obj2;
                int i6 = SideNavigationMenuBarWidget.f83226j;
                int iIntValue2 = ((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue();
                int i7 = iIntValue2 - ref$IntRef2.f87427a;
                ref$IntRef2.f87427a = iIntValue2;
                ((SideNavigationMenuBarWidget) obj).f83234i.x.scrollBy(0, i7);
                break;
            case 10:
                Ref$IntRef ref$IntRef3 = (Ref$IntRef) obj2;
                ViewPager2 viewPager2 = (ViewPager2) obj;
                int iIntValue3 = ((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue();
                float f2 = iIntValue3 - ref$IntRef3.f87427a;
                if (viewPager2.e()) {
                    viewPager2.c(-f2);
                }
                ref$IntRef3.f87427a = iIntValue3;
                break;
            case 11:
                ((in.swiggy.dls.do_component_kit.utils.viewAnimationHelper.d) obj2).b = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                ((View) obj).invalidateOutline();
                break;
            default:
                androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) obj2;
                int i8 = InstamartCartCroutonV2.M;
                eVar.E = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                ((FrameLayout) obj).setLayoutParams(eVar);
                break;
        }
    }

    public /* synthetic */ d1(int i2, Object obj, Object obj2) {
        this.f9894a = i2;
        this.b = obj;
        this.f9895c = obj2;
    }
}
