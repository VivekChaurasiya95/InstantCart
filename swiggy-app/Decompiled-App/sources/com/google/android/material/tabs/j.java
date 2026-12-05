package com.google.android.material.tabs;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.clusterwidget.ClusterWidget;
import in.swiggy.android.track.v4.service.s;
import in.swiggy.android.track.views.CriticalCommsWidgetView;
import in.swiggy.dls.componentkit.coupons.ui.CouponCardView;
import in.swiggy.dls.do_component_kit.offerwidget.v3.DineCashOfferItem;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22456a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22457c;

    public /* synthetic */ j(int i2, View view, Object obj) {
        this.f22456a = i2;
        this.f22457c = obj;
        this.b = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        in.swiggy.android.dls.imageloading.e eVar;
        int i10 = this.f22456a;
        str = null;
        String str = null;
        Object obj = this.f22457c;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                View view2 = (View) obj2;
                if (view2.getVisibility() == 0) {
                    ((k) obj).c(view2);
                }
                break;
            case 1:
                view.removeOnLayoutChangeListener(this);
                View view3 = ((in.swiggy.android.blpathways.databinding.a) obj2).w;
                ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginEnd(0);
                    marginLayoutParams.setMarginStart((int) ((in.swiggy.android.blpathways.tutorial.g) obj).l(18.0f));
                    view3.setLayoutParams(marginLayoutParams);
                    view3.requestLayout();
                    break;
                }
                break;
            case 2:
                view.removeOnLayoutChangeListener(this);
                ((Function1) obj2).invoke(Integer.valueOf(((ClusterWidget) obj).getHeight()));
                break;
            case 3:
                view.removeOnLayoutChangeListener(this);
                s sVar = (s) obj;
                if (sVar.h()) {
                    WeakReference weakReference = sVar.a0;
                    if ((weakReference != null ? (View) weakReference.get() : null) == ((View) obj2)) {
                        sVar.n();
                    }
                }
                break;
            case 4:
                in.swiggy.android.dls.imageloading.e eVar2 = (in.swiggy.android.dls.imageloading.e) obj;
                view.removeOnLayoutChangeListener(this);
                CriticalCommsWidgetView criticalCommsWidgetView = (CriticalCommsWidgetView) obj2;
                in.swiggy.android.track.v4.data.criticalcomms.model.f fVar = criticalCommsWidgetView.f67865c;
                if (fVar != null && (eVar = fVar.f66461a) != null) {
                    str = eVar.f45173a;
                }
                if (Intrinsics.e(str, eVar2.f45173a)) {
                    ImageView imageView = (ImageView) view;
                    int width = imageView.getWidth();
                    int height = imageView.getHeight();
                    if (width > 0 && height > 0) {
                        eVar2.f45174c.a(eVar2.b.b(height, width, eVar2.f45173a), imageView, new in.swiggy.android.track.views.c(imageView, criticalCommsWidgetView, eVar2));
                        break;
                    }
                }
                break;
            case 5:
                view.removeOnLayoutChangeListener(this);
                int i11 = CriticalCommsWidgetView.f67863k;
                ((CriticalCommsWidgetView) obj2).e((in.swiggy.android.track.v4.data.criticalcomms.model.f) obj);
                break;
            case 6:
                CouponCardView couponCardView = (CouponCardView) obj;
                view.removeOnLayoutChangeListener(this);
                View view4 = (View) obj2;
                if (view4.isAttachedToWindow()) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view4, "translationX", -view4.getWidth(), ((FrameLayout) couponCardView.f80305a.f79266f).getWidth());
                    objectAnimatorOfFloat.setDuration(787L);
                    objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.741f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.275f, 1.0f));
                    objectAnimatorOfFloat.addListener(new com.google.android.material.transformation.c(view4));
                    objectAnimatorOfFloat.start();
                    couponCardView.f80308e = objectAnimatorOfFloat;
                }
                break;
            case 7:
                view.removeOnLayoutChangeListener(this);
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr);
                ImageView imageView2 = (ImageView) obj2;
                imageView2.getLocationOnScreen(iArr2);
                AppCompatImageView appCompatImageView = ((in.swiggy.dls.do_component_kit.databinding.b) obj).z;
                appCompatImageView.getClass();
                float width2 = appCompatImageView.getWidth() / 2.0f;
                appCompatImageView.setTranslationX((r.c(((imageView2.getWidth() / 2.0f) + iArr2[0]) - iArr[0], width2, view.getWidth() - width2) - appCompatImageView.getLeft()) - width2);
                break;
            default:
                in.swiggy.android.dls.imageloading.e eVar3 = (in.swiggy.android.dls.imageloading.e) obj2;
                view.removeOnLayoutChangeListener(this);
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    DineCashOfferItem dineCashOfferItem = (DineCashOfferItem) obj;
                    eVar3.f45174c.a(eVar3.b.b(view.getHeight(), -1, eVar3.f45173a), dineCashOfferItem.f83146f, dineCashOfferItem.f83148h);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ j(int i2, Object obj, Object obj2) {
        this.f22456a = i2;
        this.b = obj;
        this.f22457c = obj2;
    }
}
