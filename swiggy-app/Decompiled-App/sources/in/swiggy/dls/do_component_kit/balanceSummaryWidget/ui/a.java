package in.swiggy.dls.do_component_kit.balanceSummaryWidget.ui;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.databinding.g;
import in.swiggy.dls.componentkit.orderitemcard.ui.c;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import kotlin.collections.a0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BalanceSummaryWidget f82372a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f82373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.util.viewAnimationHelper.a f82374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.a f82375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f82376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f82377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f82378h;

    public a(BalanceSummaryWidget balanceSummaryWidget, g gVar, c cVar) {
        this.f82372a = balanceSummaryWidget;
        this.b = gVar;
        this.f82373c = cVar;
        this.f82374d = new in.swiggy.dls.common_component_kit.util.viewAnimationHelper.a(balanceSummaryWidget, gVar.f80480e, cVar);
    }

    public static boolean b(in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.a aVar) {
        if (aVar == null) {
            return false;
        }
        if (!aVar.f82359i.isEmpty()) {
            return true;
        }
        String str = aVar.f82361k.f79601a;
        return (str == null || StringsKt.T(str)) ? false : true;
    }

    public final void a() {
        DoTextInfoV2 doTextInfoV2;
        g gVar = this.b;
        LinearLayout linearLayout = gVar.f80480e;
        AppCompatImageView appCompatImageView = gVar.f80487l;
        boolean z = this.f82376f;
        boolean z2 = (z && this.f82377g) ? false : true;
        appCompatImageView.setVisibility(z ? 0 : 8);
        appCompatImageView.setRotation(this.f82377g ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 180.0f);
        LinearLayout linearLayout2 = (LinearLayout) gVar.p;
        in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.a aVar = this.f82375e;
        String str = (aVar == null || (doTextInfoV2 = aVar.f82357g) == null) ? null : doTextInfoV2.f79601a;
        linearLayout2.setVisibility((str == null || StringsKt.T(str)) ? 8 : 0);
        boolean z3 = z2 && b(this.f82375e);
        linearLayout.setVisibility(z3 ? 0 : 8);
        if (z3) {
            ValueAnimator valueAnimator = this.f82374d.f79779f;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } else {
                    layoutParams.height = -2;
                    linearLayout.setLayoutParams(layoutParams);
                }
            }
        }
    }

    public final void c(boolean z) {
        q qVar = z ? new q(this, 10) : null;
        g gVar = this.b;
        for (View view : a0.j(gVar.f80484i, gVar.f80479d, gVar.f80487l)) {
            view.setClickable(z);
            view.setFocusable(z);
            view.setOnClickListener(qVar);
        }
    }

    public final void d(boolean z) throws Exception {
        int iC;
        boolean z2 = this.f82376f && this.f82377g;
        if (z == z2 || !this.f82372a.isLaidOut() || !b(this.f82375e) || (iC = in.swiggy.dls.common_component_kit.util.viewAnimationHelper.a.c(this.f82374d)) <= 0) {
            return;
        }
        if (z2) {
            iC = -iC;
        }
        this.f82373c.invoke(Integer.valueOf(iC));
    }
}
