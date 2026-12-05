package in.swiggy.dls.componentkit.vegmode;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.work.impl.model.p;
import com.moengage.core.internal.lifecycle.k;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsui.bindingadapters.i;
import in.swiggy.dls.componentkit.databinding.u2;
import in.swiggy.dls.componentkit.f;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.l;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010(\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010'R\u001b\u0010+\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b*\u0010'¨\u0006,"}, d2 = {"Lin/swiggy/dls/componentkit/vegmode/VegModeView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/vegmode/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getAccessibilityHint", "()Ljava/lang/String;", "", "colorAttr", "", "setPulseCircleBackground", "(I)V", "Lin/swiggy/dls/componentkit/vegmode/VegModeToggleState;", "toggleState", "setToggleState", "(Lin/swiggy/dls/componentkit/vegmode/VegModeToggleState;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/vegmode/a;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/vegmode/a;)V", "", "enable", "setGourmetDarkMode", "(Z)V", "", "f", "Lkotlin/Lazy;", "getCornerRadius", "()F", "cornerRadius", "g", "getStrokeWidth", "()I", "strokeWidth", "h", "getStrokeColor", "strokeColor", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VegModeView extends ConstraintLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f82245i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u2 f82246a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function1 f82249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final Lazy cornerRadius;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final Lazy strokeWidth;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final Lazy strokeColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VegModeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, VegModeView$binding$1.b);
        aVarO.getClass();
        u2 u2Var = (u2) aVarO;
        this.f82246a = u2Var;
        this.f82247c = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_14dp);
        this.f82248d = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_30dp);
        this.cornerRadius = LazyKt.lazy(new k(context, 6));
        this.strokeWidth = LazyKt.lazy(new in.swiggy.android.swiggylytics.eventHandlers.a(this, 3));
        this.strokeColor = LazyKt.lazy(new k(context, 7));
        u2Var.f80737a.setOnClickListener(new i(this, 2));
        setClipToPadding(false);
        setWillNotDraw(false);
        x0.o(this, new e(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAccessibilityHint() {
        a aVar = this.b;
        if (aVar == null) {
            return null;
        }
        if (aVar.f() == VegModeToggleState.VEG || aVar.f() == VegModeToggleState.PURE_VEG) {
            return getContext().getString(l.dls_ck_veg_mode_accessibility_click_to_disable);
        }
        return aVar.i() ? getContext().getString(l.dls_ck_veg_mode_accessibility_hint) : getContext().getString(l.dls_ck_veg_mode_accessibility_click_to_enable);
    }

    private final float getCornerRadius() {
        return ((Number) this.cornerRadius.getF87262a()).floatValue();
    }

    private final int getStrokeColor() {
        return ((Number) this.strokeColor.getF87262a()).intValue();
    }

    private final int getStrokeWidth() {
        return ((Number) this.strokeWidth.getF87262a()).intValue();
    }

    private final void setPulseCircleBackground(int colorAttr) {
        GradientDrawable gradientDrawableD = com.swiggy.assure.v1.x0.d(1);
        Context context = getContext();
        context.getClass();
        gradientDrawableD.setColor(in.swiggy.android.feature.logout.a.g0(context, colorAttr));
        this.f82246a.b.setBackground(gradientDrawableD);
    }

    private final void setToggleState(VegModeToggleState toggleState) {
        int i2 = c.f82266a[toggleState.ordinal()];
        u2 u2Var = this.f82246a;
        if (i2 == 1) {
            u2Var.f80739d.setVisibility(0);
            u2Var.f80740e.setVisibility(8);
            u2Var.f80741f.setVisibility(8);
            n(toggleState);
            return;
        }
        if (i2 == 2) {
            u2Var.f80739d.setVisibility(8);
            u2Var.f80740e.setVisibility(8);
            u2Var.f80741f.setVisibility(0);
            n(toggleState);
            return;
        }
        if (i2 != 3) {
            p.j();
            return;
        }
        u2Var.f80739d.setVisibility(8);
        u2Var.f80740e.setVisibility(0);
        u2Var.f80741f.setVisibility(8);
        n(toggleState);
    }

    public final void m(boolean z) {
        LayerDrawable layerDrawable;
        Drawable drawableFindDrawableByLayerId;
        LayerDrawable layerDrawable2;
        Drawable drawableFindDrawableByLayerId2;
        u2 u2Var = this.f82246a;
        u2Var.f80747l.setBackground(getContext().getDrawable(f.dls_ck_veg_mode_shadow_background));
        Drawable background = u2Var.f80746k.getBackground();
        LinearLayout linearLayout = u2Var.f80747l;
        Drawable background2 = linearLayout.getBackground();
        boolean z2 = background2 instanceof LayerDrawable;
        final int i2 = 0;
        if (z2 && (background instanceof LayerDrawable)) {
            ((LayerDrawable) background).findDrawableByLayerId(g.highlight_overlay).setAlpha(0);
            ((LayerDrawable) background2).findDrawableByLayerId(g.highlight_shadow).setAlpha(0);
        }
        if (!z) {
            if (z2 && (background instanceof LayerDrawable)) {
                ((LayerDrawable) background).findDrawableByLayerId(g.highlight_overlay).setAlpha(0);
                ((LayerDrawable) background2).findDrawableByLayerId(g.highlight_shadow).setAlpha(0);
            }
            linearLayout.setBackground(null);
            return;
        }
        if ((background instanceof LayerDrawable) && (drawableFindDrawableByLayerId2 = (layerDrawable2 = (LayerDrawable) background).findDrawableByLayerId(g.highlight_overlay)) != null && (drawableFindDrawableByLayerId2 instanceof GradientDrawable)) {
            final GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(0);
            gradientDrawable.setCornerRadius(getCornerRadius());
            gradientDrawable.setStroke(getStrokeWidth(), getStrokeColor());
            layerDrawable2.setDrawableByLayerId(g.highlight_overlay, gradientDrawable);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
            valueAnimatorOfInt.setDuration(1000L);
            valueAnimatorOfInt.setRepeatMode(2);
            valueAnimatorOfInt.setRepeatCount(5);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.dls.componentkit.vegmode.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i3 = i2;
                    VegModeView vegModeView = this;
                    GradientDrawable gradientDrawable2 = gradientDrawable;
                    switch (i3) {
                        case 0:
                            int i4 = VegModeView.f82245i;
                            gradientDrawable2.setAlpha(((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue());
                            vegModeView.invalidate();
                            break;
                        default:
                            int i5 = VegModeView.f82245i;
                            gradientDrawable2.setAlpha(((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue());
                            vegModeView.invalidate();
                            break;
                    }
                }
            });
            valueAnimatorOfInt.addListener(new d(gradientDrawable, this, 0));
            valueAnimatorOfInt.start();
        }
        if (z2 && (drawableFindDrawableByLayerId = (layerDrawable = (LayerDrawable) background2).findDrawableByLayerId(g.highlight_shadow)) != null && (drawableFindDrawableByLayerId instanceof GradientDrawable)) {
            final GradientDrawable gradientDrawable2 = new GradientDrawable();
            final int i3 = 1;
            gradientDrawable2.setGradientType(1);
            gradientDrawable2.setGradientRadius(80.0f);
            gradientDrawable2.setColors(new int[]{Integer.MIN_VALUE, 0});
            gradientDrawable2.setGradientCenter(0.5f, 0.5f);
            layerDrawable.setDrawableByLayerId(g.highlight_shadow, gradientDrawable2);
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 128);
            valueAnimatorOfInt2.setDuration(1000L);
            valueAnimatorOfInt2.setRepeatMode(2);
            valueAnimatorOfInt2.setRepeatCount(5);
            valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.dls.componentkit.vegmode.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i4 = i3;
                    VegModeView vegModeView = this;
                    GradientDrawable gradientDrawable3 = gradientDrawable2;
                    switch (i4) {
                        case 0:
                            int i5 = VegModeView.f82245i;
                            gradientDrawable3.setAlpha(((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue());
                            vegModeView.invalidate();
                            break;
                        default:
                            int i6 = VegModeView.f82245i;
                            gradientDrawable3.setAlpha(((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue());
                            vegModeView.invalidate();
                            break;
                    }
                }
            });
            valueAnimatorOfInt2.addListener(new d(gradientDrawable2, this, 1));
            valueAnimatorOfInt2.start();
        }
    }

    public final void n(VegModeToggleState vegModeToggleState) {
        int i2 = c.f82266a[vegModeToggleState.ordinal()];
        u2 u2Var = this.f82246a;
        if (i2 == 1) {
            u2Var.f80738c.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            u2Var.f80744i.setVisibility(8);
            u2Var.f80743h.setVisibility(0);
        } else {
            u2Var.f80738c.setTranslationX(this.f82248d - this.f82247c);
            u2Var.f80744i.setVisibility(0);
            u2Var.f80743h.setVisibility(8);
        }
    }

    public void setDataModel(a model) {
        int iA;
        if (model == null) {
            return;
        }
        this.b = model;
        u2 u2Var = this.f82246a;
        u2Var.f80745j.setText(model.e());
        u2Var.f80745j.setTextStyleV2(model.d());
        if (model.g() != 0) {
            ViewGroup.LayoutParams layoutParams = u2Var.f80742g.getLayoutParams();
            layoutParams.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = model.g();
        }
        setContentDescription(model.e());
        setToggleState(model.f());
        this.f82249e = model.b();
        boolean zC = model.c();
        LinearLayout linearLayout = u2Var.f80747l;
        if (zC) {
            linearLayout.setPadding(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp));
        } else {
            linearLayout.setPadding(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp));
        }
        ConstraintLayout constraintLayout = u2Var.f80746k;
        ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        if (model.c()) {
            iA = model.a() != 0 ? model.a() : getLayoutParams().height - getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_9dp);
        } else {
            iA = model.a() != 0 ? model.a() : getLayoutParams().height;
        }
        layoutParams2.height = iA;
        layoutParams2.width = ((int) (model.h() * iA)) - getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp);
        constraintLayout.setLayoutParams(layoutParams2);
    }

    public final void setGourmetDarkMode(boolean enable) {
        this.f82246a.f80743h.setBackgroundTintList(enable ? ColorStateList.valueOf(Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_TEXT_COLOR)) : null);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m420getDataModel() {
        return this.b;
    }
}
