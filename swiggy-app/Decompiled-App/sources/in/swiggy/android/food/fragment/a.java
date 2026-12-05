package in.swiggy.android.food.fragment;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.d1;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.feature.menuv2.viewmodel.h;
import in.swiggy.android.food.databinding.k;
import in.swiggy.android.food.pageviewmodels.v;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.view.ContextualTriggerView;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50824a;
    public final /* synthetic */ FoodDiscoveryFragment b;

    public /* synthetic */ a(FoodDiscoveryFragment foodDiscoveryFragment, int i2) {
        this.f50824a = i2;
        this.b = foodDiscoveryFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        View viewC;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction2;
        int i3 = this.f50824a;
        boolean z = false;
        FoodDiscoveryFragment foodDiscoveryFragment = this.b;
        switch (i3) {
            case 0:
                int i4 = FoodDiscoveryFragment.m2;
                foodDiscoveryFragment.A1();
                return Unit.f87273a;
            case 1:
                Map map = (Map) obj;
                int i5 = FoodDiscoveryFragment.m2;
                map.getClass();
                t tVar = foodDiscoveryFragment.U1;
                if (tVar != null) {
                    in.swiggy.android.foodcartcommons.services.c.X((o) tVar, map);
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.b bVar = (in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.b) obj;
                int i6 = FoodDiscoveryFragment.m2;
                if (bVar != null) {
                    y yVar = (y) foodDiscoveryFragment.u1();
                    yVar.getClass();
                    yVar.w4().f43198c.c(bVar.f50804a, bVar.b, new in.swiggy.android.tejas.feature.restaurant.model.f(bVar.f50806d, bVar.f50807e));
                }
                return Unit.f87273a;
            case 3:
                SwiggyCommonRecyclerView swiggyCommonRecyclerView = foodDiscoveryFragment.V1;
                if (swiggyCommonRecyclerView != null && (i2 = ((y) foodDiscoveryFragment.u1()).v) >= 0) {
                    d1 layoutManager = swiggyCommonRecyclerView.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (linearLayoutManager != null && (viewC = linearLayoutManager.C(i2)) != null) {
                        in.swiggy.android.feature.home.b bVar2 = new in.swiggy.android.feature.home.b(15, foodDiscoveryFragment, viewC);
                        if (foodDiscoveryFragment.W1 != null) {
                            bVar2.invoke();
                        } else {
                            ViewStub viewStub = (ViewStub) ((k) foodDiscoveryFragment.t1()).z.f6552a;
                            if (viewStub != null) {
                                viewStub.setOnInflateListener(new in.swiggy.android.clusterwidget.e(6, foodDiscoveryFragment, bVar2));
                            }
                            ViewStub viewStub2 = (ViewStub) ((k) foodDiscoveryFragment.t1()).z.f6552a;
                            if (viewStub2 != null) {
                                viewStub2.inflate();
                            }
                        }
                    }
                }
                return Unit.f87273a;
            case 4:
                final View view = foodDiscoveryFragment.W1;
                FrameLayout frameLayout = foodDiscoveryFragment.X1;
                FrameLayout frameLayout2 = foodDiscoveryFragment.Y1;
                if (view != null && (viewPropertyAnimatorAnimate2 = view.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(300L)) != null && (viewPropertyAnimatorWithEndAction2 = duration2.withEndAction(new Runnable() { // from class: in.swiggy.android.food.fragment.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i7 = FoodDiscoveryFragment.m2;
                        view.setVisibility(8);
                    }
                })) != null) {
                    viewPropertyAnimatorWithEndAction2.start();
                }
                if (frameLayout != null && (viewPropertyAnimatorAnimate = frameLayout.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null && (viewPropertyAnimatorWithEndAction = duration.withEndAction(new in.swiggy.android.commonsui.bindingadapters.b(24, frameLayout, frameLayout2))) != null) {
                    viewPropertyAnimatorWithEndAction.start();
                }
                if (view == null && frameLayout == null && frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
                return Unit.f87273a;
            case 5:
                h hVar = (h) obj;
                int i7 = FoodDiscoveryFragment.m2;
                hVar.getClass();
                if (hVar instanceof h) {
                    CTA cta = hVar.f49596a;
                    if (hVar.a()) {
                        androidx.camera.core.c.u(((y) foodDiscoveryFragment.u1()).I(), cta.getType(), cta.getLink(), new a(foodDiscoveryFragment, 7));
                    }
                }
                return Unit.f87273a;
            case 6:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i8 = FoodDiscoveryFragment.m2;
                if (zBooleanValue) {
                    ((y) foodDiscoveryFragment.u1()).w6();
                } else {
                    in.swiggy.android.fragmentservices.impl.e eVar = foodDiscoveryFragment.g1;
                    if (eVar == null) {
                        Intrinsics.l("locationComponentService");
                        throw null;
                    }
                    eVar.a(false);
                }
                return Unit.f87273a;
            case 7:
                int i9 = FoodDiscoveryFragment.m2;
                ((y) foodDiscoveryFragment.u1()).x0((String) obj, RequestMode.REQUEST_MODE_MANUAL_REFRESH.INSTANCE);
                return Unit.f87273a;
            case 8:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                int i10 = FoodDiscoveryFragment.m2;
                if (((y) foodDiscoveryFragment.u1()).o5().e()) {
                    foodDiscoveryFragment.a2 = iIntValue;
                    if (((y) foodDiscoveryFragment.u1()).z4 && ((y) foodDiscoveryFragment.u1()).o5().q) {
                        z = true;
                    }
                    foodDiscoveryFragment.I1(z);
                } else {
                    ((y) foodDiscoveryFragment.u1()).u4().f41726k.invoke(num);
                    ((y) foodDiscoveryFragment.u1()).m4().f41643g.invoke(num);
                }
                return Unit.f87273a;
            case 9:
                v vVar = (v) obj;
                int i11 = FoodDiscoveryFragment.m2;
                vVar.getClass();
                foodDiscoveryFragment.E1(vVar.f50959a, vVar.b);
                return Unit.f87273a;
            case 10:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i12 = FoodDiscoveryFragment.m2;
                ContextualTriggerView contextualTriggerViewB1 = foodDiscoveryFragment.B1(zBooleanValue2);
                if (contextualTriggerViewB1 != null) {
                    return new in.swiggy.android.discovery.services.c(contextualTriggerViewB1);
                }
                return null;
            case 11:
                int i13 = FoodDiscoveryFragment.m2;
                if (((Boolean) obj).booleanValue()) {
                    try {
                        FragmentActivity activity = foodDiscoveryFragment.getActivity();
                        if (activity != null) {
                            activity.reportFullyDrawn();
                        }
                    } catch (SecurityException e2) {
                        w.l("FoodDiscoveryFragment", e2);
                    }
                    break;
                }
                return Unit.f87273a;
            default:
                int i14 = FoodDiscoveryFragment.m2;
                if (!((y) foodDiscoveryFragment.u1()).f4) {
                    ((y) foodDiscoveryFragment.u1()).v4().d();
                }
                return Unit.f87273a;
        }
    }
}
