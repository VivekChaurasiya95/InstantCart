package in.swiggy.android.mxn.bindingadapters;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ObservableField;
import com.google.android.material.card.MaterialCardView;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.componentkit.scenes.CountDownTimerComponent;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f58299a = in.swiggy.android.mxn.k.tag_section_intro_sticky_callback;
    public static final int b = in.swiggy.android.mxn.k.tag_section_intro_sticky_alpha;

    public static final void a(AppCompatImageView appCompatImageView, int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        if (i2 <= 0) {
            i2 = -2;
        }
        layoutParams.width = i2;
        if (i3 <= 0) {
            i3 = -2;
        }
        layoutParams.height = i3;
        appCompatImageView.setLayoutParams(layoutParams);
        appCompatImageView.requestLayout();
    }

    public static final void b(AppCompatImageView appCompatImageView) {
        Object tag = appCompatImageView.getTag(in.swiggy.android.mxn.k.tag_appcompat_image_layout_size_binding);
        a aVar = tag instanceof a ? (a) tag : null;
        if (aVar != null) {
            aVar.b.y3(aVar);
            aVar.f58291c.y3(aVar);
        }
        appCompatImageView.setTag(in.swiggy.android.mxn.k.tag_appcompat_image_layout_size_binding, null);
        Object tag2 = appCompatImageView.getTag(in.swiggy.android.mxn.k.tag_appcompat_image_layout_size_detach_listener);
        View.OnAttachStateChangeListener onAttachStateChangeListener = tag2 instanceof View.OnAttachStateChangeListener ? (View.OnAttachStateChangeListener) tag2 : null;
        if (onAttachStateChangeListener != null) {
            appCompatImageView.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            appCompatImageView.setTag(in.swiggy.android.mxn.k.tag_appcompat_image_layout_size_detach_listener, null);
        }
    }

    public static final ViewStub c(View view) {
        Object failure;
        view.getClass();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                try {
                    kotlin.k kVar = Result.b;
                    failure = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                String str = (String) failure;
                if ((childAt instanceof ViewStub) && Intrinsics.e(str, "countdown_timer_stub")) {
                    return (ViewStub) childAt;
                }
                childAt.getClass();
                ViewStub viewStubC = c(childAt);
                if (viewStubC != null) {
                    return viewStubC;
                }
            }
        }
        return null;
    }

    public static final void d(View view, in.swiggy.dls.componentkit.scenes.b bVar) {
        ObservableField observableFieldO0;
        view.getClass();
        in.swiggy.dls.componentkit.scenes.datamodel.f fVar = (bVar == null || (observableFieldO0 = bVar.o0()) == null) ? null : (in.swiggy.dls.componentkit.scenes.datamodel.f) observableFieldO0.b;
        if (fVar == null) {
            CountDownTimerComponent countDownTimerComponent = (CountDownTimerComponent) view.findViewWithTag("countdown_timer_component");
            if (countDownTimerComponent != null) {
                countDownTimerComponent.setVisibility(8);
                return;
            }
            return;
        }
        CountDownTimerComponent countDownTimerComponent2 = (CountDownTimerComponent) view.findViewWithTag("countdown_timer_component");
        if (countDownTimerComponent2 == null) {
            ViewStub viewStubC = c(view);
            if (viewStubC != null) {
                View viewInflate = viewStubC.inflate();
                CountDownTimerComponent countDownTimerComponent3 = viewInflate instanceof CountDownTimerComponent ? (CountDownTimerComponent) viewInflate : null;
                if (countDownTimerComponent3 != null) {
                    countDownTimerComponent3.setTag("countdown_timer_component");
                }
                countDownTimerComponent2 = countDownTimerComponent3;
            } else {
                countDownTimerComponent2 = (CountDownTimerComponent) view.findViewById(in.swiggy.dls.componentkit.g.countdown_timer_component);
                if (countDownTimerComponent2 == null) {
                    return;
                } else {
                    countDownTimerComponent2.setTag("countdown_timer_component");
                }
            }
        }
        if (countDownTimerComponent2 != null) {
            countDownTimerComponent2.setVisibility(0);
            countDownTimerComponent2.setDataModel(fVar);
            countDownTimerComponent2.f81941e = bVar.n0();
            countDownTimerComponent2.e();
            Integer numF = bVar.F();
            if (numF != null) {
                countDownTimerComponent2.setImageWidth(numF.intValue());
            }
        }
    }

    public static final void e(ViewGroup viewGroup, boolean z, in.swiggy.android.mxn.grid.nativemxn.u uVar, Function0 function0) {
        int color;
        viewGroup.getClass();
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(in.swiggy.android.mxn.k.grid_footer_stub);
        View viewFindViewById = viewGroup.findViewById(in.swiggy.android.mxn.k.grid_footer_container);
        if (!z) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
                return;
            }
            return;
        }
        if (viewFindViewById == null && viewStub != null && viewStub.getParent() != null) {
            try {
                viewFindViewById = viewStub.inflate();
            } catch (IllegalStateException unused) {
                viewFindViewById = viewGroup.findViewById(in.swiggy.android.mxn.k.grid_footer_container);
            }
        }
        if (viewFindViewById != null) {
            DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
            androidx.databinding.z zVarL = androidx.databinding.z.l(viewFindViewById);
            if (zVarL == null) {
                zVarL = androidx.databinding.h.a(viewFindViewById);
            }
            if (zVarL != null) {
                zVarL.N(225, uVar);
            }
            if (zVarL != null) {
                zVarL.j();
            }
            if (function0 != null) {
                viewFindViewById.setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(9, function0));
            }
            Context context = viewFindViewById.getContext();
            context.getClass();
            String str = null;
            in.swiggy.android.mxn.usecase.a aVar = uVar != null ? (in.swiggy.android.mxn.usecase.a) uVar.D3.getF87262a() : null;
            try {
                Resources.Theme theme = context.getTheme();
                theme.getClass();
                color = context.getColor(kotlin.jvm.internal.m.O(theme, in.swiggy.android.dls.f.colorPrimary));
            } catch (Exception unused2) {
                color = -16777216;
            }
            if (aVar != null) {
                try {
                    str = (String) aVar.f60080j.b;
                    if (str != null && !StringsKt.T(str)) {
                        color = Color.parseColor(str);
                    }
                } catch (Exception unused3) {
                }
            } else if (str != null) {
                color = Color.parseColor(str);
            }
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(color);
            colorStateListValueOf.getClass();
            TextView textView = (TextView) viewFindViewById.findViewById(in.swiggy.android.mxn.k.footer_cta_text);
            if (textView != null) {
                TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                androidx.work.impl.utils.a.m(textView, textStyleV2);
                textView.setIncludeFontPadding(false);
                Context context2 = textView.getContext();
                context2.getClass();
                Resources resources = textView.getResources();
                resources.getClass();
                float fD = androidx.work.impl.utils.a.d(textStyleV2, context2, resources) - (textView.getPaint().getFontMetricsInt().descent - textView.getPaint().getFontMetricsInt().ascent);
                if (fD < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fD = 0.0f;
                }
                textView.setLineSpacing(fD, 1.0f);
                textView.setTextColor(color);
            }
            AppCompatImageView appCompatImageView = (AppCompatImageView) viewFindViewById.findViewById(in.swiggy.android.mxn.k.footer_cta_image1);
            if (appCompatImageView != null) {
                appCompatImageView.setImageTintList(colorStateListValueOf);
            }
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) viewFindViewById.findViewById(in.swiggy.android.mxn.k.footer_cta_image2);
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageTintList(colorStateListValueOf);
            }
            viewFindViewById.setVisibility(0);
        }
    }

    public static final void f(Drawable drawable, ImageView imageView, String str) {
        imageView.getClass();
        if (str == null || StringsKt.T(str)) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            ((ViewGroup.MarginLayoutParams) eVar).width = imageView.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_12dp);
            imageView.setLayoutParams(eVar);
            imageView.setImageDrawable(drawable);
            return;
        }
        in.swiggy.android.commonsui.glide.e eVar2 = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext().getApplicationContext());
        eVar2.getClass();
        in.swiggy.android.commonsui.glide.d dVarJ0 = (in.swiggy.android.commonsui.glide.d) eVar2.l().Y(str);
        dVarJ0.getClass();
        if (drawable != null) {
            dVarJ0 = dVarJ0.o0(drawable).j0(drawable);
            dVarJ0.getClass();
        }
        in.swiggy.android.commonsui.glide.d dVarF0 = dVarJ0.e0(new in.swiggy.android.commonsui.utils.dls.b(str, imageView, imageView.getContext())).f0(new in.swiggy.android.commonsui.glide.b());
        com.bumptech.glide.load.resource.drawable.d dVar = new com.bumptech.glide.load.resource.drawable.d();
        dVar.f15532a = new androidx.appcompat.widget.a(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, false);
        dVarF0.s0(dVar).a0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public static final void g(DlsTextView dlsTextView, boolean z) {
        dlsTextView.getClass();
        dlsTextView.setAllCaps(z);
    }

    public static final void h(View view, Drawable drawable) {
        view.getClass();
        if (drawable != null) {
            view.setBackground(drawable);
        }
    }

    public static final void i(MaterialCardView materialCardView, in.swiggy.dls.componentkit.scenes.datamodel.h hVar) {
        materialCardView.getClass();
        if (hVar == null) {
            materialCardView.setForeground(null);
            materialCardView.setLayerType(0, null);
            return;
        }
        in.swiggy.dls.componentkit.scenes.datamodel.k kVar = hVar.b;
        if (kVar != null) {
            in.swiggy.dls.componentkit.scenes.datamodel.j jVar = kVar.f81973c;
            in.swiggy.dls.componentkit.scenes.datamodel.j jVar2 = kVar.b;
            in.swiggy.dls.componentkit.scenes.datamodel.j jVar3 = kVar.f81974d;
            in.swiggy.dls.componentkit.scenes.datamodel.j jVar4 = kVar.f81972a;
            float fC = kotlin.comparisons.b.c(new float[]{jVar3.b, jVar2.b, jVar.b}, jVar4.b);
            if (fC > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                int[] iArr = {com.facebook.appevents.internal.e.Q(jVar.f81971a, 0), com.facebook.appevents.internal.e.Q(jVar4.f81971a, 0), com.facebook.appevents.internal.e.Q(jVar3.f81971a, 0), com.facebook.appevents.internal.e.Q(jVar2.f81971a, 0)};
                Context context = materialCardView.getContext();
                context.getClass();
                float f2 = fC * context.getResources().getDisplayMetrics().density;
                com.google.android.material.shape.o shapeAppearanceModel = materialCardView.getShapeAppearanceModel();
                shapeAppearanceModel.getClass();
                materialCardView.setForeground(new in.swiggy.android.dochatbot.shimmer.c(f2, iArr, shapeAppearanceModel));
                materialCardView.setLayerType(2, null);
                return;
            }
        }
        materialCardView.setForeground(null);
        materialCardView.setLayerType(0, null);
    }
}
