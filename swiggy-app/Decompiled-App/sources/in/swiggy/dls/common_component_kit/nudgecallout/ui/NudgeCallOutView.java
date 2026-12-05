package in.swiggy.dls.common_component_kit.nudgecallout.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import com.facebook.appevents.iap.t;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.m;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsui.bindingadapters.p;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.dls.common_component_kit.e;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.CreativePositionInfo;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.FloatyWidgetPosition;
import in.swiggy.dls.common_component_kit.model.NudgeVariant;
import in.swiggy.dls.common_component_kit.model.g;
import in.swiggy.dls.common_component_kit.model.i;
import in.swiggy.dls.common_component_kit.model.k;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.common_component_kit.nudgecallout.ui.NudgeCallOutView;
import in.swiggy.dls.common_component_kit.ui.NudgeV2BackgroundImageView;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import in.swiggy.dls.common_component_kit.util.viewAnimationHelper.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u001c\u0010\u000fR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u000f¨\u0006!"}, d2 = {"Lin/swiggy/dls/common_component_kit/nudgecallout/ui/NudgeCallOutView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/common_component_kit/model/k;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/common_component_kit/model/k;", "model", "", "setDataModel", "(Lin/swiggy/dls/common_component_kit/model/k;)V", "", "embedded", "setEmbeddedInParent", "(Z)V", "setNudgeCallOutModel", "", "getMeasuredVerticalSpace", "()I", "", "Lin/swiggy/dls/common_component_kit/util/viewAnimationHelper/d;", "getAutoHideLinkedParents", "()Ljava/util/List;", "setBackgroundColorChevron", "value", "b", "Lin/swiggy/dls/common_component_kit/model/k;", "setModel", "common_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class NudgeCallOutView extends ConstraintLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f79723i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.databinding.c f79724a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public k model;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ValueAnimator f79725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f79726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f79727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f79728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f79729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mxn_common.helpers.b f79730h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NudgeCallOutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        in.swiggy.dls.common_component_kit.databinding.c cVar = (in.swiggy.dls.common_component_kit.databinding.c) h.d(LayoutInflater.from(context), e.dls_ck_nudge_call_out_widget, this, true, null);
        this.f79724a = cVar;
        setClipChildren(false);
        setClipToPadding(false);
        cVar.M.setClipChildren(false);
        cVar.M.setClipToPadding(false);
        this.f79730h = new in.swiggy.android.mxn_common.helpers.b(26);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0012, code lost:
    
        r5 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List<d> getAutoHideLinkedParents() {
        ArrayList arrayList = new ArrayList();
        Object parent = getParent();
        if (parent instanceof View) {
            View view = (View) parent;
            while (view != null && arrayList.size() < 3) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int i2 = layoutParams != null ? layoutParams.height : 0;
                int height = view.getHeight();
                Integer numValueOf = Integer.valueOf(height);
                if (height <= 0) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(i2);
                    if (i2 <= 0) {
                        numValueOf = null;
                    }
                }
                if (i2 > 0 && numValueOf != null) {
                    arrayList.add(new d(view, numValueOf.intValue()));
                }
                Object parent2 = view.getParent();
                view = parent2 instanceof View ? (View) parent2 : null;
            }
            return arrayList;
        }
    }

    private final int getMeasuredVerticalSpace() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int height = getHeight() + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0) + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
        if (height < 0) {
            return 0;
        }
        return height;
    }

    public static void l(final NudgeCallOutView nudgeCallOutView) {
        NudgeCallOutView nudgeCallOutView2;
        ValueAnimator valueAnimatorOfFloat = null;
        nudgeCallOutView.f79727e = null;
        if (!nudgeCallOutView.isAttachedToWindow() || nudgeCallOutView.f79729g) {
            return;
        }
        nudgeCallOutView.p();
        ValueAnimator valueAnimator = nudgeCallOutView.f79728f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        nudgeCallOutView.f79728f = null;
        nudgeCallOutView.f79729g = true;
        final int measuredVerticalSpace = nudgeCallOutView.getMeasuredVerticalSpace();
        final List<d> autoHideLinkedParents = nudgeCallOutView.getAutoHideLinkedParents();
        final float fT = t.t(12.0f, nudgeCallOutView.getContext());
        final ConstraintLayout constraintLayout = nudgeCallOutView.f79724a.M;
        constraintLayout.getClass();
        in.swiggy.android.widget_item_textbanner.c cVar = new in.swiggy.android.widget_item_textbanner.c(nudgeCallOutView, 5);
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        autoHideLinkedParents.getClass();
        int height = nudgeCallOutView.getHeight();
        Integer numValueOf = Integer.valueOf(height);
        if (height <= 0) {
            numValueOf = null;
        }
        final int iIntValue = numValueOf != null ? numValueOf.intValue() : nudgeCallOutView.getMeasuredHeight();
        if (measuredVerticalSpace <= 0 || iIntValue <= 0) {
            nudgeCallOutView2 = nudgeCallOutView;
        } else {
            constraintLayout.setAlpha(1.0f);
            constraintLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.dls.common_component_kit.util.viewAnimationHelper.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float fFloatValue = ((Float) com.appsflyer.internal.k.f(valueAnimator2)).floatValue();
                    float f2 = 1.0f - fFloatValue;
                    int iB = kotlin.math.c.b(iIntValue * f2);
                    int i2 = measuredVerticalSpace;
                    int iB2 = kotlin.math.c.b(i2 * f2);
                    NudgeCallOutView nudgeCallOutView3 = nudgeCallOutView;
                    ViewGroup.LayoutParams layoutParams = nudgeCallOutView3.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = iB;
                        nudgeCallOutView3.requestLayout();
                    }
                    com.payu.crashlogger.e.W(i2, iB2, autoHideLinkedParents);
                    View view = constraintLayout;
                    view.setAlpha(f2);
                    view.setTranslationY((-fT) * fFloatValue);
                }
            };
            nudgeCallOutView2 = nudgeCallOutView;
            valueAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
            valueAnimatorOfFloat.addListener(new in.swiggy.android.blpathways.tutorial.c(nudgeCallOutView2, autoHideLinkedParents, measuredVerticalSpace, cVar, 1));
            valueAnimatorOfFloat.start();
        }
        nudgeCallOutView2.f79728f = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat == null) {
            nudgeCallOutView2.setVisibility(8);
        }
    }

    public static void n(ShapeableImageView shapeableImageView, CornerRadius cornerRadius, Context context) {
        Float f2;
        Float f3;
        Float f4;
        Float f5;
        m mVar = new m();
        float fT = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        mVar.h((cornerRadius == null || (f5 = cornerRadius.f79598a) == null) ? 0.0f : t.t(f5.floatValue(), context));
        mVar.j((cornerRadius == null || (f4 = cornerRadius.b) == null) ? 0.0f : t.t(f4.floatValue(), context), 0);
        mVar.d((cornerRadius == null || (f3 = cornerRadius.f79599c) == null) ? 0.0f : t.t(f3.floatValue(), context));
        if (cornerRadius != null && (f2 = cornerRadius.f79600d) != null) {
            fT = t.t(f2.floatValue(), context);
        }
        mVar.f(fT);
        shapeableImageView.setShapeAppearanceModel(mVar.a());
    }

    public static boolean q(l lVar) {
        if (lVar != null) {
            return lVar.b < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || lVar.f79671a < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || lVar.f79672c < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || lVar.f79673d < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        return false;
    }

    private final void setBackgroundColorChevron(k model) {
        String str = model != null ? model.q : null;
        in.swiggy.dls.common_component_kit.databinding.c cVar = this.f79724a;
        if (str == null || str.length() <= 0) {
            cVar.x.setImageTintList(ColorStateList.valueOf(DoCkViewUtilsKt.safeParseColor$default("#D6FDEE", 0, 1, null)));
            return;
        }
        AppCompatImageView appCompatImageView = cVar.x;
        Context context = getContext();
        context.getClass();
        appCompatImageView.setImageTintList(ColorStateList.valueOf(in.swiggy.android.dlsutils.a.d(context, str, 0, null)));
    }

    private final void setModel(k kVar) {
        this.model = kVar;
        if (kVar != null) {
            w(kVar);
        }
    }

    public static int u(NudgeCallOutView nudgeCallOutView, String str) {
        Context context = nudgeCallOutView.getContext();
        context.getClass();
        return in.swiggy.android.dlsutils.a.d(context, str, -1, null);
    }

    public final void m() {
        setClipChildren(false);
        setClipToPadding(false);
        in.swiggy.dls.common_component_kit.databinding.c cVar = this.f79724a;
        cVar.M.setClipChildren(false);
        cVar.M.setClipToPadding(false);
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        for (int i2 = 0; viewGroup != null && i2 < 6; i2++) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewParent parent2 = viewGroup.getParent();
            viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        }
    }

    public final void o() {
        in.swiggy.dls.common_component_kit.databinding.c cVar = this.f79724a;
        cVar.C.f();
        DLSLottieAnimationView dLSLottieAnimationView = cVar.C;
        dLSLottieAnimationView.getClass();
        DoCkViewUtilsKt.gone$default(dLSLottieAnimationView, false, 1, null);
        cVar.A.f();
        DLSLottieAnimationView dLSLottieAnimationView2 = cVar.A;
        dLSLottieAnimationView2.getClass();
        DoCkViewUtilsKt.gone$default(dLSLottieAnimationView2, false, 1, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        k kVar = this.model;
        k kVar2 = null;
        if (q(kVar != null ? kVar.w : null)) {
            m();
        }
        k kVar3 = this.model;
        if (kVar3 != null) {
            if (kVar3.v == NudgeVariant.NUDGE_CALLOUT_VARIANT_V2 && !this.f79729g) {
                kVar2 = kVar3;
            }
            if (kVar2 != null) {
                w(kVar2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        p();
        a aVar = this.f79727e;
        if (aVar != null) {
            removeCallbacks(aVar);
        }
        this.f79727e = null;
        ValueAnimator valueAnimator = this.f79728f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f79728f = null;
        o();
    }

    public final void p() {
        a aVar = this.f79726d;
        if (aVar != null) {
            removeCallbacks(aVar);
        }
        this.f79726d = null;
        ValueAnimator valueAnimator = this.f79725c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f79725c = null;
    }

    public final void r(float f2, ImageView imageView) {
        DoTextInfoV2 doTextInfoV2;
        k kVar = this.model;
        String str = (kVar == null || (doTextInfoV2 = kVar.z) == null) ? null : doTextInfoV2.f79601a;
        if (!(str == null || StringsKt.T(str))) {
            f2 += 20.0f;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        } else {
            layoutParams.height = kotlin.math.c.b(t.t(f2, getContext()));
            imageView.setLayoutParams(layoutParams);
        }
    }

    public final void s(in.swiggy.android.dls.imageloading.e eVar, g gVar, ImageView imageView, boolean z) {
        DoTextInfoV2 doTextInfoV2;
        String str = eVar != null ? eVar.f45173a : null;
        int iB = gVar.b;
        int i2 = gVar.f79647a;
        if (z) {
            i2 = 0;
        }
        if (str == null || !(!StringsKt.T(str))) {
            if (z) {
                return;
            }
            DoCkViewUtilsKt.gone$default(imageView, false, 1, null);
            return;
        }
        String strB = eVar.b.b(z ? -1 : iB, z ? -1 : i2, eVar.f45173a);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        if (z) {
            k kVar = this.model;
            String str2 = (kVar == null || (doTextInfoV2 = kVar.z) == null) ? null : doTextInfoV2.f79601a;
            if (!(str2 == null || StringsKt.T(str2))) {
                iB += kotlin.math.c.b(t.t(20.0f, getContext()));
            }
        }
        layoutParams.height = iB;
        layoutParams.width = i2;
        imageView.setLayoutParams(layoutParams);
        in.swiggy.android.dls.imageloading.g gVar2 = eVar.f45174c;
        if (z) {
            gVar2.a(strB, imageView, new com.google.net.cronet.okhttptransport.b(this, imageView));
        } else {
            gVar2.a(strB, imageView, this.f79730h);
        }
        DoCkViewUtilsKt.visible$default(imageView, false, 1, null);
    }

    public void setDataModel(@NotNull k model) {
        model.getClass();
        setModel(model);
        w(model);
    }

    public final void setEmbeddedInParent(boolean embedded) {
        if (embedded) {
            in.swiggy.dls.common_component_kit.databinding.c cVar = this.f79724a;
            cVar.K.setStrokeWidth(0);
            cVar.K.setStrokeColor((ColorStateList) null);
            View view = cVar.O;
            view.getClass();
            DoCkViewUtilsKt.gone$default(view, false, 1, null);
            MaterialCardView materialCardView = cVar.K;
            materialCardView.getClass();
            ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = 0;
            eVar.x = 0;
            materialCardView.setLayoutParams(eVar);
            FrameLayout frameLayout = cVar.J;
            frameLayout.getClass();
            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            frameLayout.setLayoutParams(marginLayoutParams);
            NudgeV2BackgroundImageView nudgeV2BackgroundImageView = cVar.w;
            nudgeV2BackgroundImageView.getClass();
            r(42.0f, nudgeV2BackgroundImageView);
        }
    }

    public final void setNudgeCallOutModel(k model) {
        if (Intrinsics.e(this.model, model)) {
            return;
        }
        setModel(model);
    }

    public final void t() {
        ValueAnimator valueAnimator = this.f79725c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        in.swiggy.dls.common_component_kit.databinding.c cVar = this.f79724a;
        FrameLayout frameLayout = cVar.J;
        frameLayout.getClass();
        ConstraintLayout constraintLayout = cVar.M;
        constraintLayout.getClass();
        a0 a0Var = new a0(this, 26);
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        if (frameLayout.isAttachedToWindow()) {
            in.swiggy.dls.common_component_kit.util.viewAnimationHelper.c cVar2 = new in.swiggy.dls.common_component_kit.util.viewAnimationHelper.c(frameLayout, constraintLayout, decelerateInterpolator, a0Var);
            frameLayout.addOnAttachStateChangeListener(new p(4, frameLayout, cVar2));
            frameLayout.getViewTreeObserver().addOnPreDrawListener(cVar2);
        }
    }

    public final void v(FloatyWidgetPosition floatyWidgetPosition, ImageView imageView, ImageView imageView2, in.swiggy.android.dls.imageloading.e eVar, g gVar) {
        String str;
        if (eVar == null || (str = eVar.f45173a) == null || !(!StringsKt.T(str))) {
            DoCkViewUtilsKt.gone$default(imageView, false, 1, null);
            DoCkViewUtilsKt.gone$default(imageView2, false, 1, null);
            return;
        }
        if (floatyWidgetPosition == FloatyWidgetPosition.RIGHT) {
            DoCkViewUtilsKt.gone$default(imageView, false, 1, null);
            imageView = imageView2;
        } else {
            DoCkViewUtilsKt.gone$default(imageView2, false, 1, null);
        }
        s(eVar, gVar, imageView, false);
    }

    /* JADX WARN: Code duplicated, block: B:238:0x050e  */
    /* JADX WARN: Code duplicated, block: B:249:0x055e  */
    /* JADX WARN: Code duplicated, block: B:24:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:253:0x0568  */
    /* JADX WARN: Code duplicated, block: B:285:0x0652  */
    /* JADX WARN: Code duplicated, block: B:298:0x068c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:299:0x068e  */
    /* JADX WARN: Code duplicated, block: B:300:0x069e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0113  */
    /* JADX WARN: Code duplicated, block: B:40:0x013d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0168  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v112 */
    /* JADX WARN: Type inference failed for: r1v113 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [android.graphics.drawable.Drawable, android.view.View$OnClickListener, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v46, types: [in.swiggy.dls.common_component_kit.nudgecallout.ui.a, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r1v84 */
    /* JADX WARN: Type inference failed for: r35v0, types: [android.view.View, in.swiggy.dls.common_component_kit.nudgecallout.ui.NudgeCallOutView] */
    /* JADX WARN: Type inference failed for: r3v41, types: [in.swiggy.dls.common_component_kit.nudgecallout.ui.a, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View, in.swiggy.android.dls.textview.DlsTextView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11, types: [int] */
    /* JADX WARN: Type inference failed for: r5v37, types: [android.view.View, in.swiggy.android.dls.textview.DlsTextView] */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.view.View, in.swiggy.android.dls.textview.DlsTextView] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void w(final k kVar) {
        float fApplyDimension;
        float fApplyDimension2;
        float fApplyDimension3;
        boolean z;
        float fApplyDimension4;
        ?? r5;
        int iB;
        float f2;
        ?? r1;
        boolean z2;
        int i2;
        boolean z3;
        final int i3;
        ?? r2;
        int i4;
        NudgeV2BackgroundImageView nudgeV2BackgroundImageView;
        boolean z4;
        int iU;
        int i5;
        int iU2;
        String str;
        View.OnClickListener onClickListener;
        View.OnClickListener onClickListener2;
        Pair pair;
        this.f79729g = false;
        setVisibility(0);
        setAlpha(1.0f);
        setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        in.swiggy.dls.common_component_kit.databinding.c cVar = this.f79724a;
        ConstraintLayout constraintLayout = cVar.M;
        FrameLayout frameLayout = cVar.J;
        View view = cVar.f10142e;
        NudgeV2BackgroundImageView nudgeV2BackgroundImageView2 = cVar.w;
        LinearLayout linearLayout = cVar.I;
        AppCompatImageView appCompatImageView = cVar.z;
        AppCompatImageView appCompatImageView2 = cVar.B;
        AppCompatImageView appCompatImageView3 = cVar.x;
        ?? r6 = cVar.L;
        DlsTextView dlsTextView = cVar.F;
        LinearLayout linearLayout2 = cVar.H;
        DlsTextView dlsTextView2 = cVar.y;
        DlsTextView dlsTextView3 = cVar.G;
        MaterialCardView materialCardView = cVar.K;
        constraintLayout.setAlpha(1.0f);
        cVar.M.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null && layoutParams.height == 0) {
            layoutParams.height = -2;
            setLayoutParams(layoutParams);
        }
        in.swiggy.dls.common_component_kit.model.c cVar2 = kVar.n;
        g gVar = kVar.f79665h;
        String str2 = kVar.A;
        DoTextInfoV2 doTextInfoV2 = kVar.z;
        Boolean bool = kVar.f79663f;
        CornerRadius cornerRadius = kVar.f79670m;
        in.swiggy.dls.common_component_kit.model.c cVar3 = kVar.o;
        String str3 = cVar3.b;
        NudgeVariant nudgeVariant = kVar.v;
        final String str4 = cVar2.f79612a;
        if (str4 == null || StringsKt.T(str4)) {
            setOnClickListener(null);
        } else {
            final int i6 = 0;
            setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.common_component_kit.nudgecallout.ui.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i7 = i6;
                    String str5 = str4;
                    k kVar2 = kVar;
                    switch (i7) {
                        case 0:
                            int i8 = NudgeCallOutView.f79723i;
                            kVar2.u.invoke(str5);
                            break;
                        default:
                            int i9 = NudgeCallOutView.f79723i;
                            kVar2.u.invoke(str5);
                            break;
                    }
                }
            });
        }
        NudgeVariant nudgeVariant2 = NudgeVariant.NUDGE_CALLOUT_VARIANT_V2;
        if (nudgeVariant == nudgeVariant2) {
            m mVar = new m();
            mVar.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            mVar.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0);
            mVar.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            mVar.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            materialCardView.setShapeAppearanceModel(mVar.a());
            materialCardView.setClipToOutline(true);
            r5 = 1;
            nudgeVariant = nudgeVariant;
        } else {
            m mVar2 = new m();
            Float f3 = cornerRadius.f79599c;
            if (f3 == null) {
                fApplyDimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                if (f3.floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f3 = null;
                }
                if (f3 != null) {
                    float fFloatValue = f3.floatValue();
                    Resources resources = getResources();
                    resources.getClass();
                    fApplyDimension = TypedValue.applyDimension(1, fFloatValue, resources.getDisplayMetrics());
                } else {
                    fApplyDimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            }
            mVar2.d(fApplyDimension);
            Float f4 = cornerRadius.f79600d;
            if (f4 == null) {
                fApplyDimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                if (f4.floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f4 = null;
                }
                if (f4 != null) {
                    float fFloatValue2 = f4.floatValue();
                    Resources resources2 = getResources();
                    resources2.getClass();
                    fApplyDimension2 = TypedValue.applyDimension(1, fFloatValue2, resources2.getDisplayMetrics());
                } else {
                    fApplyDimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            }
            mVar2.f(fApplyDimension2);
            Float f5 = cornerRadius.f79598a;
            if (f5 == null) {
                fApplyDimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                if (f5.floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f5 = null;
                }
                if (f5 != null) {
                    float fFloatValue3 = f5.floatValue();
                    Resources resources3 = getResources();
                    resources3.getClass();
                    fApplyDimension3 = TypedValue.applyDimension(1, fFloatValue3, resources3.getDisplayMetrics());
                } else {
                    fApplyDimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            }
            mVar2.h(fApplyDimension3);
            Float f6 = cornerRadius.b;
            if (f6 == null) {
                z = true;
                fApplyDimension4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                if (f6.floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f6 = null;
                }
                if (f6 != null) {
                    float fFloatValue4 = f6.floatValue();
                    Resources resources4 = getResources();
                    resources4.getClass();
                    z = true;
                    fApplyDimension4 = TypedValue.applyDimension(1, fFloatValue4, resources4.getDisplayMetrics());
                } else {
                    z = true;
                    fApplyDimension4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            }
            mVar2.j(fApplyDimension4, 0);
            materialCardView.setShapeAppearanceModel(mVar2.a());
            materialCardView.setClipToOutline(z);
            r5 = z;
        }
        Boolean bool2 = kVar.p;
        Boolean bool3 = Boolean.TRUE;
        boolean zE = Intrinsics.e(bool2, bool3);
        View view2 = cVar.N;
        if (zE) {
            view2.getClass();
            DoCkViewUtilsKt.visible$default(view2, false, r5, null);
        } else {
            view2.getClass();
            DoCkViewUtilsKt.gone$default(view2, false, r5, null);
        }
        setBackgroundColorChevron(kVar);
        l lVar = kVar.w;
        boolean zQ = q(lVar);
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (lVar != null) {
            float f7 = lVar.b;
            if (zQ && kVar.y) {
                f7 *= 2.0f;
            }
            iB = kotlin.math.c.b(t.t(f7, getContext()));
        } else {
            iB = 0;
        }
        marginLayoutParams.topMargin = iB;
        marginLayoutParams.leftMargin = lVar != null ? kotlin.math.c.b(t.t(lVar.f79671a, getContext())) : 0;
        marginLayoutParams.rightMargin = lVar != null ? kotlin.math.c.b(t.t(lVar.f79672c, getContext())) : 0;
        marginLayoutParams.bottomMargin = lVar != null ? kotlin.math.c.b(t.t(lVar.f79673d, getContext())) : 0;
        setLayoutParams(marginLayoutParams);
        if (zQ) {
            m();
        }
        if (bool.equals(bool3)) {
            appCompatImageView3.getClass();
            DoCkViewUtilsKt.visible$default(appCompatImageView3, false, 1, null);
            CreativePositionInfo creativePositionInfo = kVar.t;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            int i7 = creativePositionInfo == null ? -1 : c.f79734a[creativePositionInfo.ordinal()];
            if (i7 == 1 || i7 == 2) {
                pair = new Pair(Float.valueOf(0.25f), fValueOf);
            } else {
                pair = i7 != 3 ? new Pair(Float.valueOf(1.0f), fValueOf) : new Pair(Float.valueOf(0.5f), fValueOf);
            }
            float fFloatValue5 = ((Number) pair.f87263a).floatValue();
            float fFloatValue6 = ((Number) pair.b).floatValue();
            appCompatImageView3.getClass();
            ViewGroup.LayoutParams layoutParams3 = appCompatImageView3.getLayoutParams();
            if (layoutParams3 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams3;
            eVar.E = fFloatValue5;
            eVar.F = fFloatValue6;
            appCompatImageView3.setLayoutParams(eVar);
        } else {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            appCompatImageView3.getClass();
            DoCkViewUtilsKt.gone$default(appCompatImageView3, false, 1, null);
        }
        DoTextInfoV2 doTextInfoV3 = kVar.f79659a;
        String str5 = doTextInfoV3.f79601a;
        DoTextInfoV2 doTextInfoV4 = kVar.b;
        if (str5 == null || StringsKt.T(str5)) {
            dlsTextView3.getClass();
            DoCkViewUtilsKt.gone$default(dlsTextView3, false, 1, null);
        } else {
            dlsTextView3.getClass();
            DoCkViewUtilsKt.setDoTextInfoV2(dlsTextView3, doTextInfoV3);
            dlsTextView3.getClass();
            DoCkViewUtilsKt.visible$default(dlsTextView3, false, 1, null);
        }
        String str6 = doTextInfoV2 != null ? doTextInfoV2.f79601a : null;
        if (str6 == null || StringsKt.T(str6)) {
            dlsTextView2.getClass();
            DoCkViewUtilsKt.gone$default(dlsTextView2, false, 1, null);
        } else {
            dlsTextView2.getClass();
            DoCkViewUtilsKt.setDoTextInfoV2(dlsTextView2, doTextInfoV2);
            dlsTextView2.getClass();
            DoCkViewUtilsKt.visible$default(dlsTextView2, false, 1, null);
        }
        boolean z5 = str5 == null || StringsKt.T(str5);
        String str7 = doTextInfoV2 != null ? doTextInfoV2.f79601a : null;
        boolean z6 = str7 == null || StringsKt.T(str7);
        if (z5 && z6) {
            linearLayout2.getClass();
            r1 = 0;
            z2 = false;
            i2 = 1;
            DoCkViewUtilsKt.gone$default(linearLayout2, false, 1, null);
        } else {
            r1 = 0;
            z2 = false;
            i2 = 1;
            linearLayout2.getClass();
            DoCkViewUtilsKt.visible$default(linearLayout2, false, 1, null);
        }
        String str8 = doTextInfoV4.f79601a;
        if (str8 == null || StringsKt.T(str8)) {
            dlsTextView.getClass();
            DoCkViewUtilsKt.gone$default(dlsTextView, z2, i2, r1);
        } else {
            dlsTextView.getClass();
            DoCkViewUtilsKt.setDoTextInfoV2(dlsTextView, doTextInfoV4);
            dlsTextView.getClass();
            DoCkViewUtilsKt.visible$default(dlsTextView, z2, i2, r1);
        }
        if (str3 == null || StringsKt.T(str3)) {
            z3 = false;
            i3 = 1;
            r6.setOnClickListener(r1);
            cVar.L.setBackground(r1);
            r6.getClass();
            DoCkViewUtilsKt.gone$default(r6, false, 1, r1);
            r2 = r1;
        } else {
            r6.getClass();
            DoCkViewUtilsKt.setDoTextInfoV2(r6, kVar.B);
            TextColor textColor = kVar.C;
            cVar.L.setBackground(r1);
            if (textColor != null) {
                Resources.Theme theme = getContext().getTheme();
                theme.getClass();
                int iN = in.swiggy.android.feature.logout.a.N(theme, textColor.getColorAttr());
                if (iN != 0) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(getContext().getColor(iN));
                    gradientDrawable.setCornerRadius(getResources().getDimension(in.swiggy.dls.common_component_kit.b.dls_ck_dimen_8dp));
                    r6.setBackground(gradientDrawable);
                }
            }
            final String str9 = cVar3.f79612a;
            if (str9 != null) {
                if (StringsKt.T(str9)) {
                    onClickListener = null;
                    i3 = 1;
                } else {
                    i3 = 1;
                    r6.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.common_component_kit.nudgecallout.ui.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            int i8 = i3;
                            String str10 = str9;
                            k kVar2 = kVar;
                            switch (i8) {
                                case 0:
                                    int i9 = NudgeCallOutView.f79723i;
                                    kVar2.u.invoke(str10);
                                    break;
                                default:
                                    int i10 = NudgeCallOutView.f79723i;
                                    kVar2.u.invoke(str10);
                                    break;
                            }
                        }
                    });
                    onClickListener2 = null;
                }
                r6.getClass();
                z3 = false;
                DoCkViewUtilsKt.visible$default(r6, false, i3, onClickListener2);
                r2 = onClickListener2;
            } else {
                i3 = 1;
                onClickListener = null;
            }
            r6.setOnClickListener(onClickListener);
            onClickListener2 = onClickListener;
            r6.getClass();
            z3 = false;
            DoCkViewUtilsKt.visible$default(r6, false, i3, onClickListener2);
            r2 = onClickListener2;
        }
        if (str2 == null || StringsKt.T(str2)) {
            o();
            FloatyWidgetPosition floatyWidgetPosition = kVar.r;
            appCompatImageView2.getClass();
            appCompatImageView.getClass();
            i4 = -1;
            v(floatyWidgetPosition, appCompatImageView2, appCompatImageView, kVar.f79660c, gVar);
        } else {
            DLSLottieAnimationView dLSLottieAnimationView = cVar.C;
            DLSLottieAnimationView dLSLottieAnimationView2 = cVar.A;
            appCompatImageView2.getClass();
            DoCkViewUtilsKt.gone$default(appCompatImageView2, z3, i3, r2);
            appCompatImageView.getClass();
            DoCkViewUtilsKt.gone$default(appCompatImageView, z3, i3, r2);
            boolean z7 = kVar.r == FloatyWidgetPosition.RIGHT;
            DLSLottieAnimationView dLSLottieAnimationView3 = z7 ? dLSLottieAnimationView2 : dLSLottieAnimationView;
            dLSLottieAnimationView3.getClass();
            if (!z7) {
                dLSLottieAnimationView = dLSLottieAnimationView2;
            }
            dLSLottieAnimationView.getClass();
            dLSLottieAnimationView.f();
            DoCkViewUtilsKt.gone$default(dLSLottieAnimationView, false, 1, null);
            int i8 = gVar.b;
            Integer numValueOf = i8 > 0 ? Integer.valueOf(i8) : null;
            int iIntValue = numValueOf != null ? numValueOf.intValue() : dLSLottieAnimationView3.getLayoutParams().height;
            int i9 = gVar.f79647a;
            Integer numValueOf2 = Integer.valueOf(i9);
            if (i9 <= 0) {
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : dLSLottieAnimationView3.getLayoutParams().width;
            ViewGroup.LayoutParams layoutParams4 = dLSLottieAnimationView3.getLayoutParams();
            if (layoutParams4 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            layoutParams4.height = iIntValue;
            layoutParams4.width = iIntValue2;
            dLSLottieAnimationView3.setLayoutParams(layoutParams4);
            DoCkViewUtilsKt.visible$default(dLSLottieAnimationView3, false, 1, null);
            dLSLottieAnimationView3.setAnimationFromUrl(str2);
            dLSLottieAnimationView3.j();
            i4 = -1;
        }
        FloatyWidgetPosition floatyWidgetPosition2 = kVar.s;
        AppCompatImageView appCompatImageView4 = cVar.E;
        appCompatImageView4.getClass();
        AppCompatImageView appCompatImageView5 = cVar.D;
        appCompatImageView5.getClass();
        v(floatyWidgetPosition2, appCompatImageView4, appCompatImageView5, kVar.f79661d, kVar.f79666i);
        boolean z8 = str3 == null || StringsKt.T(str3);
        linearLayout.setGravity(!z8 ? 8388627 : 17);
        linearLayout2.getClass();
        ViewGroup.LayoutParams layoutParams5 = linearLayout2.getLayoutParams();
        if (layoutParams5 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            return;
        }
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams6.width = !z8 ? 0 : -2;
        layoutParams6.weight = !z8 ? 1.0f : f2;
        linearLayout2.setLayoutParams(layoutParams6);
        int iB2 = !z8 ? kotlin.math.c.b(t.t(12.0f, getContext())) : 0;
        int iB3 = !z8 ? kotlin.math.c.b(t.t(8.0f, getContext())) : 0;
        linearLayout.setPadding(iB3, iB2, iB3, iB2);
        ViewGroup.LayoutParams layoutParams7 = linearLayout.getLayoutParams();
        androidx.constraintlayout.widget.e eVar2 = layoutParams7 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams7 : null;
        if (eVar2 == null) {
            nudgeV2BackgroundImageView = nudgeV2BackgroundImageView2;
        } else {
            ViewGroup.LayoutParams layoutParams8 = nudgeV2BackgroundImageView2.getLayoutParams();
            androidx.constraintlayout.widget.e eVar3 = layoutParams8 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams8 : null;
            if (eVar3 == null) {
                nudgeV2BackgroundImageView = nudgeV2BackgroundImageView2;
            } else {
                eVar2.f9453i = nudgeV2BackgroundImageView2.getId();
                eVar2.f9456l = nudgeV2BackgroundImageView2.getId();
                eVar2.t = nudgeV2BackgroundImageView2.getId();
                eVar2.v = nudgeV2BackgroundImageView2.getId();
                eVar3.f9453i = 0;
                eVar3.f9456l = i4;
                eVar3.t = 0;
                eVar3.v = 0;
                linearLayout.setLayoutParams(eVar2);
                nudgeV2BackgroundImageView = nudgeV2BackgroundImageView2;
                nudgeV2BackgroundImageView.setLayoutParams(eVar3);
            }
        }
        g gVar2 = kVar.f79664g;
        int i10 = gVar2.b;
        in.swiggy.android.dls.imageloading.e eVar4 = kVar.f79662e;
        Integer num = kVar.D;
        String str10 = kVar.f79669l;
        String str11 = kVar.f79667j;
        if (nudgeVariant == nudgeVariant2) {
            nudgeV2BackgroundImageView.getClass();
            r(80.0f, nudgeV2BackgroundImageView);
            if (str11 != null) {
                if (StringsKt.T(str11)) {
                    str11 = null;
                }
                if (str11 == null) {
                    if (str10 != null) {
                        str11 = null;
                    } else {
                        str11 = null;
                    }
                }
            } else if (str10 != null || StringsKt.T(str10)) {
                str11 = null;
            } else {
                str11 = str10;
            }
            if (num != null) {
                int iIntValue3 = num.intValue();
                Context context = getContext();
                context.getClass();
                iU2 = in.swiggy.android.feature.logout.a.g0(context, iIntValue3);
            } else {
                iU2 = u(this, str11);
            }
            nudgeV2BackgroundImageView.setBackground(null);
            nudgeV2BackgroundImageView.setImageTintList(null);
            nudgeV2BackgroundImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            nudgeV2BackgroundImageView.setImageDrawable(null);
            nudgeV2BackgroundImageView.f(iU2, true);
            n(nudgeV2BackgroundImageView, null, view.getContext());
            materialCardView.setCardBackgroundColor(0);
            if (eVar4 != null && (str = eVar4.f45173a) != null && (!StringsKt.T(str))) {
                eVar4.f45174c.a(eVar4.b.b(i10, gVar2.f79647a, str), nudgeV2BackgroundImageView, this.f79730h);
            }
        } else {
            nudgeV2BackgroundImageView.getClass();
            nudgeV2BackgroundImageView.f(0, false);
            materialCardView.setCardBackgroundColor((ColorStateList) null);
            nudgeV2BackgroundImageView.setBackground(null);
            nudgeV2BackgroundImageView.setImageDrawable(null);
            nudgeV2BackgroundImageView.setImageTintList(null);
            nudgeV2BackgroundImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            if (bool.equals(bool3)) {
                Integer numValueOf3 = Integer.valueOf(i10);
                if (i10 <= 0) {
                    numValueOf3 = null;
                }
                r(numValueOf3 != null ? numValueOf3.intValue() : 46.0f, nudgeV2BackgroundImageView);
                z4 = true;
            } else {
                r(44.0f, nudgeV2BackgroundImageView);
                materialCardView.setStrokeWidth(kotlin.math.c.b(t.t(3.0f, getContext())));
                Context context2 = getContext();
                context2.getClass();
                materialCardView.setStrokeColor(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context2, f.colorBackgroundPrimary)));
                View view3 = cVar.O;
                view3.getClass();
                z4 = true;
                DoCkViewUtilsKt.visible$default(view3, false, 1, null);
            }
            i iVar = kVar.f79668k;
            String str12 = iVar.b;
            String str13 = iVar.f79650a;
            if (eVar4 != null) {
                boolean z9 = z4;
                String str14 = eVar4.f45173a;
                if (str14 != null && (!StringsKt.T(str14)) == z9) {
                    if (str10 != null) {
                        int iU3 = u(this, str10);
                        materialCardView.setCardBackgroundColor(iU3);
                        nudgeV2BackgroundImageView.setBackgroundColor(iU3);
                    }
                    s(eVar4, gVar2, nudgeV2BackgroundImageView, z9);
                } else if (num == null || !(str11 == null || StringsKt.T(str11))) {
                    if (num != null) {
                        int iIntValue4 = num.intValue();
                        Context context3 = getContext();
                        context3.getClass();
                        iU = in.swiggy.android.feature.logout.a.g0(context3, iIntValue4);
                    } else {
                        iU = u(this, str11);
                    }
                    materialCardView.setCardBackgroundColor(iU);
                    nudgeV2BackgroundImageView.setBackgroundColor(iU);
                } else if (str13 != null && !StringsKt.T(str13) && !StringsKt.T(str12)) {
                    nudgeV2BackgroundImageView.setBackground(new GradientDrawable(iVar.f79651c, new int[]{u(this, str13), u(this, str12)}));
                } else if (str10 != null) {
                    nudgeV2BackgroundImageView.setBackgroundColor(u(this, str10));
                }
            } else if (num == null) {
                if (num != null) {
                    int iIntValue5 = num.intValue();
                    Context context4 = getContext();
                    context4.getClass();
                    iU = in.swiggy.android.feature.logout.a.g0(context4, iIntValue5);
                } else {
                    iU = u(this, str11);
                }
                materialCardView.setCardBackgroundColor(iU);
                nudgeV2BackgroundImageView.setBackgroundColor(iU);
            } else {
                if (num != null) {
                    int iIntValue6 = num.intValue();
                    Context context5 = getContext();
                    context5.getClass();
                    iU = in.swiggy.android.feature.logout.a.g0(context5, iIntValue6);
                } else {
                    iU = u(this, str11);
                }
                materialCardView.setCardBackgroundColor(iU);
                nudgeV2BackgroundImageView.setBackgroundColor(iU);
            }
            n(nudgeV2BackgroundImageView, cornerRadius, view.getContext());
        }
        String str15 = doTextInfoV2 != null ? doTextInfoV2.f79601a : null;
        if ((str15 != null && !StringsKt.T(str15)) || (str3 != null && !StringsKt.T(str3))) {
            final int i11 = 2;
            linearLayout.post(new Runnable(this) { // from class: in.swiggy.dls.common_component_kit.nudgecallout.ui.a
                public final /* synthetic */ NudgeCallOutView b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i12 = i11;
                    NudgeCallOutView nudgeCallOutView = this.b;
                    switch (i12) {
                        case 0:
                            NudgeCallOutView.l(nudgeCallOutView);
                            break;
                        case 1:
                            int i13 = NudgeCallOutView.f79723i;
                            if (nudgeCallOutView.isAttachedToWindow()) {
                                try {
                                    nudgeCallOutView.t();
                                } catch (Throwable unused) {
                                    return;
                                }
                                break;
                            }
                            break;
                        default:
                            int i14 = NudgeCallOutView.f79723i;
                            boolean zIsAttachedToWindow = nudgeCallOutView.isAttachedToWindow();
                            in.swiggy.dls.common_component_kit.databinding.c cVar4 = nudgeCallOutView.f79724a;
                            if (zIsAttachedToWindow) {
                                LinearLayout linearLayout3 = cVar4.I;
                                NudgeV2BackgroundImageView nudgeV2BackgroundImageView3 = cVar4.w;
                                int height = linearLayout3.getHeight();
                                if (height > nudgeV2BackgroundImageView3.getHeight() && height > 0) {
                                    ViewGroup.LayoutParams layoutParams9 = nudgeV2BackgroundImageView3.getLayoutParams();
                                    if (layoutParams9 == null) {
                                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                    } else {
                                        layoutParams9.height = height;
                                        nudgeV2BackgroundImageView3.setLayoutParams(layoutParams9);
                                    }
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        if (nudgeVariant == nudgeVariant2) {
            p();
            final int i12 = 1;
            ?? r3 = new Runnable(this) { // from class: in.swiggy.dls.common_component_kit.nudgecallout.ui.a
                public final /* synthetic */ NudgeCallOutView b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i13 = i12;
                    NudgeCallOutView nudgeCallOutView = this.b;
                    switch (i13) {
                        case 0:
                            NudgeCallOutView.l(nudgeCallOutView);
                            break;
                        case 1:
                            int i14 = NudgeCallOutView.f79723i;
                            if (nudgeCallOutView.isAttachedToWindow()) {
                                try {
                                    nudgeCallOutView.t();
                                } catch (Throwable unused) {
                                    return;
                                }
                                break;
                            }
                            break;
                        default:
                            int i15 = NudgeCallOutView.f79723i;
                            boolean zIsAttachedToWindow = nudgeCallOutView.isAttachedToWindow();
                            in.swiggy.dls.common_component_kit.databinding.c cVar4 = nudgeCallOutView.f79724a;
                            if (zIsAttachedToWindow) {
                                LinearLayout linearLayout3 = cVar4.I;
                                NudgeV2BackgroundImageView nudgeV2BackgroundImageView3 = cVar4.w;
                                int height = linearLayout3.getHeight();
                                if (height > nudgeV2BackgroundImageView3.getHeight() && height > 0) {
                                    ViewGroup.LayoutParams layoutParams9 = nudgeV2BackgroundImageView3.getLayoutParams();
                                    if (layoutParams9 == null) {
                                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                    } else {
                                        layoutParams9.height = height;
                                        nudgeV2BackgroundImageView3.setLayoutParams(layoutParams9);
                                    }
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            this.f79726d = r3;
            postDelayed(r3, 200L);
        } else {
            frameLayout.getLayoutParams().height = -2;
            frameLayout.requestLayout();
        }
        in.swiggy.dls.common_component_kit.model.a aVar = kVar.x;
        a aVar2 = this.f79727e;
        if (aVar2 != null) {
            removeCallbacks(aVar2);
        }
        this.f79727e = null;
        ValueAnimator valueAnimator = this.f79728f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f79728f = null;
        if (aVar == null || !aVar.f79610a || (i5 = aVar.b) <= 0) {
            return;
        }
        final int i13 = 0;
        ?? r4 = new Runnable(this) { // from class: in.swiggy.dls.common_component_kit.nudgecallout.ui.a
            public final /* synthetic */ NudgeCallOutView b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i14 = i13;
                NudgeCallOutView nudgeCallOutView = this.b;
                switch (i14) {
                    case 0:
                        NudgeCallOutView.l(nudgeCallOutView);
                        break;
                    case 1:
                        int i15 = NudgeCallOutView.f79723i;
                        if (nudgeCallOutView.isAttachedToWindow()) {
                            try {
                                nudgeCallOutView.t();
                            } catch (Throwable unused) {
                                return;
                            }
                            break;
                        }
                        break;
                    default:
                        int i16 = NudgeCallOutView.f79723i;
                        boolean zIsAttachedToWindow = nudgeCallOutView.isAttachedToWindow();
                        in.swiggy.dls.common_component_kit.databinding.c cVar4 = nudgeCallOutView.f79724a;
                        if (zIsAttachedToWindow) {
                            LinearLayout linearLayout3 = cVar4.I;
                            NudgeV2BackgroundImageView nudgeV2BackgroundImageView3 = cVar4.w;
                            int height = linearLayout3.getHeight();
                            if (height > nudgeV2BackgroundImageView3.getHeight() && height > 0) {
                                ViewGroup.LayoutParams layoutParams9 = nudgeV2BackgroundImageView3.getLayoutParams();
                                if (layoutParams9 == null) {
                                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                } else {
                                    layoutParams9.height = height;
                                    nudgeV2BackgroundImageView3.setLayoutParams(layoutParams9);
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.f79727e = r4;
        postDelayed(r4, i5);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public k m356getDataModel() {
        return this.model;
    }
}
