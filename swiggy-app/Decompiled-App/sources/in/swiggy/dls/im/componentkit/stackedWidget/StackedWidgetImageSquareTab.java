package in.swiggy.dls.im.componentkit.stackedWidget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class StackedWidgetImageSquareTab extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f84247h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.databinding.h f84248a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f84249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f84250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ValueAnimator f84251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f84252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f84253g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedWidgetImageSquareTab(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.dls.im.componentkit.e.im_ck_stacked_widget_image_square_tab, this);
        int i2 = in.swiggy.dls.im.componentkit.d.root_layout;
        ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
        if (constraintLayout != null) {
            i2 = in.swiggy.dls.im.componentkit.d.tab_image;
            ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(this, i2);
            if (imageCard != null) {
                i2 = in.swiggy.dls.im.componentkit.d.tab_text;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                if (dlsTextView != null) {
                    this.f84248a = new in.swiggy.android.dls.databinding.h((ViewGroup) this, (View) constraintLayout, (View) imageCard, dlsTextView, 18);
                    this.f84249c = TextColor.COLOR_PRIMARY;
                    this.f84250d = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    return;
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.f84251e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f84252f;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        float dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
        Context context = getContext();
        context.getClass();
        int iG0 = in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorBackgroundPrimary);
        int color = getContext().getColor(in.swiggy.dls.im.componentkit.a.im_ck_stacked_widget_tab_border_selected);
        int color2 = getContext().getColor(in.swiggy.dls.im.componentkit.a.im_ck_stacked_widget_tab_border_unselected);
        Context context2 = getContext();
        context2.getClass();
        int iG1 = in.swiggy.android.feature.logout.a.g0(context2, this.f84249c.getColorAttr());
        Context context3 = getContext();
        context3.getClass();
        int iG2 = in.swiggy.android.feature.logout.a.g0(context3, this.f84250d.getColorAttr());
        int i2 = isSelected() ? color2 : color;
        if (!isSelected()) {
            color = color2;
        }
        int i3 = isSelected() ? iG2 : iG1;
        if (!isSelected()) {
            iG1 = iG2;
        }
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_1dp);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimensionPixelSize);
        gradientDrawable.setStroke(dimensionPixelSize2, z ? i2 : color);
        if (isSelected()) {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
            gradientDrawable.setColors(new int[]{getContext().getColor(in.swiggy.dls.im.componentkit.a.im_ck_stacked_widget_tab_image_card_gradient), -1});
        } else {
            gradientDrawable.setColor(iG0);
        }
        setBackground(gradientDrawable);
        ((DlsTextView) this.f84248a.b).setTextColor(z ? i3 : iG1);
        if (!z) {
            this.f84251e = null;
            this.f84252f = null;
            return;
        }
        ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(i2, color);
        valueAnimatorOfArgb.setDuration(300L);
        valueAnimatorOfArgb.addUpdateListener(new in.swiggy.android.dish.views.a(this, dimensionPixelSize2, 2));
        valueAnimatorOfArgb.start();
        this.f84251e = valueAnimatorOfArgb;
        ValueAnimator valueAnimatorOfArgb2 = ValueAnimator.ofArgb(i3, iG1);
        valueAnimatorOfArgb2.setDuration(300L);
        valueAnimatorOfArgb2.addUpdateListener(new in.swiggy.android.widget.instamart.item.component.carousel.b(this, 15));
        valueAnimatorOfArgb2.start();
        this.f84252f = valueAnimatorOfArgb2;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return isSelected();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator;
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator2 = this.f84251e;
        boolean z = true;
        if ((valueAnimator2 == null || !valueAnimator2.isRunning()) && ((valueAnimator = this.f84252f) == null || !valueAnimator.isRunning())) {
            z = false;
        }
        ValueAnimator valueAnimator3 = this.f84251e;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimator4 = this.f84252f;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        if (z) {
            a(false);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        boolean zE = Intrinsics.e(this.f84253g, Boolean.valueOf(z));
        setSelected(z);
        this.f84253g = Boolean.valueOf(z);
        if (zE) {
            return;
        }
        a(isAttachedToWindow());
    }

    public final void setClickListener(Function0<Unit> function0) {
        in.swiggy.android.dls.databinding.h hVar = this.f84248a;
        if (function0 != null) {
            ((ConstraintLayout) hVar.f44996e).setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(28, function0));
        } else {
            ((ConstraintLayout) hVar.f44996e).setOnClickListener(null);
        }
    }

    public final void setDataModel(@NotNull c cVar) {
        b bVar;
        cVar.getClass();
        Boolean bool = this.f84253g;
        boolean z = cVar.f84285a;
        boolean zE = Intrinsics.e(bool, Boolean.valueOf(z));
        setSelected(z);
        this.b = cVar.f84291h;
        setTabImage(cVar.f84290g);
        this.f84253g = Boolean.valueOf(z);
        if (!zE && (bVar = this.b) != null) {
            bVar.a(isSelected());
        }
        a(false);
    }

    public final void setOnSelectionChanged(b bVar) {
        this.b = bVar;
    }

    public final void setStartMargin(int i2) {
        DlsTextView dlsTextView = (DlsTextView) this.f84248a.b;
        ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(i2, marginLayoutParams.topMargin, marginLayoutParams.getMarginEnd(), marginLayoutParams.bottomMargin);
        dlsTextView.setLayoutParams(marginLayoutParams);
    }

    public final void setTabImage(@NotNull in.swiggy.android.dls.imageloading.e eVar) {
        eVar.getClass();
        String str = eVar.f45173a;
        boolean zT = StringsKt.T(str);
        in.swiggy.android.dls.databinding.h hVar = this.f84248a;
        if (zT) {
            in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y((ImageCard) hVar.f44994c, 8, false);
            return;
        }
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y((ImageCard) hVar.f44994c, 0, false);
        ImageCard imageCard = (ImageCard) hVar.f44994c;
        in.swiggy.android.dls.imageloading.h hVar2 = eVar.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        o6.w(imageCard, gVar, hVar2.b(j4.d(imageCard, gVar, hVar2, str).height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release());
    }

    public final void setTabLabel(@NotNull String str) {
        str.getClass();
        ((DlsTextView) this.f84248a.b).setText(str);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!isSelected());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StackedWidgetImageSquareTab(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ StackedWidgetImageSquareTab(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
