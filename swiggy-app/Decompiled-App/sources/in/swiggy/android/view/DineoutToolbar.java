package in.swiggy.android.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.m2;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import com.airbnb.lottie.b0;
import com.google.android.exoplayer2.v;
import in.swiggy.android.commonsui.view.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class DineoutToolbar extends Toolbar {
    public static final /* synthetic */ int A0 = 0;
    public final in.swiggy.android.doutils.databinding.a U;
    public boolean V;
    public in.swiggy.android.dls.c W;
    public c c0;
    public final Lazy p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutToolbar(Context context) {
        super(context);
        context.getClass();
        this.p0 = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 27));
        this.U = (in.swiggy.android.doutils.databinding.a) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.android.doutils.k.layout_dineout_toolbar, this, true, null);
        setNavigationIcon((Drawable) null);
        d();
        m2 m2Var = this.t;
        m2Var.f760h = false;
        m2Var.f757e = 0;
        m2Var.f754a = 0;
        m2Var.f758f = 0;
        m2Var.b = 0;
    }

    private final in.swiggy.dls.componentkit.util.b getFavIconHelper() {
        return (in.swiggy.dls.componentkit.util.b) this.p0.getF87262a();
    }

    public final void A(int i2, int i3) {
        in.swiggy.dls.componentkit.util.b favIconHelper = getFavIconHelper();
        if (favIconHelper != null) {
            favIconHelper.b = i2;
            favIconHelper.f82234c = i3;
        }
        in.swiggy.dls.componentkit.util.b favIconHelper2 = getFavIconHelper();
        if (favIconHelper2 != null) {
            favIconHelper2.d(this.W, this.V);
        }
    }

    public final void B() {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        DlsTextView dlsTextView;
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar != null && (dlsTextView = aVar.D) != null) {
            dlsTextView.setTextStyleV2(TextStyleV2.BODY2_NEUTRAL_BOLD);
            dlsTextView.setAllCaps(false);
            dlsTextView.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
            dlsTextView.setMaxLines(2);
            dlsTextView.setLineSpacing(in.swiggy.android.menupage.fragment.g.H(4.0f, dlsTextView.getContext().getResources()), 1.0f);
        }
        if (aVar != null && (appCompatImageView2 = aVar.y) != null) {
            appCompatImageView2.setImageTintList(ColorStateList.valueOf(getResources().getColor(in.swiggy.android.doutils.g.black)));
        }
        if (aVar != null && (appCompatImageView = aVar.A) != null) {
            appCompatImageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(in.swiggy.android.doutils.g.black)));
        }
        setShareBg(in.swiggy.android.doutils.i.bg_round_image);
        setNavigationUpImageBg(in.swiggy.android.doutils.i.bg_round_image);
    }

    public final void C(int i2) {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar != null && (appCompatImageView2 = aVar.y) != null) {
            appCompatImageView2.setVisibility(0);
        }
        if (aVar == null || (appCompatImageView = aVar.y) == null) {
            return;
        }
        appCompatImageView.setImageResource(i2);
    }

    public final void D(int i2) {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar != null && (appCompatImageView2 = aVar.A) != null) {
            appCompatImageView2.setImageDrawable(getContext().getDrawable(i2));
        }
        if (aVar == null || (appCompatImageView = aVar.A) == null) {
            return;
        }
        appCompatImageView.setVisibility(0);
    }

    public final void setDescriptionDoTextInfo(DoTextInfoV2 doTextInfoV2) {
        DlsTextView dlsTextView;
        DlsTextView dlsTextView2;
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (doTextInfoV2 == null) {
            if (aVar == null || (dlsTextView2 = aVar.C) == null) {
                return;
            }
            dlsTextView2.setVisibility(8);
            return;
        }
        if (aVar == null || (dlsTextView = aVar.C) == null) {
            return;
        }
        in.swiggy.android.menupage.fragment.g.z(dlsTextView, doTextInfoV2, true);
    }

    public final void setEnableCenterAlignment(boolean z) {
        DlsTextView dlsTextView;
        DlsTextView dlsTextView2;
        DlsTextView dlsTextView3;
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar == null) {
            return;
        }
        AppCompatImageView appCompatImageView = aVar.y;
        ConstraintLayout constraintLayout = aVar.z;
        ShimmerFrameLayout shimmerFrameLayout = aVar.B;
        View view = aVar.f10142e;
        q qVar = new q();
        qVar.g(constraintLayout);
        if (z) {
            int id = shimmerFrameLayout.getId();
            int id2 = appCompatImageView.getId();
            Resources resources = view.getResources();
            resources.getClass();
            qVar.i(id, 6, id2, 7, (int) in.swiggy.android.menupage.fragment.g.I(16, resources));
            int id3 = shimmerFrameLayout.getId();
            int id4 = aVar.A.getId();
            Resources resources2 = view.getResources();
            resources2.getClass();
            qVar.i(id3, 7, id4, 6, (int) in.swiggy.android.menupage.fragment.g.I(16, resources2));
        } else {
            int id5 = shimmerFrameLayout.getId();
            int id6 = appCompatImageView.getId();
            Resources resources3 = view.getResources();
            resources3.getClass();
            qVar.i(id5, 6, id6, 7, (int) in.swiggy.android.menupage.fragment.g.I(16, resources3));
            int id7 = shimmerFrameLayout.getId();
            int id8 = aVar.w.getId();
            Resources resources4 = view.getResources();
            resources4.getClass();
            qVar.i(id7, 7, id8, 6, (int) in.swiggy.android.menupage.fragment.g.I(24, resources4));
        }
        qVar.b(constraintLayout);
        int i2 = z ? 4 : 2;
        if (aVar != null && (dlsTextView3 = aVar.D) != null) {
            dlsTextView3.setTextAlignment(i2);
        }
        if (aVar != null && (dlsTextView2 = aVar.E) != null) {
            dlsTextView2.setTextAlignment(i2);
        }
        if (aVar == null || (dlsTextView = aVar.C) == null) {
            return;
        }
        dlsTextView.setTextAlignment(i2);
    }

    public final void setEnableTopAlignment(boolean z) {
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar == null) {
            return;
        }
        ConstraintLayout constraintLayout = aVar.z;
        AppCompatImageView appCompatImageView = aVar.y;
        q qVar = new q();
        qVar.g(constraintLayout);
        appCompatImageView.getClass();
        ShimmerFrameLayout shimmerFrameLayout = aVar.B;
        shimmerFrameLayout.getClass();
        AppCompatImageView appCompatImageView2 = aVar.A;
        appCompatImageView2.getClass();
        TextButton textButton = aVar.G;
        textButton.getClass();
        FrameLayout frameLayout = aVar.w;
        frameLayout.getClass();
        for (View view : a0.j(appCompatImageView, shimmerFrameLayout, appCompatImageView2, textButton, frameLayout)) {
            int id = (!z || Intrinsics.e(view, appCompatImageView)) ? 0 : appCompatImageView.getId();
            Integer num = z ? null : 0;
            qVar.i(view.getId(), 3, id, 3, (z && Intrinsics.e(view, appCompatImageView)) ? (int) in.swiggy.android.menupage.fragment.g.H(20.0f, aVar.f10142e.getResources()) : 0);
            if (num != null) {
                qVar.h(view.getId(), 4, num.intValue(), 4);
            } else {
                qVar.e(view.getId(), 4);
            }
        }
        qVar.b(constraintLayout);
    }

    public final void setFavoriteBg(int i2) {
        View view;
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar == null || (view = aVar.x) == null) {
            return;
        }
        view.setBackgroundResource(i2);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon((Drawable) null);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        AppCompatImageView appCompatImageView;
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar == null || (appCompatImageView = aVar.y) == null) {
            return;
        }
        appCompatImageView.setOnClickListener(onClickListener);
    }

    public final void setNavigationUpImageBg(int i2) {
        AppCompatImageView appCompatImageView;
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar == null || (appCompatImageView = aVar.y) == null) {
            return;
        }
        appCompatImageView.setBackgroundResource(i2);
    }

    public final void setShareBg(int i2) {
        AppCompatImageView appCompatImageView;
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar == null || (appCompatImageView = aVar.A) == null) {
            return;
        }
        appCompatImageView.setBackgroundResource(i2);
    }

    public final void setShareClickListener(@NotNull io.reactivex.functions.a aVar) {
        AppCompatImageView appCompatImageView;
        aVar.getClass();
        in.swiggy.android.doutils.databinding.a aVar2 = this.U;
        if (aVar2 == null || (appCompatImageView = aVar2.A) == null) {
            return;
        }
        appCompatImageView.setOnClickListener(new in.swiggy.android.dogallery.views.a(aVar, 4));
    }

    public final void setSubTitleDoTextInfo(DoTextInfoV2 doTextInfoV2) {
        in.swiggy.android.doutils.databinding.a aVar;
        DlsTextView dlsTextView;
        if (doTextInfoV2 == null || (aVar = this.U) == null || (dlsTextView = aVar.E) == null) {
            return;
        }
        in.swiggy.android.menupage.fragment.g.z(dlsTextView, doTextInfoV2, true);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
        DlsTextView dlsTextView;
        DlsTextView dlsTextView2;
        DlsTextView dlsTextView3;
        boolean zA0 = com.bumptech.glide.d.a0(charSequence);
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (zA0) {
            if (aVar != null && (dlsTextView3 = aVar.E) != null) {
                dlsTextView3.setVisibility(8);
            }
        } else if (aVar != null && (dlsTextView = aVar.E) != null) {
            dlsTextView.setVisibility(0);
        }
        if (aVar != null && (dlsTextView2 = aVar.E) != null) {
            dlsTextView2.setText(charSequence);
        }
        setContentDescription(null);
    }

    public final void setSubtitleColor(@NotNull TextColor textColor) {
        DlsTextView dlsTextView;
        textColor.getClass();
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar == null || (dlsTextView = aVar.E) == null) {
            return;
        }
        dlsTextView.setTextColor(textColor);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(@NotNull CharSequence charSequence) {
        DlsTextView dlsTextView;
        charSequence.getClass();
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar != null && (dlsTextView = aVar.D) != null) {
            dlsTextView.setText(charSequence);
        }
        setContentDescription(null);
    }

    public final void setTitleColor(@NotNull TextColor textColor) {
        DlsTextView dlsTextView;
        textColor.getClass();
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar == null || (dlsTextView = aVar.D) == null) {
            return;
        }
        dlsTextView.setTextColor(textColor);
    }

    public final void setTitleDlsTheme(@NotNull ThemeType themeType) {
        DlsTextView dlsTextView;
        themeType.getClass();
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar == null || (dlsTextView = aVar.D) == null) {
            return;
        }
        dlsTextView.C(themeType);
    }

    public final void setTitleDoTextInfo(DoTextInfoV2 doTextInfoV2) {
        in.swiggy.android.doutils.databinding.a aVar;
        DlsTextView dlsTextView;
        if (doTextInfoV2 == null || (aVar = this.U) == null || (dlsTextView = aVar.D) == null) {
            return;
        }
        in.swiggy.android.menupage.fragment.g.z(dlsTextView, doTextInfoV2, true);
    }

    public final void setTitleSubTitleSpacing(float f2) {
        DlsTextView dlsTextView;
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar == null || (dlsTextView = aVar.D) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.bottomMargin = (int) in.swiggy.android.menupage.fragment.g.H(f2, dlsTextView.getContext().getResources());
        dlsTextView.setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.airbnb.lottie.a0, in.swiggy.android.view.c] */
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
    public final void setToolbarIconTint(final int i2) {
        final DLSLottieAnimationView dLSLottieAnimationView;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i2);
        colorStateListValueOf.getClass();
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar != null && (appCompatImageView2 = aVar.y) != null) {
            appCompatImageView2.setImageTintList(colorStateListValueOf);
        }
        if (aVar != null && (appCompatImageView = aVar.A) != null) {
            appCompatImageView.setImageTintList(colorStateListValueOf);
        }
        if (aVar == null || (dLSLottieAnimationView = aVar.F) == 0) {
            return;
        }
        c cVar = this.c0;
        if (cVar != null) {
            dLSLottieAnimationView.f13960l.remove(cVar);
        }
        ?? r1 = new com.airbnb.lottie.a0() { // from class: in.swiggy.android.view.c
            @Override // com.airbnb.lottie.a0
            public final void a(com.airbnb.lottie.j jVar) {
                int i3 = DineoutToolbar.A0;
                dLSLottieAnimationView.e(new com.airbnb.lottie.model.e("**", "00002.png"), b0.I, new v(i2, 4));
            }
        };
        this.c0 = r1;
        dLSLottieAnimationView.d(r1);
    }

    public final void setViewMenuTVClickListener(@NotNull io.reactivex.functions.a aVar) {
        TextButton textButton;
        aVar.getClass();
        in.swiggy.android.doutils.databinding.a aVar2 = this.U;
        if (aVar2 == null || (textButton = aVar2.G) == null) {
            return;
        }
        textButton.setOnClickListener(new in.swiggy.android.dogallery.views.a(aVar, 5));
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        if (i2 != 0 && getVisibility() == 0) {
            com.swiggy.gandalf.widgets.v2.h.g(animate().translationY(-getResources().getDimensionPixelSize(in.swiggy.android.doutils.h.action_bar_size))).setListener(new in.swiggy.android.dash.tracking.map.i(this, i2, 3)).setDuration(300L).getClass();
        } else if (i2 != 0 || getVisibility() == 0) {
            super.setVisibility(i2);
        } else {
            setTranslationY(-getResources().getDimensionPixelSize(in.swiggy.android.doutils.h.action_bar_size));
            animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setInterpolator(new AccelerateInterpolator()).setListener(new in.swiggy.android.dash.timeline.list.viewModel.a(this, 7)).setDuration(300L).getClass();
        }
    }

    public final void y() {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        DlsTextView dlsTextView;
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar != null && (dlsTextView = aVar.D) != null) {
            dlsTextView.setTextStyleV2(TextStyleV2.HEADER_H4_BIGGER);
            dlsTextView.setAllCaps(true);
            dlsTextView.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
            dlsTextView.setMaxLines(2);
            dlsTextView.setLineSpacing(in.swiggy.android.menupage.fragment.g.H(4.0f, dlsTextView.getContext().getResources()), 1.0f);
        }
        if (aVar != null && (appCompatImageView2 = aVar.y) != null) {
            appCompatImageView2.setImageTintList(ColorStateList.valueOf(getResources().getColor(in.swiggy.android.doutils.g.white)));
        }
        if (aVar != null && (appCompatImageView = aVar.A) != null) {
            appCompatImageView.setImageTintList(ColorStateList.valueOf(getResources().getColor(in.swiggy.android.doutils.g.white)));
        }
        setNavigationUpImageBg(in.swiggy.android.doutils.i.bg_round_drak);
        setShareBg(in.swiggy.android.doutils.i.bg_round_drak);
    }

    public final void z(boolean z, in.swiggy.android.dls.c cVar, boolean z2) {
        View view;
        FrameLayout frameLayout;
        AppCompatImageView appCompatImageView;
        FrameLayout frameLayout2;
        this.V = z;
        this.W = cVar;
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (!z2) {
            if (aVar != null && (frameLayout2 = aVar.w) != null) {
                frameLayout2.setVisibility(8);
            }
            if (aVar == null || (appCompatImageView = aVar.A) == null) {
                return;
            }
            appCompatImageView.setVisibility(8);
            return;
        }
        if (cVar == null) {
            if (aVar == null || (frameLayout = aVar.w) == null) {
                return;
            }
            frameLayout.setVisibility(8);
            return;
        }
        in.swiggy.dls.componentkit.util.b favIconHelper = getFavIconHelper();
        if (favIconHelper != null) {
            favIconHelper.e(cVar, z);
        }
        in.swiggy.dls.componentkit.util.b favIconHelper2 = getFavIconHelper();
        if (favIconHelper2 != null) {
            favIconHelper2.f(in.swiggy.android.menupage.fragment.g.H(1.0f, (aVar == null || (view = aVar.f10142e) == null) ? null : view.getResources()), cVar);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(int i2) {
        super.setNavigationIcon((Drawable) null);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(int i2) {
        DlsTextView dlsTextView;
        in.swiggy.android.doutils.databinding.a aVar = this.U;
        if (aVar != null && (dlsTextView = aVar.D) != null) {
            dlsTextView.setText(i2);
        }
        setContentDescription(null);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(int i2) {
        String string = getResources().getString(i2);
        string.getClass();
        setSubtitle(string);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutToolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.p0 = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 27));
        this.U = (in.swiggy.android.doutils.databinding.a) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.android.doutils.k.layout_dineout_toolbar, this, true, null);
        setNavigationIcon((Drawable) null);
        d();
        m2 m2Var = this.t;
        m2Var.f760h = false;
        m2Var.f757e = 0;
        m2Var.f754a = 0;
        m2Var.f758f = 0;
        m2Var.b = 0;
    }
}
