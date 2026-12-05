package com.google.android.material.bottomappbar;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.c;
import in.swiggy.android.blpathways.tutorial.g;
import in.swiggy.android.blpathways.view.BlPathwaysIndicatorView;
import in.swiggy.android.commonapp.databinding.c2;
import in.swiggy.android.commonsui.ui.view.quickfilter.QuickFilterChip;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.filterchip.FilterUiSize;
import in.swiggy.android.dls.filterchip.dropdown.DropdownChip;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.onelabel.OneBanner;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.track.views.CriticalCommsWidgetView;
import in.swiggy.android.utils.toolargetool.d;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonsHalfCard;
import in.swiggy.dls.im.componentkit.items.tooltip.SpotlightTooltipView;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21933a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f21933a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        BlPathwaysIndicatorView blPathwaysIndicatorView;
        int i10 = this.f21933a;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Object obj = this.b;
        switch (i10) {
            case 0:
                throw null;
            case 1:
                com.google.android.material.tooltip.a aVar = (com.google.android.material.tooltip.a) obj;
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                aVar.I = iArr[0];
                view.getWindowVisibleDisplayFrame(aVar.C);
                return;
            case 2:
                view.removeOnLayoutChangeListener(this);
                m mVar = (m) obj;
                if (mVar.x()) {
                    k kVar = Result.b;
                    mVar.resumeWith(Unit.f87273a);
                    return;
                }
                return;
            case 3:
                view.removeOnLayoutChangeListener(this);
                g gVar = (g) obj;
                in.swiggy.android.blpathways.databinding.a aVar2 = gVar.f30632e;
                if (aVar2 != null && (blPathwaysIndicatorView = aVar2.x) != null) {
                    d.A(blPathwaysIndicatorView).c();
                }
                g.d(gVar);
                return;
            case 4:
                view.removeOnLayoutChangeListener(this);
                QuickFilterChip quickFilterChip = (QuickFilterChip) obj;
                QuickFilterChip.l(quickFilterChip, quickFilterChip, view.getWidth() - quickFilterChip.getContext().getResources().getDimensionPixelSize(h.spacing_xxx_small));
                return;
            case 5:
                view.removeOnLayoutChangeListener(this);
                DropdownChip dropdownChip = (DropdownChip) obj;
                DropdownChip.l(dropdownChip, dropdownChip, view.getWidth() - dropdownChip.getContext().getResources().getDimensionPixelSize(dropdownChip.f45044g == FilterUiSize.Compact ? h.spacing_xx_small : h.spacing_xxx_small));
                return;
            case 6:
                view.removeOnLayoutChangeListener(this);
                OneBanner oneBanner = (OneBanner) obj;
                boolean z = oneBanner.getTextView().getLineCount() > 1;
                DlsTextView textView = oneBanner.getTextView();
                if (z) {
                    f2 = oneBanner.b;
                }
                textView.setTranslationY(f2);
                return;
            case 7:
                view.removeOnLayoutChangeListener(this);
                DynamicWidgetFragment dynamicWidgetFragment = (DynamicWidgetFragment) obj;
                if (dynamicWidgetFragment.isAdded()) {
                    DLSLottieAnimationView dLSLottieAnimationView = dynamicWidgetFragment.G2;
                    if (dLSLottieAnimationView == null) {
                        Intrinsics.l("lottieAnimationView");
                        throw null;
                    }
                    dLSLottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    DLSLottieAnimationView dLSLottieAnimationView2 = dynamicWidgetFragment.G2;
                    if (dLSLottieAnimationView2 == null) {
                        Intrinsics.l("lottieAnimationView");
                        throw null;
                    }
                    dLSLottieAnimationView2.i();
                    utils.b bVar = dynamicWidgetFragment.Y1;
                    if (bVar != null) {
                        float f3 = bVar.f91116a;
                        float f4 = bVar.b;
                        try {
                            float width = bVar.f91118d / view.getWidth();
                            view.setScaleX(width);
                            view.setScaleY(width);
                            view.setPivotX(view.getWidth() / 2.0f);
                            view.setPivotY(view.getHeight() / 2.0f);
                            int[] iArr2 = new int[2];
                            view.getLocationOnScreen(iArr2);
                            float f5 = iArr2[0];
                            float f6 = iArr2[1];
                            float width2 = ((view.getWidth() * view.getScaleX()) / 2.0f) + f5;
                            float height = f4 - (((view.getHeight() * view.getScaleY()) / 2.0f) + f6);
                            view.setTranslationX(view.getTranslationX() + (f3 - width2));
                            view.setTranslationY(view.getTranslationY() + height);
                            DLSLottieAnimationView dLSLottieAnimationView3 = dynamicWidgetFragment.G2;
                            if (dLSLottieAnimationView3 == null) {
                                Intrinsics.l("lottieAnimationView");
                                throw null;
                            }
                            dynamicWidgetFragment.K2 = dLSLottieAnimationView3.getScaleX();
                            dynamicWidgetFragment.I2 = dLSLottieAnimationView3.getTranslationX();
                            dynamicWidgetFragment.J2 = dLSLottieAnimationView3.getTranslationY();
                            DLSLottieAnimationView dLSLottieAnimationView4 = dynamicWidgetFragment.G2;
                            if (dLSLottieAnimationView4 == null) {
                                Intrinsics.l("lottieAnimationView");
                                throw null;
                            }
                            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = dLSLottieAnimationView4.animate().translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setInterpolator(new AccelerateDecelerateInterpolator()).setStartDelay(200L).withEndAction(new com.google.android.material.snackbar.g(dynamicWidgetFragment, 10));
                            viewPropertyAnimatorWithEndAction.getClass();
                            utils.b bVar2 = dynamicWidgetFragment.Y1;
                            if (bVar2 != null) {
                                bVar2.f91120f.invoke();
                            }
                            viewPropertyAnimatorWithEndAction.start();
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 8:
                view.removeOnLayoutChangeListener(this);
                view.setTranslationY(-view.getHeight());
                view.animate().setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setListener(new c((c2) obj, 15));
                return;
            case 9:
                view.removeOnLayoutChangeListener(this);
                CriticalCommsWidgetView.a((CriticalCommsWidgetView) obj);
                return;
            case 10:
                view.removeOnLayoutChangeListener(this);
                CroutonsHalfCard croutonsHalfCard = (CroutonsHalfCard) obj;
                if (!croutonsHalfCard.isAttachedToWindow() || croutonsHalfCard.getVisibility() != 0 || croutonsHalfCard.f80199f) {
                    croutonsHalfCard.f80198e = false;
                    return;
                }
                view.animate().cancel();
                view.setTranslationY(view.getHeight());
                view.setAlpha(1.0f);
                view.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
                View view2 = croutonsHalfCard.b.f32429f;
                view2.animate().cancel();
                view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                view2.animate().alpha(1.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
                return;
            default:
                view.removeOnLayoutChangeListener(this);
                SpotlightTooltipView spotlightTooltipView = (SpotlightTooltipView) obj;
                spotlightTooltipView.f84105i = view.getWidth();
                spotlightTooltipView.f84106j = view.getHeight();
                spotlightTooltipView.b();
                spotlightTooltipView.invalidate();
                return;
        }
    }
}
