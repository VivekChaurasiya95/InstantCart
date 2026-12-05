package in.swiggy.dls.im.componentkit.stackedWidget;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.view.CircleImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class StackedWidgetImageTab extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f84254m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.view.recycler.c f84255a;
    public final in.swiggy.android.dls.databinding.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f84256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextColor f84257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextColor f84258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f84259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f84260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f84261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LayerDrawable f84262i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public GradientDrawable f84263j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f84264k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f84265l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedWidgetImageTab(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f84255a = new in.swiggy.dls.componentkit.view.recycler.c(9);
        LayoutInflater.from(context).inflate(in.swiggy.dls.im.componentkit.e.im_ck_stacked_widget_image_tab, this);
        int i2 = in.swiggy.dls.im.componentkit.d.image_barrier;
        if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
            i2 = in.swiggy.dls.im.componentkit.d.root_layout;
            ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
            if (constraintLayout != null) {
                i2 = in.swiggy.dls.im.componentkit.d.tab_circle_image;
                CircleImageView circleImageView = (CircleImageView) com.facebook.appevents.c.u(this, i2);
                if (circleImageView != null) {
                    i2 = in.swiggy.dls.im.componentkit.d.tab_image;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                    if (appCompatImageView != null) {
                        i2 = in.swiggy.dls.im.componentkit.d.tab_text;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                        if (dlsTextView != null) {
                            this.b = new in.swiggy.android.dls.databinding.e(this, constraintLayout, circleImageView, appCompatImageView, dlsTextView, 8);
                            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                            this.f84257d = textColor;
                            this.f84258e = textColor;
                            this.f84259f = "";
                            this.f84260g = "";
                            this.f84261h = "";
                            this.f84264k = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
                            return;
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    private final AppCompatImageView getActiveImageView() {
        boolean z = this.f84265l;
        in.swiggy.android.dls.databinding.e eVar = this.b;
        return z ? (CircleImageView) eVar.f44985d : (AppCompatImageView) eVar.f44986e;
    }

    public final void a() {
        int color;
        int color2 = -1;
        if (isSelected()) {
            if (!StringsKt.T(this.f84259f) && !StringsKt.T(this.f84261h)) {
                LayerDrawable layerDrawable = this.f84262i;
                if (layerDrawable == null) {
                    GradientDrawable gradientDrawableD = x0.d(1);
                    try {
                        color = Color.parseColor(this.f84259f);
                    } catch (Exception unused) {
                        color = -1;
                    }
                    gradientDrawableD.setColor(color);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(1);
                    try {
                        color2 = Color.parseColor(this.f84261h);
                    } catch (Exception unused2) {
                    }
                    gradientDrawable.setStroke(this.f84264k, color2);
                    gradientDrawable.setColor(0);
                    LayerDrawable layerDrawable2 = new LayerDrawable(new GradientDrawable[]{gradientDrawableD, gradientDrawable});
                    this.f84262i = layerDrawable2;
                    layerDrawable = layerDrawable2;
                }
                getActiveImageView().setBackground(layerDrawable);
            } else if (!StringsKt.T(this.f84259f)) {
                GradientDrawable gradientDrawableD2 = x0.d(1);
                try {
                    color2 = Color.parseColor(this.f84259f);
                } catch (Exception unused3) {
                }
                gradientDrawableD2.setColor(color2);
                getActiveImageView().setBackground(gradientDrawableD2);
            }
        } else if (!StringsKt.T(this.f84260g)) {
            GradientDrawable gradientDrawableD3 = this.f84263j;
            if (gradientDrawableD3 == null) {
                gradientDrawableD3 = x0.d(1);
                try {
                    color2 = Color.parseColor(this.f84260g);
                } catch (Exception unused4) {
                }
                gradientDrawableD3.setColor(color2);
                this.f84263j = gradientDrawableD3;
            }
            getActiveImageView().setBackground(gradientDrawableD3);
        }
        in.swiggy.android.dls.databinding.e eVar = this.b;
        ((DlsTextView) eVar.f44987f).setTextColor(isSelected() ? this.f84257d : this.f84258e);
        ((DlsTextView) eVar.f44987f).setTextStyleV2(isSelected() ? TextStyleV2.BODY3_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_REGULAR);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return isSelected();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        setSelected(z);
        a();
        b bVar = this.f84256c;
        if (bVar != null) {
            bVar.a(isSelected());
        }
    }

    public final void setClickListener(Function0<Unit> function0) {
        in.swiggy.android.dls.databinding.e eVar = this.b;
        if (function0 == null) {
            ((ConstraintLayout) eVar.f44984c).setOnClickListener(null);
        } else {
            ((ConstraintLayout) eVar.f44984c).setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(29, function0));
            ((ConstraintLayout) eVar.f44984c).setStateListAnimator(AnimatorInflater.loadStateListAnimator(getContext(), in.swiggy.android.dls.e.scale_down_on_press));
        }
    }

    public final void setDataModel(@NotNull c cVar) {
        cVar.getClass();
        setSelected(cVar.f84285a);
        this.f84265l = cVar.f84292i;
        b bVar = cVar.f84291h;
        this.f84256c = bVar;
        this.f84257d = cVar.b;
        this.f84258e = cVar.f84286c;
        this.f84259f = cVar.f84287d;
        this.f84260g = cVar.f84288e;
        this.f84261h = cVar.f84289f;
        bVar.a(isSelected());
        if (cVar.f84293j) {
            ViewGroup.LayoutParams layoutParams = ((ConstraintLayout) this.b.f44984c).getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.gravity = 1;
            }
        }
        a();
        setTabImage(cVar);
    }

    public final void setEndMargin(int i2) {
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.b.f44986e;
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(marginLayoutParams.getMarginStart(), marginLayoutParams.topMargin, i2, marginLayoutParams.bottomMargin);
        appCompatImageView.setLayoutParams(marginLayoutParams);
    }

    public final void setOnSelectionChanged(b bVar) {
        this.f84256c = bVar;
    }

    public final void setStartMargin(int i2) {
        DlsTextView dlsTextView = (DlsTextView) this.b.f44987f;
        ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(i2, marginLayoutParams.topMargin, marginLayoutParams.getMarginEnd(), marginLayoutParams.bottomMargin);
        dlsTextView.setLayoutParams(marginLayoutParams);
    }

    public final void setTabImage(@NotNull c cVar) {
        ImageView imageView;
        cVar.getClass();
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_tab_image_size);
        boolean z = cVar.f84292i;
        in.swiggy.android.dls.databinding.e eVar = this.b;
        if (z) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) eVar.f44986e;
            imageView = (CircleImageView) eVar.f44985d;
            appCompatImageView.setVisibility(8);
            imageView.setVisibility(0);
        } else {
            ((AppCompatImageView) eVar.f44986e).setClipToOutline(true);
            imageView = (AppCompatImageView) eVar.f44986e;
        }
        in.swiggy.android.dls.imageloading.e eVar2 = cVar.f84290g;
        eVar2.f45174c.a(eVar2.b.b(dimensionPixelSize, dimensionPixelSize, eVar2.f45173a), imageView, this.f84255a);
    }

    public final void setTabLabel(@NotNull String str) {
        str.getClass();
        ((DlsTextView) this.b.f44987f).setText(str);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!isSelected());
        b bVar = this.f84256c;
        if (bVar != null) {
            bVar.a(isSelected());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StackedWidgetImageTab(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ StackedWidgetImageTab(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
