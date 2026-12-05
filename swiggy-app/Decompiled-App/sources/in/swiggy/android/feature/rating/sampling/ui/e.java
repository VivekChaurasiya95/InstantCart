package in.swiggy.android.feature.rating.sampling.ui;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.composer.feature.referral.data.n0;
import in.swiggy.android.dls.theme.ThemeColorMode;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49936a = 1;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f49937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f49938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f49939e;

    public e(int i2, View view, in.swiggy.android.referral.xml.c cVar, in.swiggy.android.referral.xml.a aVar) {
        view.getClass();
        this.b = i2;
        this.f49937c = view;
        this.f49938d = cVar;
        this.f49939e = aVar;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        int i4 = this.f49936a;
        Object obj = this.f49939e;
        Object obj2 = this.f49938d;
        Object obj3 = this.f49937c;
        int i5 = this.b;
        boolean z = false;
        int i6 = 1;
        switch (i4) {
            case 0:
                FrameLayout frameLayout = (FrameLayout) obj2;
                RatingSampleHalfCardFragment ratingSampleHalfCardFragment = (RatingSampleHalfCardFragment) obj3;
                if (!ratingSampleHalfCardFragment.a2 && !ratingSampleHalfCardFragment.b2 && i3 != 0) {
                    recyclerView.C0();
                    recyclerView.u0(0);
                    ratingSampleHalfCardFragment.b2 = true;
                    ratingSampleHalfCardFragment.a2 = true;
                    ValueAnimator valueAnimator = ratingSampleHalfCardFragment.Z1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(frameLayout.getHeight(), i5);
                    valueAnimatorOfInt.setDuration(400L);
                    valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                    valueAnimatorOfInt.addUpdateListener(new in.swiggy.android.dls.filterchip.active.a(i6, ratingSampleHalfCardFragment, frameLayout, recyclerView));
                    valueAnimatorOfInt.addListener(new in.swiggy.android.feature.collection.service.f(ratingSampleHalfCardFragment, frameLayout, (BottomSheetBehavior) obj, valueAnimatorOfInt));
                    valueAnimatorOfInt.start();
                    ratingSampleHalfCardFragment.Z1 = valueAnimatorOfInt;
                    break;
                }
                break;
            default:
                d1 layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    int iB1 = linearLayoutManager.b1();
                    View viewC = linearLayoutManager.C(iB1);
                    boolean z2 = iB1 > 0 || (viewC != null && viewC.getBottom() < i5);
                    ((View) obj3).setVisibility(z2 ? 0 : 8);
                    n0 n0Var = ((in.swiggy.android.referral.xml.c) obj2).b.x;
                    ThemeColorMode themeColorMode = n0Var != null ? n0Var.b : null;
                    int i7 = themeColorMode == null ? -1 : in.swiggy.android.referral.xml.adapter.a.f62680a[themeColorMode.ordinal()];
                    if (i7 != 1) {
                        z = i7 != 2 ? z2 : true;
                    }
                    ((in.swiggy.android.referral.xml.a) obj).invoke(Boolean.valueOf(z));
                    break;
                }
                break;
        }
    }

    public e(RatingSampleHalfCardFragment ratingSampleHalfCardFragment, FrameLayout frameLayout, int i2, BottomSheetBehavior bottomSheetBehavior) {
        this.f49937c = ratingSampleHalfCardFragment;
        this.f49938d = frameLayout;
        this.b = i2;
        this.f49939e = bottomSheetBehavior;
    }
}
