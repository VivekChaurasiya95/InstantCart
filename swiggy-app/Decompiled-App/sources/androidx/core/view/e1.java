package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.databinding.z;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.wibmo.threeds2.sdk.event.ACSPageEvents;
import com.wibmo.threeds2.sdk.ui.ChallengeNativeActivity;
import in.swiggy.android.commonapp.databinding.t4;
import in.swiggy.android.commonsui.swipeslider.SwipeSliderView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.widget.instamart.item.component.carousel.ListingMediaPagerView;
import in.swiggy.android.widget.instamart.item.component.shoppingList.MultiCategoryShoppingListItemComponent;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9902a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9903c;

    public /* synthetic */ e1(int i2, Object obj, Object obj2) {
        this.f9902a = i2;
        this.f9903c = obj;
        this.b = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i2 = this.f9902a;
        Object obj = this.f9903c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((g1) obj).onAnimationCancel((View) obj2);
                break;
            case 8:
                animator.getClass();
                in.swiggy.android.instamartcommons.imReels.sneakpeek.f fVar = (in.swiggy.android.instamartcommons.imReels.sneakpeek.f) obj;
                fVar.e((ViewPager2) obj2);
                fVar.i();
                fVar.f55229f = null;
                break;
            case 9:
                animator.getClass();
                kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) obj2;
                if (mVar.x()) {
                    kotlin.k kVar = Result.b;
                    mVar.resumeWith(Unit.f87273a);
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) throws JSONException {
        int i2 = this.f9902a;
        final int i3 = 1;
        final int i4 = 0;
        Object obj = this.b;
        Object obj2 = this.f9903c;
        switch (i2) {
            case 0:
                ((g1) obj2).onAnimationEnd((View) obj);
                return;
            case 1:
                s1 s1Var = (s1) obj2;
                s1Var.f9993a.e(1.0f);
                m1.f((View) obj, s1Var);
                return;
            case 2:
                ((androidx.collection.g) obj2).remove(animator);
                ((androidx.transition.v) obj).n.remove(animator);
                return;
            case 3:
                String str = (String) obj2;
                super.onAnimationEnd(animator);
                com.wibmo.threeds2.sdk.ui.m mVar = (com.wibmo.threeds2.sdk.ui.m) obj;
                if (mVar.f27264h.getProgress() == 100) {
                    mVar.A.s(str);
                    mVar.f27259c.setText(str);
                    if (com.wibmo.threeds2.sdk.ui.t.h((Activity) mVar.E.get())) {
                        com.google.android.gms.dynamic.d dVar = mVar.A;
                        dVar.getClass();
                        com.wibmo.threeds2.sdk.ui.a.w.f27232g.x(ACSPageEvents.OTP_AUTO_SUBMIT);
                        ((ChallengeNativeActivity) dVar.b).U0();
                        return;
                    }
                    mVar.f27260d.setVisibility(8);
                    mVar.f27267k.setVisibility(0);
                    mVar.p.setVisibility(8);
                    mVar.f27268l.setText("Submit OTP");
                    Toast.makeText(((Activity) mVar.E.get()).getApplicationContext(), ((Activity) mVar.E.get()).getResources().getString(com.wibmo.threeds2.sdk.h.no_internet), 0).show();
                    return;
                }
                return;
            case 4:
                animator.getClass();
                ((SwipeSliderView) obj2).f32372k = false;
                Function0 function0 = (Function0) obj;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 5:
                animator.getClass();
                ((View) obj).setTag(in.swiggy.android.food.d.tag_bl_pathways_collapse_animator, null);
                ((in.swiggy.android.food.utils.a) obj2).invoke();
                return;
            case 6:
                animator.getClass();
                final DynamicWidgetFragment dynamicWidgetFragment = (DynamicWidgetFragment) obj2;
                DLSLottieAnimationView dLSLottieAnimationView = dynamicWidgetFragment.G2;
                if (dLSLottieAnimationView == null) {
                    Intrinsics.l("lottieAnimationView");
                    throw null;
                }
                dLSLottieAnimationView.k();
                if (dynamicWidgetFragment.isAdded()) {
                    FrameLayout frameLayout = ((t4) ((androidx.databinding.z) obj)).z;
                    frameLayout.setAlpha(1.0f);
                    frameLayout.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L).withEndAction(new in.swiggy.android.dovoucher.fragments.b(frameLayout)).start();
                    if (dynamicWidgetFragment.isAdded()) {
                        in.swiggy.android.commonapp.databinding.t1 t1Var = dynamicWidgetFragment.A2;
                        t1Var.getClass();
                        final androidx.databinding.z zVar = (androidx.databinding.z) t1Var.y.b;
                        if (zVar instanceof t4) {
                            SwiggyImageView swiggyImageView = ((t4) zVar).w;
                            swiggyImageView.setAlpha(1.0f);
                            swiggyImageView.setVisibility(0);
                            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = swiggyImageView.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(500L).withEndAction(new Runnable() { // from class: in.swiggy.android.fragments.dynamicWidget.c
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i5 = i4;
                                    z zVar2 = zVar;
                                    DynamicWidgetFragment dynamicWidgetFragment2 = dynamicWidgetFragment;
                                    switch (i5) {
                                        case 0:
                                            in.swiggy.android.commonapp.navigator.d dVar2 = DynamicWidgetFragment.L2;
                                            if (dynamicWidgetFragment2.isAdded()) {
                                                SwiggyImageView swiggyImageView2 = ((t4) zVar2).w;
                                                swiggyImageView2.getClass();
                                                swiggyImageView2.setVisibility(8);
                                                break;
                                            }
                                            break;
                                        default:
                                            in.swiggy.android.commonapp.navigator.d dVar3 = DynamicWidgetFragment.L2;
                                            if (dynamicWidgetFragment2.isAdded()) {
                                                if (zVar2 instanceof t4) {
                                                    ((t4) zVar2).y.setClickable(true);
                                                }
                                                utils.b bVar = dynamicWidgetFragment2.Y1;
                                                if (bVar != null) {
                                                    bVar.f91119e.invoke();
                                                }
                                                dynamicWidgetFragment2.Y1 = null;
                                                dynamicWidgetFragment2.dismissAllowingStateLoss();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            viewPropertyAnimatorWithEndAction.getClass();
                            viewPropertyAnimatorWithEndAction.start();
                        }
                        DLSLottieAnimationView dLSLottieAnimationView2 = dynamicWidgetFragment.G2;
                        if (dLSLottieAnimationView2 != null) {
                            dLSLottieAnimationView2.animate().translationX(dynamicWidgetFragment.I2).translationY(dynamicWidgetFragment.J2).scaleX(dynamicWidgetFragment.K2).scaleY(dynamicWidgetFragment.K2).setInterpolator(new AccelerateDecelerateInterpolator()).setDuration(400L).withEndAction(new Runnable() { // from class: in.swiggy.android.fragments.dynamicWidget.c
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i5 = i3;
                                    z zVar2 = zVar;
                                    DynamicWidgetFragment dynamicWidgetFragment2 = dynamicWidgetFragment;
                                    switch (i5) {
                                        case 0:
                                            in.swiggy.android.commonapp.navigator.d dVar2 = DynamicWidgetFragment.L2;
                                            if (dynamicWidgetFragment2.isAdded()) {
                                                SwiggyImageView swiggyImageView2 = ((t4) zVar2).w;
                                                swiggyImageView2.getClass();
                                                swiggyImageView2.setVisibility(8);
                                                break;
                                            }
                                            break;
                                        default:
                                            in.swiggy.android.commonapp.navigator.d dVar3 = DynamicWidgetFragment.L2;
                                            if (dynamicWidgetFragment2.isAdded()) {
                                                if (zVar2 instanceof t4) {
                                                    ((t4) zVar2).y.setClickable(true);
                                                }
                                                utils.b bVar = dynamicWidgetFragment2.Y1;
                                                if (bVar != null) {
                                                    bVar.f91119e.invoke();
                                                }
                                                dynamicWidgetFragment2.Y1 = null;
                                                dynamicWidgetFragment2.dismissAllowingStateLoss();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }).start();
                            return;
                        } else {
                            Intrinsics.l("lottieAnimationView");
                            throw null;
                        }
                    }
                    return;
                }
                return;
            case 7:
                animator.getClass();
                View view = (View) obj;
                view.post(new in.swiggy.android.fragmentservices.impl.k(view, (LottieAnimationView) obj2, i4));
                return;
            case 8:
                animator.getClass();
                in.swiggy.android.instamartcommons.imReels.sneakpeek.f fVar = (in.swiggy.android.instamartcommons.imReels.sneakpeek.f) obj2;
                fVar.e((ViewPager2) obj);
                fVar.i();
                fVar.f55229f = null;
                return;
            case 9:
                animator.getClass();
                in.swiggy.android.mndutils.litemode.e eVar = (in.swiggy.android.mndutils.litemode.e) obj2;
                eVar.T3(100.0f);
                eVar.f57175m = null;
                eVar.X3(true);
                kotlinx.coroutines.m mVar2 = (kotlinx.coroutines.m) obj;
                if (mVar2.x()) {
                    kotlin.k kVar = Result.b;
                    mVar2.resumeWith(Unit.f87273a);
                    return;
                }
                return;
            case 10:
                animator.getClass();
                ((ListingMediaPagerView) obj2).A = null;
                ((Function0) obj).invoke();
                return;
            case 11:
                animator.getClass();
                List list = ((in.swiggy.android.widget.instamart.item.component.shoppingList.b) obj).f74068a;
                MultiCategoryShoppingListItemComponent.n((MultiCategoryShoppingListItemComponent) obj2, new in.swiggy.android.widget.instamart.item.component.p((String) list.get(0), (String) list.get(1), (String) list.get(2), GradientDrawable.Orientation.LEFT_RIGHT));
                return;
            default:
                animator.getClass();
                ((in.swiggy.matchhours.ui.animation.slide.a) obj2).f85217a.setVisibility(8);
                in.swiggy.matchhours.ui.animation.d dVar2 = (in.swiggy.matchhours.ui.animation.d) obj;
                if (dVar2 != null) {
                    dVar2.onComplete();
                    return;
                }
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i2 = this.f9902a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((g1) this.f9903c).onAnimationStart((View) obj);
                break;
            case 1:
            default:
                super.onAnimationStart(animator);
                break;
            case 2:
                ((androidx.transition.v) obj).n.add(animator);
                break;
        }
    }

    public /* synthetic */ e1(Object obj, Object obj2, boolean z, int i2) {
        this.f9902a = i2;
        this.b = obj;
        this.f9903c = obj2;
    }
}
