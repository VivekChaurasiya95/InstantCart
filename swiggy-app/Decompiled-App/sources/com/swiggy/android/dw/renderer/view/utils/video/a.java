package com.swiggy.android.dw.renderer.view.utils.video;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.AppCompatEditText;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity;
import in.swiggy.android.imOverlay.e;
import in.swiggy.android.mvvm.p;
import in.swiggy.android.mxn.k;
import in.swiggy.android.mxn.utils.f;
import in.swiggy.android.screenshotcapture.kit.c0;
import in.swiggy.dls.do_component_kit.dineout.rdp.ui.DineoutRestaurantHighlightWidgetV2;
import kotlin.collections.z;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25835a;
    public final /* synthetic */ View b;

    public /* synthetic */ a(View view, int i2) {
        this.f25835a = i2;
        this.b = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f25835a;
        int i3 = 3;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int i4 = 8;
        View view = this.b;
        switch (i2) {
            case 0:
                view.setVisibility(8);
                break;
            case 1:
                view.setVisibility(8);
                break;
            case 2:
                view.getClass();
                h.g(view.animate().scaleX(1.05f).scaleY(1.05f).setDuration(100L)).withEndAction(new a(view, i3)).withStartAction(new in.swiggy.android.bottombar.c(view, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0)).start();
                break;
            case 3:
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).setStartDelay(50L).setInterpolator(new DecelerateInterpolator()).start();
                break;
            case 4:
                in.swiggy.android.analytics.mixpanel.b.d(view, "xml");
                c0.b(view);
                break;
            case 5:
                if (view.getTag() == null) {
                    view.setTag(Integer.valueOf((int) view.getTranslationY()));
                }
                Object tag = view.getTag();
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                if (num != null) {
                    view.setTranslationY(num.intValue() + view.getResources().getDimensionPixelSize(g.dimen_40dp));
                    view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                break;
            case 6:
                in.swiggy.android.analytics.mixpanel.b.d(view, "xml");
                c0.b(view);
                break;
            case 7:
                view.animate().translationY(500.0f).setDuration(300L).start();
                break;
            case 8:
                AppCompatEditText appCompatEditText = (AppCompatEditText) view;
                Editable text = appCompatEditText.getText();
                appCompatEditText.setSelection(text != null ? text.length() : 0);
                break;
            case 9:
                view.setVisibility(8);
                break;
            case 10:
                int i5 = UserPhoneNumberConsentActivity.A;
                in.swiggy.android.analytics.mixpanel.b.d(view, "user_phone_consent");
                c0.b(view);
                break;
            case 11:
                if (view.isAttachedToWindow()) {
                    ViewParent parent = view.getParent();
                    View view2 = parent instanceof View ? (View) parent : null;
                    int width = view2 != null ? view2.getWidth() : 0;
                    view.measure(width > 0 ? View.MeasureSpec.makeMeasureSpec(width, Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    int measuredHeight = view.getMeasuredHeight();
                    if (measuredHeight <= 0) {
                        view.setVisibility(0);
                    } else {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        layoutParams.height = 0;
                        view.setLayoutParams(layoutParams);
                        view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        view.setVisibility(0);
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, measuredHeight);
                        valueAnimatorOfInt.setDuration(500L);
                        valueAnimatorOfInt.addUpdateListener(new in.swiggy.android.imOverlay.bindingadapters.a(view, 1, layoutParams));
                        valueAnimatorOfInt.addListener(new in.swiggy.android.imOverlay.bindingadapters.b(view, 0, layoutParams));
                        view.setTag(e.tag_mini_mxn_crouton_height_animator, valueAnimatorOfInt);
                        valueAnimatorOfInt.start();
                        view.animate().alpha(1.0f).setDuration(500L).start();
                    }
                    break;
                }
                break;
            case 12:
                view.setVisibility(8);
                view.setAlpha(1.0f);
                break;
            case 13:
                view.performHapticFeedback(1);
                break;
            case 14:
                view.setVisibility(0);
                break;
            case 15:
                view.setVisibility(0);
                p pVar = new p(i4);
                Object tag2 = view.getTag(f.f60106a);
                androidx.dynamicanimation.animation.h hVar = tag2 instanceof androidx.dynamicanimation.animation.h ? (androidx.dynamicanimation.animation.h) tag2 : null;
                if (hVar != null) {
                    hVar.c();
                }
                view.getViewTreeObserver().addOnPreDrawListener(new androidx.core.splashscreen.b(view, pVar));
                break;
            case 16:
                DlsTextView dlsTextView = (DlsTextView) view.findViewById(k.title);
                DlsTextView dlsTextView2 = (DlsTextView) view.findViewById(k.subtitle);
                if (dlsTextView != null && dlsTextView2 != null) {
                    int lineHeight = dlsTextView2.getLineHeight() + (dlsTextView.getLineHeight() * 2);
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    layoutParams2.height = lineHeight;
                    view.setLayoutParams(layoutParams2);
                    view.requestLayout();
                    break;
                }
                break;
            case 17:
                view.performAccessibilityAction(64, null);
                view.sendAccessibilityEvent(4);
                break;
            case 18:
                view.setVisibility(8);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                LinearGradient linearGradient = new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view.getHeight(), new int[]{Color.parseColor("#00151515"), Color.parseColor("#CC151515"), Color.parseColor("#151515"), Color.parseColor("#151515")}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.3f, 0.63f, 1.0f}, Shader.TileMode.CLAMP);
                float f2 = view.getResources().getDisplayMetrics().density * 16.0f;
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, f2, f2, f2}, null, null));
                shapeDrawable.getPaint().setShader(linearGradient);
                view.setBackground(shapeDrawable);
                break;
            case 20:
                view.setVisibility(8);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setAlpha(1.0f);
                break;
            case 21:
                view.setVisibility(8);
                view.setAlpha(1.0f);
                break;
            case 22:
                view.setVisibility(8);
                view.setAlpha(1.0f);
                view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                break;
            case 23:
                view.setVisibility(8);
                break;
            case 24:
                view.requestLayout();
                break;
            case 25:
                for (View view3 : z.c(view)) {
                    if (view3 != null) {
                        view3.setImportantForAccessibility(1);
                    }
                    if (view3 != null) {
                        view3.setFocusable(true);
                    }
                }
                break;
            case 26:
                view.requestFocus();
                view.sendAccessibilityEvent(8);
                break;
            default:
                int i6 = DineoutRestaurantHighlightWidgetV2.f82771c;
                view.setVisibility(8);
                break;
        }
    }
}
