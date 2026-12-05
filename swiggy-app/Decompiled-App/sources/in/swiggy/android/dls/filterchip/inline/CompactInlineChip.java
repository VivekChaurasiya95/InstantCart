package in.swiggy.android.dls.filterchip.inline;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.layout.p0;
import androidx.compose.foundation.lazy.layout.v0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u001d\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#R\u001a\u0010)\u001a\u00020$8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R*\u0010/\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u000fR(\u00108\u001a\b\u0012\u0004\u0012\u000201008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010>\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010\u0013R\u0017\u0010D\u001a\u00020?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lin/swiggy/android/dls/filterchip/inline/CompactInlineChip;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/dls/filterchip/inline/p;", "Landroid/widget/Checkable;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/Function0;", "", "onCLick", "setOnClickListenerChip", "(Lkotlin/jvm/functions/Function0;)V", "", "checked", "setChecked", "(Z)V", "getDataModel", "()Lin/swiggy/android/dls/filterchip/inline/p;", "model", "setDataModel", "(Lin/swiggy/android/dls/filterchip/inline/p;)V", "Lin/swiggy/android/dls/textview/TextColor;", "getUnselectedColor", "()Lin/swiggy/android/dls/textview/TextColor;", "Landroid/graphics/drawable/Drawable;", "drawable", "setLogoAsIcon", "(Landroid/graphics/drawable/Drawable;)V", "Lin/swiggy/android/dls/filterchip/b;", "icon", "setIcon", "(Lin/swiggy/android/dls/filterchip/b;)V", "Lin/swiggy/android/dls/databinding/j;", "a", "Lin/swiggy/android/dls/databinding/j;", "getBinding", "()Lin/swiggy/android/dls/databinding/j;", CLConstants.CRED_TYPE_BINDING, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lkotlin/jvm/functions/Function0;", "getOnClickChip", "()Lkotlin/jvm/functions/Function0;", "setOnClickChip", "onClickChip", "", "Landroid/animation/AnimatorSet;", "e", "Ljava/util/List;", "getAnimatorSetList", "()Ljava/util/List;", "setAnimatorSetList", "(Ljava/util/List;)V", "animatorSetList", "f", "Z", "getWithAnimation", "()Z", "setWithAnimation", "withAnimation", "Lin/swiggy/android/dls/filterchip/inline/f;", "k", "Lin/swiggy/android/dls/filterchip/inline/f;", "getBackgroundDrawable", "()Lin/swiggy/android/dls/filterchip/inline/f;", "backgroundDrawable", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"RestrictedApi", "ClickableViewAccessibility"})
public class CompactInlineChip extends ConstraintLayout implements Checkable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f45082l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final in.swiggy.android.dls.databinding.j binding;
    public p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v0 f45084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public Function0 onClickChip;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public List animatorSetList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean withAnimation;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f45088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AnimatorSet f45089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f45090i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f45091j;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public final f backgroundDrawable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompactInlineChip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, CompactInlineChip$binding$1.b);
        aVarO.getClass();
        in.swiggy.android.dls.databinding.j jVar = (in.swiggy.android.dls.databinding.j) aVarO;
        this.binding = jVar;
        int i2 = 0;
        this.f45084c = new d(context, i2);
        this.animatorSetList = new ArrayList();
        this.f45090i = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_12dp);
        setClickable(true);
        setFocusable(true);
        jVar.f45001a.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, in.swiggy.android.dls.e.scale_down_on_press));
        f fVar = new f(context);
        this.backgroundDrawable = fVar;
        setBackground(fVar);
        setOnClickListener(new j(this, 0));
        setOnTouchListener(new k(this, i2));
    }

    public static void p(CompactInlineChip compactInlineChip, TextColor textColor) {
        compactInlineChip.f45084c.n(compactInlineChip.binding.f45002c, textColor, false, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setIcon(in.swiggy.android.dls.filterchip.b icon) {
        float dimension = getResources().getDimension(in.swiggy.android.dls.h.spacing_medium);
        if (icon instanceof in.swiggy.android.dls.filterchip.a) {
            Drawable drawable = ((in.swiggy.android.dls.filterchip.a) icon).f45020a;
            Context context = getContext();
            context.getClass();
            r(drawable, ColorStateList.valueOf(kotlin.jvm.internal.m.S(context, this.f45088g ? in.swiggy.android.dls.f.textColorButtonSelected : in.swiggy.android.dls.f.textColorHighestEmphasis)), dimension, dimension);
            return;
        }
        if (icon == null) {
            r(null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            androidx.work.impl.model.p.j();
        }
    }

    private final void setLogoAsIcon(Drawable drawable) {
        float intrinsicWidth = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        Math.max(drawable.getIntrinsicHeight(), drawable.getIntrinsicWidth());
        r(drawable, null, intrinsicWidth * intrinsicHeight, intrinsicHeight);
    }

    @NotNull
    public final List<AnimatorSet> getAnimatorSetList() {
        return this.animatorSetList;
    }

    @NotNull
    public final f getBackgroundDrawable() {
        return this.backgroundDrawable;
    }

    @NotNull
    public final in.swiggy.android.dls.databinding.j getBinding() {
        return this.binding;
    }

    public final Function0<Unit> getOnClickChip() {
        return this.onClickChip;
    }

    @NotNull
    public final TextColor getUnselectedColor() {
        p pVar = this.b;
        in.swiggy.android.nux.loginlimit.h hVar = pVar != null ? pVar.f45135a : null;
        if (!(hVar instanceof b)) {
            return hVar instanceof a ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        }
        TextColor textColor = ((b) hVar).f45097e;
        return textColor == null ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColor;
    }

    public final boolean getWithAnimation() {
        return this.withAnimation;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.widget.Checkable
    public final boolean isChecked() {
        return this.f45088g;
    }

    public void m() {
        Iterator it = CollectionsKt.E0(this.animatorSetList).iterator();
        while (it.hasNext()) {
            ((AnimatorSet) it.next()).cancel();
        }
        AnimatorSet animatorSet = this.f45089h;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void n(String str, in.swiggy.android.dls.imageloading.a aVar, boolean z, Integer num) {
        r(null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        long j2 = this.f45091j;
        aVar.b.R(aVar.f45171a.b(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.inline_chip_remote_icon_size), 0, str), new p0(j2, this, z, num));
    }

    public final void o(r rVar) {
        n(rVar.f45140a, rVar.b, rVar.f45141c, Integer.valueOf(in.swiggy.android.dls.h.dimen_16dp));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        accessibilityNodeInfo.getClass();
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String string = this.f45088g ? getResources().getString(in.swiggy.android.dls.p.inline_chip_accessibility_cta_clear_filter) : getResources().getString(in.swiggy.android.dls.p.inline_chip_accessibility_cta_apply_filter);
        string.getClass();
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, string));
        accessibilityNodeInfo.setClassName("");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.filter_chip_new_height), 1073741824));
    }

    public final void q(boolean z) {
        boolean zF = this.f45084c.F(this.f45088g);
        v0 v0Var = this.f45084c;
        if (zF) {
            v0Var.l(this);
            return;
        }
        if (v0Var.G(this.f45088g)) {
            this.f45084c.m(this);
            return;
        }
        Drawable background = getBackground();
        f fVar = this.backgroundDrawable;
        boolean z2 = background != fVar;
        if (z2) {
            setBackground(fVar);
        }
        boolean z3 = this.f45088g;
        int i2 = !z3 ? in.swiggy.android.dls.f.colorBackgroundQuaternary : in.swiggy.android.dls.f.colorBackgroundSelected;
        int i3 = z3 ? in.swiggy.android.dls.f.colorBorderSelected : in.swiggy.android.dls.f.colorBorderTertiary;
        if (!z || z2) {
            Context context = getContext();
            context.getClass();
            fVar.a(kotlin.jvm.internal.m.S(context, i2));
            Context context2 = getContext();
            context2.getClass();
            fVar.b(kotlin.jvm.internal.m.S(context2, i3));
            return;
        }
        long jC = kotlin.math.c.c(280.0d);
        Context context3 = getContext();
        context3.getClass();
        fVar.c(kotlin.jvm.internal.m.S(context3, i2), jC);
        Context context4 = getContext();
        context4.getClass();
        fVar.d(kotlin.jvm.internal.m.S(context4, i3), jC);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001b  */
    public final void r(Drawable drawable, ColorStateList colorStateList, float f2, float f3) {
        boolean z;
        in.swiggy.android.dls.databinding.j jVar = this.binding;
        if (drawable == null) {
            z = false;
        } else {
            p pVar = this.b;
            if (!((pVar != null ? pVar.f45135a : null) instanceof c) || jVar.f45002c.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
        }
        AppCompatImageView appCompatImageView = jVar.f45003d;
        AppCompatImageView appCompatImageView2 = jVar.f45003d;
        appCompatImageView.setVisibility(z ? 0 : 8);
        appCompatImageView2.setImageDrawable(drawable);
        appCompatImageView2.setImageTintList(colorStateList);
        ViewGroup.LayoutParams layoutParams = appCompatImageView2.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.width = (int) f2;
        layoutParams.height = (int) f3;
        appCompatImageView2.setLayoutParams(layoutParams);
    }

    public final void s(boolean z) {
        v0 v0Var = this.f45084c;
        in.swiggy.android.dls.databinding.j jVar = this.binding;
        v0Var.t(jVar.b, z);
        AppCompatImageView appCompatImageView = jVar.b;
        appCompatImageView.setVisibility(z ? 0 : 8);
        appCompatImageView.setAlpha(1.0f);
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        } else {
            layoutParams.width = z ? this.f45090i : 0;
            appCompatImageView.setLayoutParams(layoutParams);
        }
    }

    public final void setAnimatorSetList(@NotNull List<AnimatorSet> list) {
        list.getClass();
        this.animatorSetList = list;
    }

    @Override // android.widget.Checkable
    public void setChecked(final boolean checked) {
        TextColor textColor;
        Function1 function1;
        if (checked != this.f45088g) {
            this.f45088g = checked;
            m();
            p pVar = this.b;
            final int i2 = 0;
            boolean z = (pVar == null || pVar.f45136c) ? false : true;
            boolean z2 = this.withAnimation;
            final int i3 = 1;
            in.swiggy.android.dls.databinding.j jVar = this.binding;
            if (!z2 || z) {
                s(checked && !z);
            } else {
                v0 v0Var = this.f45084c;
                AppCompatImageView appCompatImageView = jVar.b;
                v0Var.t(appCompatImageView, true);
                Context context = getContext();
                context.getClass();
                int iS = kotlin.jvm.internal.m.S(context, checked ? in.swiggy.android.dls.f.textColorMedEmphasis : in.swiggy.android.dls.f.textColorButtonSelected);
                Context context2 = getContext();
                context2.getClass();
                int iS2 = kotlin.jvm.internal.m.S(context2, checked ? in.swiggy.android.dls.f.textColorButtonSelected : in.swiggy.android.dls.f.textColorMedEmphasis);
                if (checked) {
                    appCompatImageView.setVisibility(0);
                    appCompatImageView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                    if (layoutParams == null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        return;
                    } else {
                        layoutParams.width = 0;
                        appCompatImageView.setLayoutParams(layoutParams);
                    }
                }
                long jC = kotlin.math.c.c(280.0d);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.f45090i);
                valueAnimatorOfInt.setDuration(jC);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: in.swiggy.android.dls.filterchip.inline.h
                    public final /* synthetic */ CompactInlineChip b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int i4 = i2;
                        boolean z3 = checked;
                        CompactInlineChip compactInlineChip = this.b;
                        switch (i4) {
                            case 0:
                                int i5 = CompactInlineChip.f45082l;
                                int iIntValue = ((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue();
                                AppCompatImageView appCompatImageView2 = compactInlineChip.binding.b;
                                ViewGroup.LayoutParams layoutParams2 = appCompatImageView2.getLayoutParams();
                                if (layoutParams2 == null) {
                                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                } else {
                                    if (!z3) {
                                        iIntValue = compactInlineChip.f45090i - iIntValue;
                                    }
                                    layoutParams2.width = iIntValue;
                                    appCompatImageView2.setLayoutParams(layoutParams2);
                                }
                                break;
                            default:
                                int i6 = CompactInlineChip.f45082l;
                                float fFloatValue = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                                AppCompatImageView appCompatImageView3 = compactInlineChip.binding.b;
                                if (!z3) {
                                    fFloatValue = 1.0f - fFloatValue;
                                }
                                appCompatImageView3.setAlpha(fFloatValue);
                                break;
                        }
                    }
                });
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                valueAnimatorOfFloat.setDuration(jC);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: in.swiggy.android.dls.filterchip.inline.h
                    public final /* synthetic */ CompactInlineChip b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int i4 = i3;
                        boolean z3 = checked;
                        CompactInlineChip compactInlineChip = this.b;
                        switch (i4) {
                            case 0:
                                int i5 = CompactInlineChip.f45082l;
                                int iIntValue = ((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue();
                                AppCompatImageView appCompatImageView2 = compactInlineChip.binding.b;
                                ViewGroup.LayoutParams layoutParams2 = appCompatImageView2.getLayoutParams();
                                if (layoutParams2 == null) {
                                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                } else {
                                    if (!z3) {
                                        iIntValue = compactInlineChip.f45090i - iIntValue;
                                    }
                                    layoutParams2.width = iIntValue;
                                    appCompatImageView2.setLayoutParams(layoutParams2);
                                }
                                break;
                            default:
                                int i6 = CompactInlineChip.f45082l;
                                float fFloatValue = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                                AppCompatImageView appCompatImageView3 = compactInlineChip.binding.b;
                                if (!z3) {
                                    fFloatValue = 1.0f - fFloatValue;
                                }
                                appCompatImageView3.setAlpha(fFloatValue);
                                break;
                        }
                    }
                });
                ValueAnimator valueAnimatorW = this.f45084c.w(iS, iS2, jC);
                if (valueAnimatorW != null) {
                    valueAnimatorW.addUpdateListener(new i(this, 0));
                } else {
                    valueAnimatorW = null;
                }
                AnimatorSet animatorSet = this.f45089h;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                ArrayList arrayListL = a0.l(valueAnimatorOfInt, valueAnimatorOfFloat);
                if (valueAnimatorW != null) {
                    arrayListL.add(valueAnimatorW);
                }
                animatorSet2.playTogether(arrayListL);
                if (!checked) {
                    animatorSet2.addListener(new androidx.camera.view.n(this, 9));
                }
                animatorSet2.start();
                this.f45089h = animatorSet2;
            }
            boolean z3 = this.withAnimation;
            if (checked) {
                final View view = jVar.f45002c.getVisibility() == 0 ? jVar.f45002c : jVar.f45003d;
                if (z3) {
                    long jC2 = kotlin.math.c.c(280.0d);
                    p pVar2 = this.b;
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getResources().getDimensionPixelSize(pVar2 != null ? pVar2.f45136c : true ? in.swiggy.android.dls.h.dimen_6dp : in.swiggy.android.dls.h.dimen_0dp));
                    valueAnimatorOfFloat2.setDuration(jC2);
                    valueAnimatorOfFloat2.start();
                    valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.dls.filterchip.inline.g
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int i4 = i2;
                            Object obj = view;
                            switch (i4) {
                                case 0:
                                    int i5 = CompactInlineChip.f45082l;
                                    float fFloatValue = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                                    View view2 = (View) obj;
                                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                                    if (layoutParams2 == null) {
                                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    } else {
                                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                                        marginLayoutParams.setMarginEnd(kotlin.math.c.b(fFloatValue));
                                        view2.setLayoutParams(marginLayoutParams);
                                    }
                                    break;
                                default:
                                    int i6 = CompactInlineChip.f45082l;
                                    float fFloatValue2 = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                                    View view3 = (View) obj;
                                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                                    if (layoutParams3 == null) {
                                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    } else {
                                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
                                        marginLayoutParams2.setMarginEnd(kotlin.math.c.b(fFloatValue2));
                                        view3.setLayoutParams(marginLayoutParams2);
                                    }
                                    break;
                            }
                        }
                    });
                    this.f45084c.n(jVar.f45002c, TextColor.TEXT_COLOR_BUTTON_SELECTED, true, jC2);
                } else {
                    p(this, TextColor.TEXT_COLOR_BUTTON_SELECTED);
                    setScaleX(1.0f);
                    setScaleY(1.0f);
                    setAlpha(1.0f);
                    p pVar3 = this.b;
                    boolean z4 = pVar3 != null ? pVar3.f45136c : true;
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 == null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        return;
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams.setMarginEnd(getResources().getDimensionPixelSize(z4 ? in.swiggy.android.dls.h.dimen_6dp : in.swiggy.android.dls.h.dimen_0dp));
                        view.setLayoutParams(marginLayoutParams);
                    }
                }
            } else {
                final View view2 = jVar.f45002c.getVisibility() == 0 ? jVar.f45002c : jVar.f45003d;
                p pVar4 = this.b;
                in.swiggy.android.nux.loginlimit.h hVar = pVar4 != null ? pVar4.f45135a : null;
                if (hVar instanceof b) {
                    textColor = ((b) hVar).f45097e;
                    if (textColor == null) {
                        textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    }
                } else {
                    textColor = hVar instanceof a ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                }
                if (z3) {
                    long jC3 = kotlin.math.c.c(r8);
                    p pVar5 = this.b;
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(getResources().getDimensionPixelSize(pVar5 != null ? pVar5.f45136c : true ? in.swiggy.android.dls.h.dimen_6dp : in.swiggy.android.dls.h.dimen_0dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    valueAnimatorOfFloat3.setDuration(jC3);
                    valueAnimatorOfFloat3.start();
                    valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.dls.filterchip.inline.g
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int i4 = i3;
                            Object obj = view2;
                            switch (i4) {
                                case 0:
                                    int i5 = CompactInlineChip.f45082l;
                                    float fFloatValue = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                                    View view3 = (View) obj;
                                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                                    if (layoutParams3 == null) {
                                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    } else {
                                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
                                        marginLayoutParams2.setMarginEnd(kotlin.math.c.b(fFloatValue));
                                        view3.setLayoutParams(marginLayoutParams2);
                                    }
                                    break;
                                default:
                                    int i6 = CompactInlineChip.f45082l;
                                    float fFloatValue2 = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                                    View view4 = (View) obj;
                                    ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                                    if (layoutParams4 == null) {
                                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    } else {
                                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
                                        marginLayoutParams3.setMarginEnd(kotlin.math.c.b(fFloatValue2));
                                        view4.setLayoutParams(marginLayoutParams3);
                                    }
                                    break;
                            }
                        }
                    });
                    this.f45084c.n(jVar.f45002c, textColor, true, jC3);
                } else {
                    p(this, textColor);
                    setScaleX(1.0f);
                    setScaleY(1.0f);
                    setAlpha(1.0f);
                    ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                    if (layoutParams3 == null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        return;
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        marginLayoutParams2.setMarginEnd(0);
                        view2.setLayoutParams(marginLayoutParams2);
                    }
                }
            }
            q(this.withAnimation);
            p pVar6 = this.b;
            in.swiggy.android.nux.loginlimit.h hVar2 = pVar6 != null ? pVar6.f45135a : null;
            if ((hVar2 instanceof a ? (a) hVar2 : null) != null) {
                setIcon(null);
            }
            boolean z5 = this.f45088g;
            f fVar = this.backgroundDrawable;
            if (z5) {
                fVar.f45118k.end();
            } else {
                fVar.getClass();
            }
            p pVar7 = this.b;
            if (pVar7 == null || (function1 = pVar7.f45138e) == null) {
                return;
            }
            function1.invoke(Boolean.valueOf(checked));
        }
    }

    @Override // 
    public void setDataModel(@NotNull p model) {
        d dVar;
        String string;
        String string2;
        model.getClass();
        this.f45091j++;
        this.b = model;
        int i2 = m.f45126a[model.f45137d.ordinal()];
        int i3 = 0;
        int i4 = 1;
        if (i2 == 1) {
            Context context = getContext();
            context.getClass();
            dVar = new d(context, i4);
        } else if (i2 != 2) {
            androidx.work.impl.model.p.j();
            return;
        } else {
            Context context2 = getContext();
            context2.getClass();
            dVar = new d(context2, i3);
        }
        this.f45084c = dVar;
        q(false);
        if (this.f45088g) {
            s(model.f45136c);
        }
        p pVar = this.b;
        if (pVar == null) {
            return;
        }
        in.swiggy.android.nux.loginlimit.h hVar = pVar.f45135a;
        boolean z = hVar instanceof a;
        in.swiggy.android.dls.databinding.j jVar = this.binding;
        if (z) {
            DlsTextView dlsTextView = jVar.f45002c;
            String str = ((a) hVar).b;
            dlsTextView.setText(str);
            jVar.f45002c.setVisibility((str == null || (string2 = StringsKt.u0(str).toString()) == null || string2.length() <= 0) ? 8 : 0);
            setIcon(null);
            if (this.f45088g) {
                p(this, TextColor.TEXT_COLOR_BUTTON_SELECTED);
            } else {
                p(this, getUnselectedColor());
            }
        } else if (hVar instanceof b) {
            DlsTextView dlsTextView2 = jVar.f45002c;
            b bVar = (b) hVar;
            String str2 = bVar.b;
            dlsTextView2.setText(str2);
            jVar.f45002c.setVisibility((str2 == null || (string = StringsKt.u0(str2).toString()) == null || string.length() <= 0) ? 8 : 0);
            if (this.f45088g) {
                p(this, TextColor.TEXT_COLOR_BUTTON_SELECTED);
            } else {
                p(this, getUnselectedColor());
            }
            in.swiggy.android.swiggylynx.utils.f fVar = bVar.f45095c;
            if (fVar instanceof q) {
                Function1 function1 = ((q) fVar).f45139a;
                Context context3 = getContext();
                context3.getClass();
                setLogoAsIcon((Drawable) function1.invoke(kotlin.jvm.internal.m.s0(context3)));
            } else if (!(fVar instanceof r)) {
                androidx.work.impl.model.p.j();
                return;
            } else {
                r rVar = (r) fVar;
                n(rVar.f45140a, rVar.b, rVar.f45141c, null);
            }
        } else {
            if (!(hVar instanceof c)) {
                androidx.work.impl.model.p.j();
                return;
            }
            c cVar = (c) hVar;
            jVar.f45002c.setText(cVar.b);
            jVar.f45002c.setVisibility(0);
            o(cVar.f45099d);
            p(this, getUnselectedColor());
        }
        AppCompatImageView appCompatImageView = jVar.f45003d;
        DlsTextView dlsTextView3 = jVar.f45002c;
        if (appCompatImageView.getVisibility() == 0 && dlsTextView3.getVisibility() != 0) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(this.f45088g ? in.swiggy.android.dls.h.dimen_6dp : in.swiggy.android.dls.h.dimen_0dp);
            ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginEnd(dimensionPixelSize);
                appCompatImageView.setLayoutParams(marginLayoutParams);
            }
        } else if (appCompatImageView.getVisibility() == 0 && dlsTextView3.getVisibility() == 0) {
            ViewGroup.LayoutParams layoutParams2 = appCompatImageView.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.setMarginEnd(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_6dp));
                appCompatImageView.setLayoutParams(marginLayoutParams2);
            }
        }
        if (dlsTextView3.getVisibility() == 0) {
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(this.f45088g ? in.swiggy.android.dls.h.dimen_6dp : in.swiggy.android.dls.h.dimen_0dp);
            ViewGroup.LayoutParams layoutParams3 = dlsTextView3.getLayoutParams();
            if (layoutParams3 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams3.setMarginEnd(dimensionPixelSize2);
            dlsTextView3.setLayoutParams(marginLayoutParams3);
        }
    }

    public final void setOnClickChip(Function0<Unit> function0) {
        this.onClickChip = function0;
    }

    public final void setOnClickListenerChip(@NotNull Function0<Unit> onCLick) {
        onCLick.getClass();
        this.onClickChip = onCLick;
    }

    public final void setWithAnimation(boolean z) {
        this.withAnimation = z;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f45088g);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public p m290getDataModel() {
        return this.b;
    }

    public /* synthetic */ CompactInlineChip(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CompactInlineChip(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }
}
