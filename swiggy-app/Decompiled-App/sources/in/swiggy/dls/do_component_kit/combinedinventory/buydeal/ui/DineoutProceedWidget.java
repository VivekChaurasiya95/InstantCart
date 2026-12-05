package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import androidx.databinding.h;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.f;
import in.swiggy.dls.common_component_kit.databinding.c;
import in.swiggy.dls.common_component_kit.model.k;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.b;
import in.swiggy.dls.do_component_kit.d;
import in.swiggy.dls.do_component_kit.databinding.h1;
import in.swiggy.dls.do_component_kit.g;
import in.swiggy.dls.do_component_kit.nudgecallout.ui.NudgeCallOutView;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class DineoutProceedWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function0 f82602a;
    public Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f82603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h1 f82604d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutProceedWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b(this);
        this.f82604d = (h1) h.d(LayoutInflater.from(context), g.dls_ck_proceed_widget, this, true, null);
    }

    private final int getDineoutContainerColor() {
        Context context = getContext();
        context.getClass();
        return in.swiggy.android.feature.logout.a.g0(context, f.colorBackgroundPrimary);
    }

    public static final Integer l(DineoutProceedWidget dineoutProceedWidget, String str, int i2) {
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        Context context = dineoutProceedWidget.getContext();
        context.getClass();
        Context context2 = dineoutProceedWidget.getContext();
        context2.getClass();
        return Integer.valueOf(in.swiggy.android.dlsutils.a.d(context, str, in.swiggy.android.feature.logout.a.g0(context2, i2), null));
    }

    public static final ColorStateList m(DineoutProceedWidget dineoutProceedWidget, int i2, int i3) {
        Context context = dineoutProceedWidget.getContext();
        context.getClass();
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{in.swiggy.android.feature.logout.a.g0(context, i3), i2});
    }

    private final void setModel(b bVar) {
        this.f82603c = bVar;
        if (bVar != null) {
            n(bVar);
        }
    }

    public final void n(b bVar) {
        int dimensionPixelSize;
        if (bVar != null) {
            h1 h1Var = this.f82604d;
            NormalButton normalButton = h1Var.w;
            LinearLayout linearLayout = h1Var.A;
            NudgeCallOutView nudgeCallOutView = h1Var.x;
            LinearLayout linearLayout2 = h1Var.z;
            NormalButton normalButton2 = h1Var.w;
            normalButton.setText(bVar.f82501a);
            normalButton2.setEnabled(bVar.b);
            normalButton2.setOnClickListener(new q(this, 12));
            normalButton2.setButtonType(bVar.f82502c);
            normalButton2.getClass();
            Integer numL = l(this, bVar.f82503d, normalButton2.getButtonType().getBgColorAttr());
            if (numL != null) {
                normalButton2.setBackgroundTintList(m(this, numL.intValue(), f.colorBackgroundButtonDisabled));
            }
            Integer numL2 = l(this, bVar.f82504e, normalButton2.getButtonType().getTextColor().getColorAttr());
            if (numL2 != null) {
                normalButton2.setTextColor(m(this, numL2.intValue(), f.textColorButtonDisabled));
            }
            k kVar = bVar.f82506g;
            if (kVar != null) {
                nudgeCallOutView.setDataModel(kVar);
                c cVar = nudgeCallOutView.f79724a;
                ViewGroup.LayoutParams layoutParams = nudgeCallOutView.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = 0;
                nudgeCallOutView.setLayoutParams(marginLayoutParams);
                cVar.J.setClipChildren(false);
                cVar.J.setClipToPadding(false);
                MaterialCardView materialCardView = cVar.K;
                materialCardView.getClass();
                ViewGroup.LayoutParams layoutParams2 = materialCardView.getLayoutParams();
                if (layoutParams2 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    return;
                }
                e eVar = (e) layoutParams2;
                ((ViewGroup.MarginLayoutParams) eVar).topMargin = 0;
                eVar.x = 0;
                materialCardView.setLayoutParams(eVar);
                nudgeCallOutView.setVisibility(0);
                dimensionPixelSize = getResources().getDimensionPixelSize(d.dls_ck_dimen_8dp);
            } else {
                nudgeCallOutView.setVisibility(8);
                dimensionPixelSize = getResources().getDimensionPixelSize(d.dls_ck_dimen_16dp);
            }
            linearLayout2.setPadding(linearLayout2.getPaddingLeft(), dimensionPixelSize, linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
            int dineoutContainerColor = getDineoutContainerColor();
            h1Var.B.setBackgroundColor(dineoutContainerColor);
            h1Var.y.setBackgroundColor(dineoutContainerColor);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(dineoutContainerColor);
            float dimension = getResources().getDimension(d.dls_ck_dimen_16dp);
            gradientDrawable.setCornerRadii(new float[]{dimension, dimension, dimension, dimension, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO});
            linearLayout2.setBackground(gradientDrawable);
            if (!bVar.f82505f) {
                linearLayout.setVisibility(8);
                ViewGroup.LayoutParams layoutParams3 = normalButton2.getLayoutParams();
                LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.weight = 1.0f;
                    return;
                }
                return;
            }
            linearLayout.setVisibility(0);
            ViewGroup.LayoutParams layoutParams5 = linearLayout.getLayoutParams();
            LinearLayout.LayoutParams layoutParams6 = layoutParams5 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams6 != null) {
                layoutParams6.weight = 0.5f;
            }
            ViewGroup.LayoutParams layoutParams7 = normalButton2.getLayoutParams();
            LinearLayout.LayoutParams layoutParams8 = layoutParams7 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams7 : null;
            if (layoutParams8 != null) {
                layoutParams8.weight = 0.5f;
            }
            h1Var.D.setText((CharSequence) null);
            h1Var.C.setText((CharSequence) null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82591h.remove(this);
    }

    public final void setButtonSize(@NotNull NormalButtonSize normalButtonSize) {
        normalButtonSize.getClass();
        this.f82604d.w.setButtonSize(normalButtonSize);
    }

    public final void setDataModel(b bVar) {
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b(this);
        Boolean bool = this.b;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (bVar != null) {
                bVar.b = zBooleanValue;
            }
        }
        setModel(bVar);
    }

    public final void setEnableShadow(boolean z) {
        h1 h1Var = this.f82604d;
        View view = h1Var.E;
        view.getClass();
        int iApplyDimension = 0;
        view.setVisibility(z ? 0 : 8);
        ViewGroup.LayoutParams layoutParams = h1Var.z.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (z) {
            Resources resources = h1Var.f10142e.getResources();
            resources.getClass();
            resources.getClass();
            iApplyDimension = (int) TypedValue.applyDimension(1, 15.0f, resources.getDisplayMetrics());
        }
        marginLayoutParams.topMargin = iApplyDimension;
        h1Var.z.setLayoutParams(marginLayoutParams);
    }

    public final void setSubTitle(String str) {
        this.f82604d.C.setText(str);
    }

    public final void setTitle(String str) {
        this.f82604d.D.setText(str);
    }
}
