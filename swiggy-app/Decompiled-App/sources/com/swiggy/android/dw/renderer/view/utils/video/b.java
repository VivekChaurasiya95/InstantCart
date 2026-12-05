package com.swiggy.android.dw.renderer.view.utils.video;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.e;
import com.appsflyer.internal.k;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonsui.ui.view.n;
import in.swiggy.android.dls.filterchip.dropdown.DropdownChip;
import in.swiggy.dls.im.componentkit.croutons.cart.gifting.GiftingCartCrouton;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25836a;
    public final /* synthetic */ View b;

    public /* synthetic */ b(View view, int i2) {
        this.f25836a = i2;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f25836a;
        View view = this.b;
        switch (i2) {
            case 0:
                view.setBackgroundColor(((Integer) k.f(valueAnimator)).intValue());
                break;
            case 1:
                view.getLayoutParams().height = ((Integer) k.f(valueAnimator)).intValue();
                view.requestLayout();
                break;
            case 2:
                view.getLayoutParams().height = ((Integer) k.f(valueAnimator)).intValue();
                view.requestLayout();
                break;
            case 3:
                valueAnimator.getClass();
                if (view != null) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    animatedValue.getClass();
                    view.setTranslationY(((Float) animatedValue).floatValue());
                }
                break;
            case 4:
                int iIntValue = ((Integer) k.f(valueAnimator)).intValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = iIntValue;
                view.setLayoutParams(layoutParams);
                break;
            case 5:
                view.setAlpha(((Float) k.f(valueAnimator)).floatValue());
                break;
            case 6:
                view.setTranslationY(((Float) k.f(valueAnimator)).floatValue());
                break;
            case 7:
                int i3 = DropdownChip.f45038k;
                valueAnimator.getClass();
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } else {
                    Object animatedValue2 = valueAnimator.getAnimatedValue();
                    animatedValue2.getClass();
                    layoutParams2.width = ((Integer) animatedValue2).intValue();
                    view.setLayoutParams(layoutParams2);
                }
                break;
            case 8:
                view.setAlpha(((Float) k.f(valueAnimator)).floatValue());
                break;
            case 9:
                view.getLayoutParams().width = ((Integer) k.f(valueAnimator)).intValue();
                view.requestLayout();
                break;
            case 10:
                int iIntValue2 = ((Integer) k.f(valueAnimator)).intValue();
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = iIntValue2;
                    view.setLayoutParams(marginLayoutParams);
                }
                break;
            case 11:
                in.swiggy.android.instamart_widgets.di.b.X(view, ((Integer) k.f(valueAnimator)).intValue());
                break;
            case 12:
                view.setBackgroundColor(((Integer) k.f(valueAnimator)).intValue());
                break;
            case 13:
                view.setBackgroundColor(((Integer) k.f(valueAnimator)).intValue());
                break;
            case 14:
                valueAnimator.getClass();
                int paddingLeft = view.getPaddingLeft();
                int paddingTop = view.getPaddingTop();
                int paddingRight = view.getPaddingRight();
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                animatedValue3.getClass();
                view.setPadding(paddingLeft, paddingTop, paddingRight, ((Integer) animatedValue3).intValue());
                break;
            case 15:
                valueAnimator.getClass();
                ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                if (layoutParams4 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } else {
                    Object animatedValue4 = valueAnimator.getAnimatedValue();
                    animatedValue4.getClass();
                    layoutParams4.height = ((Integer) animatedValue4).intValue();
                    Object animatedValue5 = valueAnimator.getAnimatedValue();
                    animatedValue5.getClass();
                    layoutParams4.width = ((Integer) animatedValue5).intValue();
                    view.setLayoutParams(layoutParams4);
                }
                break;
            case 16:
                view.setAlpha(((Float) k.f(valueAnimator)).floatValue());
                break;
            case 17:
                valueAnimator.getClass();
                ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
                if (layoutParams5 != null) {
                    Object animatedValue6 = valueAnimator.getAnimatedValue();
                    animatedValue6.getClass();
                    layoutParams5.width = ((Integer) animatedValue6).intValue();
                    view.setLayoutParams(layoutParams5);
                }
                break;
            case 18:
                valueAnimator.getClass();
                ViewGroup.LayoutParams layoutParams6 = view.getLayoutParams();
                if (layoutParams6 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } else {
                    Object animatedValue7 = valueAnimator.getAnimatedValue();
                    animatedValue7.getClass();
                    layoutParams6.height = ((Integer) animatedValue7).intValue();
                    view.setLayoutParams(layoutParams6);
                }
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                view.setTranslationY(((Float) k.f(valueAnimator)).floatValue());
                break;
            case 20:
                in.swiggy.android.instamart_widgets.di.b.X(view, ((Integer) k.f(valueAnimator)).intValue());
                break;
            case 21:
                int iIntValue3 = ((Integer) k.f(valueAnimator)).intValue();
                ViewGroup.LayoutParams layoutParams7 = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.topMargin = iIntValue3;
                }
                view.requestLayout();
                break;
            case 22:
                view.setAlpha(((Float) k.f(valueAnimator)).floatValue());
                break;
            case 23:
                view.getLayoutParams().width = ((Integer) k.f(valueAnimator)).intValue();
                view.requestLayout();
                break;
            case 24:
                float fFloatValue = ((Float) k.f(valueAnimator)).floatValue();
                Drawable background = view.getBackground();
                n nVar = background instanceof n ? (n) background : null;
                if (nVar != null) {
                    nVar.a(fFloatValue);
                }
                break;
            case 25:
                valueAnimator.getClass();
                if (!view.isAttachedToWindow()) {
                    valueAnimator.cancel();
                } else {
                    ViewGroup.LayoutParams layoutParams8 = view.getLayoutParams();
                    Object animatedValue8 = valueAnimator.getAnimatedValue();
                    animatedValue8.getClass();
                    layoutParams8.height = ((Integer) animatedValue8).intValue();
                    view.requestLayout();
                }
                break;
            case 26:
                view.setTranslationX(((Float) k.f(valueAnimator)).floatValue());
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                valueAnimator.getClass();
                Object animatedValue9 = valueAnimator.getAnimatedValue();
                Integer num = animatedValue9 instanceof Integer ? (Integer) animatedValue9 : null;
                ViewGroup.LayoutParams layoutParams9 = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams9 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams9 : null;
                if (num != null && marginLayoutParams3 != null) {
                    marginLayoutParams3.bottomMargin = num.intValue();
                }
                view.setLayoutParams(marginLayoutParams3);
                break;
            case 28:
                valueAnimator.getClass();
                Object animatedValue10 = valueAnimator.getAnimatedValue();
                Integer num2 = animatedValue10 instanceof Integer ? (Integer) animatedValue10 : null;
                ViewGroup.LayoutParams layoutParams10 = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams10 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams10 : null;
                if (num2 != null && marginLayoutParams4 != null) {
                    marginLayoutParams4.topMargin = num2.intValue();
                }
                view.setLayoutParams(marginLayoutParams4);
                break;
            default:
                int i4 = GiftingCartCrouton.f83533f;
                valueAnimator.getClass();
                ViewGroup.LayoutParams layoutParams11 = view.getLayoutParams();
                layoutParams11.getClass();
                e eVar = (e) layoutParams11;
                Object animatedValue11 = valueAnimator.getAnimatedValue();
                animatedValue11.getClass();
                eVar.setMarginStart(((Integer) animatedValue11).intValue());
                view.setLayoutParams(eVar);
                break;
        }
    }
}
