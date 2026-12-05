package in.swiggy.android.mvvm.services;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import in.swiggy.android.apputils.scenes.ScenesState;
import in.swiggy.android.view.DineoutScenesToolbar;
import in.swiggy.dls.componentkit.searchbar.DineoutScenesSearchBarItem;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DineoutScenesToolbar f57938a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f57939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f57940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f57941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f57942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f57943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f57944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f57945i;

    public i(DineoutScenesToolbar dineoutScenesToolbar, DineoutScenesSearchBarItem dineoutScenesSearchBarItem) {
        dineoutScenesToolbar.getClass();
        dineoutScenesSearchBarItem.getClass();
        this.f57938a = dineoutScenesToolbar;
        this.b = dineoutScenesSearchBarItem;
        this.f57939c = in.swiggy.android.menupage.fragment.g.j(95.0f, dineoutScenesToolbar.getContext());
        this.f57940d = in.swiggy.android.menupage.fragment.g.j(40.0f, dineoutScenesToolbar.getContext());
        this.f57941e = in.swiggy.android.menupage.fragment.g.j(56.0f, dineoutScenesToolbar.getContext());
        this.f57942f = in.swiggy.android.menupage.fragment.g.j(45.0f, dineoutScenesToolbar.getContext());
        this.f57943g = in.swiggy.android.menupage.fragment.g.j(32.0f, dineoutScenesToolbar.getContext());
    }

    public final void a(ScenesState scenesState, boolean z, boolean z2, int i2) {
        scenesState.getClass();
        float f2 = this.f57943g;
        float f3 = this.f57941e;
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        View view = this.b;
        DineoutScenesToolbar dineoutScenesToolbar = this.f57938a;
        if (z2) {
            ValueAnimator valueAnimator = this.f57945i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            DineoutScenesSearchBarItem dineoutScenesSearchBarItem = view instanceof DineoutScenesSearchBarItem ? (DineoutScenesSearchBarItem) view : null;
            if (dineoutScenesSearchBarItem != null) {
                dineoutScenesSearchBarItem.m(false);
            }
            int width = (int) (dineoutScenesToolbar.getWidth() - f2);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.width = width;
            marginLayoutParams.height = (int) f3;
            view.setLayoutParams(marginLayoutParams);
            this.f57944h = false;
            dineoutScenesToolbar.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            ViewParent parent = dineoutScenesToolbar.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.setClipBounds(null);
                return;
            }
            return;
        }
        ViewParent parent2 = dineoutScenesToolbar.getParent();
        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup2 != null && dineoutScenesToolbar.getHeight() > 0) {
            viewGroup2.setClipBounds(new Rect(0, viewGroup2.getHeight() - dineoutScenesToolbar.getHeight(), viewGroup2.getWidth(), viewGroup2.getHeight()));
            dineoutScenesToolbar.setTranslationY(-Math.min(i2, dineoutScenesToolbar.getHeight()));
        }
        float initialSearchBarHeight = dineoutScenesToolbar.getInitialSearchBarHeight() - this.f57942f;
        if (initialSearchBarHeight < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            initialSearchBarHeight = 0.0f;
        }
        if (initialSearchBarHeight > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f4 = -Math.min(i2, initialSearchBarHeight);
        }
        view.setTranslationY(f4);
        boolean z3 = scenesState == ScenesState.COLLAPSED_HIDE_PROFILE_ICON;
        if (z3 && !this.f57944h) {
            DineoutScenesSearchBarItem dineoutScenesSearchBarItem2 = view instanceof DineoutScenesSearchBarItem ? (DineoutScenesSearchBarItem) view : null;
            if (dineoutScenesSearchBarItem2 != null) {
                dineoutScenesSearchBarItem2.m(true);
            }
            b((int) this.f57939c, (int) this.f57940d);
            this.f57944h = true;
        } else if (!z3 && this.f57944h) {
            DineoutScenesSearchBarItem dineoutScenesSearchBarItem3 = view instanceof DineoutScenesSearchBarItem ? (DineoutScenesSearchBarItem) view : null;
            if (dineoutScenesSearchBarItem3 != null) {
                dineoutScenesSearchBarItem3.m(false);
            }
            b((int) (dineoutScenesToolbar.getWidth() - f2), (int) f3);
            this.f57944h = false;
        }
        if (!z || z3) {
            return;
        }
        DineoutScenesSearchBarItem dineoutScenesSearchBarItem4 = view instanceof DineoutScenesSearchBarItem ? (DineoutScenesSearchBarItem) view : null;
        if (dineoutScenesSearchBarItem4 != null) {
            dineoutScenesSearchBarItem4.m(false);
        }
    }

    public final void b(int i2, int i3) {
        ValueAnimator valueAnimator = this.f57945i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i4 = marginLayoutParams.width;
        int i5 = marginLayoutParams.height;
        if (i4 == i2 && i5 == i3) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.food.pageviewmodels.i(i4, i2, i5, i3, this));
        this.f57945i = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public final void c(in.swiggy.android.dinersone.ui.scenes.c cVar) {
        this.f57938a.setNavigationUpClickListener(cVar);
    }

    public final void d(in.swiggy.android.dinersone.ui.scenes.b bVar) {
        this.b.setOnClickListener(bVar);
    }
}
