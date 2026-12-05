package in.swiggy.dls.im.componentkit.stackedWidget;

import android.R;
import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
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
public final class StackedWidgetImageProgressBarTab extends FrameLayout implements Checkable {
    public static final /* synthetic */ int q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.snackbar.helpers.c f84235a;
    public final in.swiggy.android.instamart.databinding.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f84236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextColor f84237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextColor f84238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f84239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f84240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f84241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f84242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f84243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObjectAnimator f84244k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f84245l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextStyleV2 f84246m;
    public TextStyleV2 n;
    public TextStyleV2 o;
    public TextStyleV2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedWidgetImageProgressBarTab(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f84235a = new in.swiggy.dls.componentkit.snackbar.helpers.c(9);
        LayoutInflater.from(context).inflate(in.swiggy.dls.im.componentkit.e.im_ck_stacked_widget_image_progress_bar_tab, this);
        int i2 = in.swiggy.dls.im.componentkit.d.image_end_barrier;
        if (((Barrier) com.facebook.appevents.c.u(this, i2)) != null) {
            i2 = in.swiggy.dls.im.componentkit.d.progress_bar_layout;
            ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
            if (constraintLayout != null) {
                i2 = in.swiggy.dls.im.componentkit.d.tab_circle_image;
                CircleImageView circleImageView = (CircleImageView) com.facebook.appevents.c.u(this, i2);
                if (circleImageView != null) {
                    i2 = in.swiggy.dls.im.componentkit.d.tab_image;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                    if (appCompatImageView != null) {
                        i2 = in.swiggy.dls.im.componentkit.d.tab_progress_bar;
                        ProgressBar progressBar = (ProgressBar) com.facebook.appevents.c.u(this, i2);
                        if (progressBar != null) {
                            i2 = in.swiggy.dls.im.componentkit.d.tab_subtitle;
                            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                            if (dlsTextView != null) {
                                i2 = in.swiggy.dls.im.componentkit.d.tab_text;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                if (dlsTextView2 != null) {
                                    i2 = in.swiggy.dls.im.componentkit.d.tab_text_container;
                                    if (((LinearLayout) com.facebook.appevents.c.u(this, i2)) != null) {
                                        this.b = new in.swiggy.android.instamart.databinding.c(this, constraintLayout, circleImageView, appCompatImageView, progressBar, dlsTextView, dlsTextView2);
                                        TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                        this.f84237d = textColor;
                                        this.f84238e = textColor;
                                        this.f84239f = "";
                                        this.f84240g = "";
                                        this.f84241h = "";
                                        this.f84242i = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
                                        this.f84245l = 5000L;
                                        TextStyleV2 textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                                        this.f84246m = textStyleV2;
                                        this.n = textStyleV2;
                                        TextStyleV2 textStyleV3 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                                        this.o = textStyleV3;
                                        this.p = textStyleV3;
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    private final AppCompatImageView getActiveImageView() {
        boolean z = this.f84243j;
        in.swiggy.android.instamart.databinding.c cVar = this.b;
        return z ? (CircleImageView) cVar.f53525d : (AppCompatImageView) cVar.f53526e;
    }

    public final void a() {
        in.swiggy.android.instamart.databinding.c cVar = this.b;
        DlsTextView dlsTextView = (DlsTextView) cVar.f53529h;
        DlsTextView dlsTextView2 = (DlsTextView) cVar.f53528g;
        dlsTextView.setTextColor(isSelected() ? this.f84237d : this.f84238e);
        ((DlsTextView) cVar.f53529h).setTextStyleV2(isSelected() ? this.f84246m : this.n);
        dlsTextView2.setTextColor(isSelected() ? this.f84237d : this.f84238e);
        dlsTextView2.setTextStyleV2(isSelected() ? this.o : this.p);
    }

    public final void b() {
        int color;
        int color2 = -1;
        if (isSelected()) {
            if (!StringsKt.T(this.f84239f) && !StringsKt.T(this.f84241h)) {
                GradientDrawable gradientDrawableD = x0.d(1);
                try {
                    color = Color.parseColor(this.f84239f);
                } catch (Exception unused) {
                    color = -1;
                }
                gradientDrawableD.setColor(color);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                try {
                    color2 = Color.parseColor(this.f84241h);
                } catch (Exception unused2) {
                }
                gradientDrawable.setStroke(this.f84242i, color2);
                gradientDrawable.setColor(0);
                getActiveImageView().setBackground(new LayerDrawable(new GradientDrawable[]{gradientDrawableD, gradientDrawable}));
            } else if (!StringsKt.T(this.f84239f)) {
                GradientDrawable gradientDrawableD2 = x0.d(1);
                try {
                    color2 = Color.parseColor(this.f84239f);
                } catch (Exception unused3) {
                }
                gradientDrawableD2.setColor(color2);
                getActiveImageView().setBackground(gradientDrawableD2);
            }
        } else if (!StringsKt.T(this.f84240g)) {
            AppCompatImageView activeImageView = getActiveImageView();
            GradientDrawable gradientDrawableD3 = x0.d(1);
            try {
                color2 = Color.parseColor(this.f84240g);
            } catch (Exception unused4) {
            }
            gradientDrawableD3.setColor(color2);
            activeImageView.setBackground(gradientDrawableD3);
        }
        a();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return isSelected();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        setSelected(z);
        b();
        b bVar = this.f84236c;
        if (bVar != null) {
            bVar.a(isSelected());
        }
        boolean zIsSelected = isSelected();
        in.swiggy.android.instamart.databinding.c cVar = this.b;
        if (!zIsSelected) {
            ObjectAnimator objectAnimator = this.f84244k;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            this.f84244k = null;
            ((ProgressBar) cVar.f53527f).setProgress(0);
            return;
        }
        long j2 = this.f84245l;
        ObjectAnimator objectAnimator2 = this.f84244k;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        ((ProgressBar) cVar.f53527f).setProgress(0);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt((ProgressBar) cVar.f53527f, "progress", 0, 100);
        objectAnimatorOfInt.setDuration(j2);
        objectAnimatorOfInt.start();
        this.f84244k = objectAnimatorOfInt;
    }

    public final void setClickListener(Function0<Unit> function0) {
        in.swiggy.android.instamart.databinding.c cVar = this.b;
        if (function0 == null) {
            cVar.b.setOnClickListener(null);
        } else {
            cVar.b.setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(27, function0));
            cVar.b.setStateListAnimator(AnimatorInflater.loadStateListAnimator(getContext(), in.swiggy.android.dls.e.scale_down_on_press));
        }
    }

    public final void setDataModel(@NotNull c cVar) {
        cVar.getClass();
        setSelected(cVar.f84285a);
        this.f84243j = cVar.f84292i;
        b bVar = cVar.f84291h;
        this.f84236c = bVar;
        this.f84237d = cVar.b;
        this.f84238e = cVar.f84286c;
        this.f84239f = cVar.f84287d;
        this.f84240g = cVar.f84288e;
        this.f84241h = cVar.f84289f;
        bVar.a(isSelected());
        b();
        setTabImage(cVar);
    }

    public final void setProgressBarStyleConfig(a aVar) {
        if (aVar == null) {
            return;
        }
        this.f84245l = aVar.f84278a;
        int i2 = aVar.b;
        in.swiggy.android.instamart.databinding.c cVar = this.b;
        if (i2 > 0) {
            int i3 = (int) (i2 * getResources().getDisplayMetrics().density);
            ProgressBar progressBar = (ProgressBar) cVar.f53527f;
            ViewGroup.LayoutParams layoutParams = progressBar.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams.height = i3;
                progressBar.setLayoutParams(layoutParams);
            }
        }
        float f2 = aVar.f84281e;
        float f3 = aVar.f84282f;
        float f4 = aVar.f84284h;
        float f5 = aVar.f84283g;
        float[] fArr = {f2, f2, f3, f3, f4, f4, f5, f5};
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(fArr);
        gradientDrawable.setColor(aVar.f84279c);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadii(fArr);
        gradientDrawable2.setColor(aVar.f84280d);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, new ClipDrawable(gradientDrawable2, 8388611, 1)});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        ((ProgressBar) cVar.f53527f).setProgressDrawable(layerDrawable);
    }

    public final void setStartMargin(int i2) {
        setPadding(i2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    public final void setTabFontStyles(d dVar) {
        if (dVar == null) {
            return;
        }
        this.f84246m = dVar.f84295a;
        this.n = dVar.b;
        this.o = dVar.f84296c;
        this.p = dVar.f84297d;
        a();
    }

    public final void setTabImage(@NotNull c cVar) {
        ImageView imageView;
        cVar.getClass();
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_tab_image_size);
        boolean z = cVar.f84292i;
        int i2 = cVar.f84294k;
        in.swiggy.android.instamart.databinding.c cVar2 = this.b;
        if (z) {
            if (i2 > 0) {
                CircleImageView circleImageView = (CircleImageView) cVar2.f53525d;
                ViewGroup.LayoutParams layoutParams = circleImageView.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                } else {
                    layoutParams.width = i2;
                    layoutParams.height = i2;
                    circleImageView.setLayoutParams(layoutParams);
                }
            }
            AppCompatImageView appCompatImageView = (AppCompatImageView) cVar2.f53526e;
            imageView = (CircleImageView) cVar2.f53525d;
            appCompatImageView.setVisibility(8);
            imageView.setVisibility(0);
        } else {
            ((AppCompatImageView) cVar2.f53526e).setClipToOutline(true);
            imageView = (AppCompatImageView) cVar2.f53526e;
        }
        in.swiggy.android.dls.imageloading.e eVar = cVar.f84290g;
        eVar.f45174c.a(eVar.b.b(dimensionPixelSize, dimensionPixelSize, eVar.f45173a), imageView, this.f84235a);
    }

    public final void setTabLabel(@NotNull String str) {
        str.getClass();
        ((DlsTextView) this.b.f53529h).setText(str);
    }

    public final void setTabSubtitle(String str) {
        in.swiggy.android.instamart.databinding.c cVar = this.b;
        if (str == null || StringsKt.T(str)) {
            ((DlsTextView) cVar.f53528g).setVisibility(8);
        } else {
            ((DlsTextView) cVar.f53528g).setVisibility(0);
            ((DlsTextView) cVar.f53528g).setText(str);
        }
    }

    public final void setTabWidth(int i2) {
        if (i2 > 0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(i2, -2);
            }
            layoutParams.width = i2;
            setLayoutParams(layoutParams);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!isSelected());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StackedWidgetImageProgressBarTab(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ StackedWidgetImageProgressBarTab(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
