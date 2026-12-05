package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.ViewOverlay;
import android.widget.FrameLayout;
import androidx.databinding.ObservableFloat;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import com.google.mlkit.genai.common.GenAiException;
import com.robinhood.ticker.TickerView;
import in.swiggy.android.commonsui.swipeslider.SwipeSliderView;
import in.swiggy.android.discovery.views.EdgeFadedRevealLayout;
import in.swiggy.android.feature.home.stackedwidget.DineoutSlidingSelectorLayout;
import in.swiggy.android.track.views.RefreshAnimationView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f639a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f639a = i2;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i2 = this.f639a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.w = null;
                actionBarOverlayLayout.f549j = false;
                break;
            case 10:
                animator.getClass();
                ((in.swiggy.android.discovery.contextualtrigger.triggers.k) obj).f41751j = null;
                break;
            case 13:
                animator.getClass();
                ((ObservableFloat) ((androidx.browser.customtabs.d) obj).f899f).f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
            case 16:
                animator.getClass();
                String str = (String) obj;
                kotlinx.coroutines.flow.q0 q0Var = in.swiggy.android.compose.screen.host.transition.b.f35664a;
                in.swiggy.android.compose.screen.host.transition.a aVar = (in.swiggy.android.compose.screen.host.transition.a) q0Var.getValue();
                if (aVar != null && Intrinsics.e(aVar.f35658a, str)) {
                    q0Var.k(null);
                }
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i2 = this.f639a;
        int i3 = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.w = null;
                actionBarOverlayLayout.f549j = false;
                break;
            case 1:
                ((androidx.transition.v) obj).m();
                animator.removeListener(this);
                break;
            case 2:
                ArrayList arrayList = new ArrayList(((androidx.vectordrawable.graphics.drawable.f) obj).f12162e);
                int size = arrayList.size();
                while (i3 < size) {
                    ((com.google.android.material.progressindicator.c) arrayList.get(i3)).a();
                    i3++;
                }
                break;
            case 3:
                ((HideBottomViewOnScrollBehavior) obj).f21921c = null;
                break;
            case 4:
                com.google.android.material.floatingactionbutton.h hVar = (com.google.android.material.floatingactionbutton.h) obj;
                hVar.s = 0;
                hVar.n = null;
                break;
            case 5:
                super.onAnimationEnd(animator);
                com.google.android.material.slider.c cVar = (com.google.android.material.slider.c) obj;
                for (com.google.android.material.tooltip.a aVar : cVar.f22395k) {
                    ViewGroup viewGroupW = com.facebook.appevents.c.w(cVar);
                    ((ViewOverlay) (viewGroupW == null ? null : new com.google.android.material.internal.l(viewGroupW)).b).remove(aVar);
                }
                break;
            case 6:
                com.google.android.material.textfield.n nVar = (com.google.android.material.textfield.n) obj;
                nVar.f22506c.setChecked(nVar.f22501j);
                nVar.p.start();
                break;
            case 7:
                ((ExpandableTransformationBehavior) obj).b = null;
                break;
            case 8:
                TickerView tickerView = (TickerView) obj;
                ArrayList arrayList2 = (ArrayList) tickerView.f25398c.f370d;
                int size2 = arrayList2.size();
                while (i3 < size2) {
                    com.robinhood.ticker.b bVar = (com.robinhood.ticker.b) arrayList2.get(i3);
                    bVar.a();
                    bVar.n = bVar.f25419l;
                    i3++;
                }
                tickerView.a();
                tickerView.invalidate();
                break;
            case 9:
                animator.getClass();
                ((SwipeSliderView) obj).f32372k = false;
                break;
            case 10:
                animator.getClass();
                ((in.swiggy.android.discovery.contextualtrigger.triggers.k) obj).f41751j = null;
                break;
            case 11:
            case 17:
            default:
                super.onAnimationEnd(animator);
                break;
            case 12:
                animator.getClass();
                DineoutSlidingSelectorLayout dineoutSlidingSelectorLayout = (DineoutSlidingSelectorLayout) obj;
                if (dineoutSlidingSelectorLayout.b == animator) {
                    dineoutSlidingSelectorLayout.b = null;
                    dineoutSlidingSelectorLayout.h();
                    break;
                }
                break;
            case 13:
                animator.getClass();
                ((ObservableFloat) ((androidx.browser.customtabs.d) obj).f899f).f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
            case 14:
                animator.getClass();
                ((in.swiggy.android.foodcart.partialcart.a) obj).f51163j.invoke();
                break;
            case 15:
                animator.getClass();
                View view = ((in.swiggy.android.commonapp.databinding.c2) obj).T;
                if (view.getHeight() > 0) {
                    view.getClass();
                    view.setVisibility(0);
                }
                break;
            case 16:
                animator.getClass();
                String str = (String) obj;
                kotlinx.coroutines.flow.q0 q0Var = in.swiggy.android.compose.screen.host.transition.b.f35664a;
                in.swiggy.android.compose.screen.host.transition.a aVar2 = (in.swiggy.android.compose.screen.host.transition.a) q0Var.getValue();
                if (aVar2 != null && Intrinsics.e(aVar2.f35658a, str)) {
                    q0Var.k(null);
                }
                break;
            case 18:
                animator.getClass();
                animator.removeListener(this);
                kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) obj;
                if (mVar.x()) {
                    kotlin.k kVar = Result.b;
                    mVar.resumeWith(Unit.f87273a);
                }
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.supertooltips.b bVar2 = (in.swiggy.android.supertooltips.b) obj;
                if (bVar2.getParent() != null) {
                    ((ViewManager) bVar2.getParent()).removeView(bVar2);
                }
                break;
            case 20:
                animator.getClass();
                RefreshAnimationView refreshAnimationView = (RefreshAnimationView) obj;
                refreshAnimationView.f67877d.setVisibility(0);
                refreshAnimationView.f67876c.setVisibility(8);
                break;
            case 21:
                animator.getClass();
                in.swiggy.android.widget.stackedDiscovery.animation.g gVar = (in.swiggy.android.widget.stackedDiscovery.animation.g) obj;
                if (!gVar.f78583e) {
                    gVar.f78581c = null;
                    in.swiggy.android.widget.stackedDiscovery.animation.g.f((AnimatorSet) animator);
                }
                break;
            case 22:
                animator.getClass();
                ((in.swiggy.dls.componentkit.searchbar.hint.c) obj).invoke();
                break;
            case 23:
                animator.getClass();
                ((in.swiggy.android.food.utils.a) obj).invoke();
                break;
            case 24:
                animator.getClass();
                ((FrameLayout) obj).setVisibility(8);
                break;
            case 25:
                animator.getClass();
                in.swiggy.dls.im.componentkit.databinding.c cVar2 = ((in.swiggy.dls.im.componentkit.croutons.cart.q) obj).b;
                cVar2.f83626j.setVisibility(8);
                cVar2.f83626j.setAlpha(1.0f);
                break;
            case 26:
                animator.getClass();
                for (View view2 : (List) obj) {
                    view2.setVisibility(8);
                    view2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                animator.getClass();
                in.swiggy.matchhours.ui.animation.d dVar = (in.swiggy.matchhours.ui.animation.d) obj;
                if (dVar != null) {
                    dVar.onComplete();
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f639a) {
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i2 = this.f639a;
        Object obj = this.b;
        switch (i2) {
            case 2:
                ArrayList arrayList = new ArrayList(((androidx.vectordrawable.graphics.drawable.f) obj).f12162e);
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((com.google.android.material.progressindicator.c) arrayList.get(i3)).getClass();
                }
                break;
            case 4:
                com.google.android.material.floatingactionbutton.h hVar = (com.google.android.material.floatingactionbutton.h) obj;
                hVar.t.a(0, false);
                hVar.s = 2;
                hVar.n = animator;
                break;
            case 11:
                animator.getClass();
                EdgeFadedRevealLayout edgeFadedRevealLayout = (EdgeFadedRevealLayout) obj;
                int childCount = edgeFadedRevealLayout.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    edgeFadedRevealLayout.getChildAt(i4).setVisibility(0);
                }
                break;
            case 14:
                animator.getClass();
                ((in.swiggy.android.foodcart.partialcart.a) obj).f51164k.invoke();
                break;
            case 17:
                animator.getClass();
                ((in.swiggy.android.instamartcommons.imReels.sneakpeek.f) obj).l();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                break;
            case 28:
                animator.getClass();
                AnimatorSet animatorSet = ((in.swiggy.matchhours.ui.animation.expand.b) obj).f85191h;
                if (animatorSet != null) {
                    animatorSet.start();
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }
}
