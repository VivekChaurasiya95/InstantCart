package in.swiggy.android.feature.collection;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import in.swiggy.android.commonapp.databinding.r1;
import in.swiggy.android.commonsui.swipeslider.SwipeSliderView;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerState;
import in.swiggy.android.supertooltips.ToolTipRelativeLayout;
import in.swiggy.android.view.ContextualTriggerView;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48043a;
    public final /* synthetic */ CollectionFragment b;

    public /* synthetic */ e(CollectionFragment collectionFragment, int i2) {
        this.f48043a = i2;
        this.b = collectionFragment;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.partialcart.y yVar;
        int i2 = this.f48043a;
        boolean z = true;
        CollectionFragment collectionFragment = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.dish.dishviewmodels.h0.V(collectionFragment.C1(), ((k0) collectionFragment.u1()).Y1, "cancel");
                return Unit.f87273a;
            case 1:
                int i3 = CollectionFragment.w2;
                return Integer.valueOf(collectionFragment.getResources().getDisplayMetrics().widthPixels);
            case 2:
                int i4 = CollectionFragment.w2;
                ((k0) collectionFragment.u1()).m7();
                ((k0) collectionFragment.u1()).F7();
                return Unit.f87273a;
            case 3:
                int i5 = CollectionFragment.w2;
                View view = ((r1) collectionFragment.t1()).V.f10142e;
                androidx.databinding.z zVar = (androidx.databinding.z) ((r1) collectionFragment.t1()).W.b;
                View view2 = zVar != null ? zVar.f10142e : null;
                ComposeView composeView = ((r1) collectionFragment.t1()).y;
                ComposeView composeView2 = ((r1) collectionFragment.t1()).z;
                View view3 = ((r1) collectionFragment.t1()).h2.f10142e;
                ContextualTriggerView contextualTriggerView = ((r1) collectionFragment.t1()).N;
                ContextualTriggerState currentState = contextualTriggerView.getCurrentState();
                ContextualTriggerState contextualTriggerState = ContextualTriggerState.Shown;
                if (currentState != contextualTriggerState) {
                    contextualTriggerView = null;
                }
                ContextualTriggerView contextualTriggerView2 = ((r1) collectionFragment.t1()).I;
                if (contextualTriggerView2.getCurrentState() != contextualTriggerState) {
                    contextualTriggerView2 = null;
                }
                SwipeSliderView swipeSliderViewD1 = collectionFragment.D1();
                MatchHourFloatyView matchHourFloatyViewB1 = collectionFragment.B1();
                in.swiggy.android.mndutils.interfaces.t tVar = collectionFragment.h2;
                return kotlin.collections.x.v(new View[]{view, view2, composeView, composeView2, view3, contextualTriggerView, contextualTriggerView2, swipeSliderViewD1, matchHourFloatyViewB1, tVar != null ? in.swiggy.android.foodcartcommons.services.c.z((in.swiggy.android.mvvm.home.services.o) tVar) : null, ((r1) collectionFragment.t1()).C});
            case 4:
                int i6 = CollectionFragment.w2;
                View view4 = ((r1) collectionFragment.t1()).L;
                view4.getClass();
                FrameLayout frameLayout = ((r1) collectionFragment.t1()).Q;
                frameLayout.getClass();
                View view5 = ((r1) collectionFragment.t1()).A;
                view5.getClass();
                ToolTipRelativeLayout toolTipRelativeLayout = ((r1) collectionFragment.t1()).Z1;
                toolTipRelativeLayout.getClass();
                return kotlin.collections.a0.j(view4, frameLayout, view5, toolTipRelativeLayout);
            case 5:
                int i7 = CollectionFragment.w2;
                k0 k0Var = (k0) collectionFragment.u1();
                if ((k0Var.v7() && k0Var.D6.isInitialized()) ? k0Var.r6().f61694h.p : false) {
                    View view6 = ((r1) collectionFragment.t1()).C;
                    view6.getClass();
                    if (view6.getVisibility() != 0 || ((yVar = collectionFragment.d2) != null && yVar.e())) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                int i8 = CollectionFragment.w2;
                in.swiggy.android.feature.landing.viewmodel.k0 k0Var2 = ((k0) collectionFragment.u1()).N3;
                if (k0Var2 != null) {
                    in.swiggy.android.feature.landing.viewmodel.k0.H(k0Var2, false);
                }
                return Unit.f87273a;
        }
    }
}
