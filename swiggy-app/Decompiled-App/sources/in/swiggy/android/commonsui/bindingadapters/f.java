package in.swiggy.android.commonsui.bindingadapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dash.timeline.TimeLineFragment;
import in.swiggy.android.dash.tracking.TrackingFragment;
import in.swiggy.android.dash.view.GenericTooltipLayout;
import in.swiggy.android.feature.scratchCards.ui.ScratchCardsActivity;
import in.swiggy.dls.componentkit.view.RoundedFrameLayout;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32173a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32174c;

    public /* synthetic */ f(int i2, Object obj, Object obj2) {
        this.f32173a = i2;
        this.b = obj;
        this.f32174c = obj2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        LayoutInflater layoutInflater;
        LayoutInflater layoutInflater2;
        int i2 = this.f32173a;
        View viewInflate = null;
        Object obj = this.b;
        Object obj2 = this.f32174c;
        switch (i2) {
            case 0:
                RecyclerView recyclerView = (RecyclerView) obj;
                try {
                    recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    recyclerView.setTag(-212, null);
                    break;
                } catch (Exception unused) {
                }
                recyclerView.post((Runnable) obj2);
                return;
            case 1:
                View view = (View) obj;
                if (view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) {
                    return;
                }
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                TimeLineFragment timeLineFragment = (TimeLineFragment) obj2;
                View view2 = timeLineFragment.getView();
                GenericTooltipLayout genericTooltipLayout = view2 != null ? (GenericTooltipLayout) view2.findViewById(in.swiggy.android.dash.h.generic_tooltip) : null;
                FragmentActivity activity = timeLineFragment.getActivity();
                if (activity != null && (layoutInflater = activity.getLayoutInflater()) != null) {
                    viewInflate = layoutInflater.inflate(in.swiggy.android.dash.i.layout_share_tooltip, (ViewGroup) genericTooltipLayout, false);
                }
                if (genericTooltipLayout != null) {
                    genericTooltipLayout.setContentView(viewInflate);
                }
                if (viewInflate != null) {
                    viewInflate.getViewTreeObserver().addOnGlobalLayoutListener(new com.afollestad.materialdialogs.utils.a(2, viewInflate, genericTooltipLayout, timeLineFragment));
                    return;
                }
                return;
            case 2:
                View view3 = (View) obj;
                if (view3.getMeasuredWidth() <= 0 || view3.getMeasuredHeight() <= 0) {
                    return;
                }
                view3.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                TrackingFragment trackingFragment = (TrackingFragment) obj2;
                View view4 = trackingFragment.getView();
                GenericTooltipLayout genericTooltipLayout2 = view4 != null ? (GenericTooltipLayout) view4.findViewById(in.swiggy.android.dash.h.generic_tooltip) : null;
                FragmentActivity activity2 = trackingFragment.getActivity();
                if (activity2 != null && (layoutInflater2 = activity2.getLayoutInflater()) != null) {
                    viewInflate = layoutInflater2.inflate(in.swiggy.android.dash.i.layout_share_tooltip, (ViewGroup) genericTooltipLayout2, false);
                }
                if (genericTooltipLayout2 != null) {
                    genericTooltipLayout2.setContentView(viewInflate);
                }
                if (viewInflate != null) {
                    viewInflate.getViewTreeObserver().addOnGlobalLayoutListener(new com.afollestad.materialdialogs.utils.a(3, viewInflate, genericTooltipLayout2, trackingFragment));
                    return;
                }
                return;
            case 3:
                RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) obj;
                if (roundedFrameLayout.getMeasuredWidth() <= 0 || roundedFrameLayout.getMeasuredHeight() <= 0) {
                    return;
                }
                roundedFrameLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                ScratchCardsActivity scratchCardsActivity = (ScratchCardsActivity) obj2;
                if (!scratchCardsActivity.y) {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(scratchCardsActivity, in.swiggy.dls.componentkit.c.dls_ck_scratch_card_initial_anim);
                    ((in.swiggy.android.commonapp.databinding.h) scratchCardsActivity.C0()).E.startAnimation(animationLoadAnimation);
                    animationLoadAnimation.setFillAfter(true);
                    animationLoadAnimation.setAnimationListener(new androidx.swiperefreshlayout.widget.i(scratchCardsActivity, 6));
                    return;
                }
                androidx.camera.core.imagecapture.k kVar = scratchCardsActivity.M;
                if (kVar != null) {
                    kVar.H(scratchCardsActivity.E);
                    return;
                } else {
                    Intrinsics.l("scratchCardsService");
                    throw null;
                }
            case 4:
                RecyclerView recyclerView2 = (RecyclerView) obj;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView2.getLayoutManager();
                linearLayoutManager.b1();
                ((in.swiggy.android.apputils.interfaces.a) obj2).b(linearLayoutManager.d1());
                recyclerView2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                return;
            case 5:
                ConstraintLayout constraintLayout = (ConstraintLayout) obj2;
                ((Function1) obj).invoke(Integer.valueOf(constraintLayout.getHeight()));
                constraintLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                return;
            default:
                in.swiggy.android.mvvm.home.viewmodel.a0 a0Var = (in.swiggy.android.mvvm.home.viewmodel.a0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                if (linearLayout.getHeight() <= 0) {
                    return;
                }
                View viewFindViewById = linearLayout.findViewById(in.swiggy.android.commonapp.h.category_tabs_container);
                if (viewFindViewById == null || viewFindViewById.getVisibility() == 8) {
                    linearLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    a0Var.invoke(Integer.valueOf(linearLayout.getHeight()));
                    return;
                }
                View viewFindViewById2 = linearLayout.findViewById(in.swiggy.android.commonapp.h.top_navigation_tab_bar_v2);
                if ((viewFindViewById2 != null ? viewFindViewById2.getMeasuredHeight() : 0) > 0) {
                    linearLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    a0Var.invoke(Integer.valueOf(linearLayout.getHeight()));
                    return;
                }
                return;
        }
    }
}
