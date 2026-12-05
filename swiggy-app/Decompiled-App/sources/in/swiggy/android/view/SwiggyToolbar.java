package in.swiggy.android.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.m2;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes7.dex */
public class SwiggyToolbar extends Toolbar {
    public static final /* synthetic */ int c0 = 0;
    public final ObservableField U;
    public boolean V;
    public in.swiggy.android.viewutils.databinding.a W;

    public SwiggyToolbar(Context context) {
        super(context);
        this.U = new ObservableField("");
        this.V = false;
        A(context, null);
    }

    public final void A(Context context, AttributeSet attributeSet) {
        this.W = (in.swiggy.android.viewutils.databinding.a) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.android.viewutils.g.v2_view_swiggy_toolbar, this, true, null);
        setNavigationIcon((Drawable) null);
        d();
        m2 m2Var = this.t;
        m2Var.f760h = false;
        m2Var.f757e = 0;
        m2Var.f754a = 0;
        m2Var.f758f = 0;
        m2Var.b = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, in.swiggy.android.viewutils.i.SwiggyToolbar);
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.viewutils.i.SwiggyToolbar_titleTextAppearance)) {
                setTitleTextAppearance(typedArrayObtainStyledAttributes.getResourceId(in.swiggy.android.viewutils.i.SwiggyToolbar_titleTextAppearance, in.swiggy.android.commonsui.ui.o.TextStyleToolbarTitle));
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.viewutils.i.SwiggyToolbar_subtitleTextAppearance)) {
                setSubtitleTextAppearance(typedArrayObtainStyledAttributes.getResourceId(in.swiggy.android.viewutils.i.SwiggyToolbar_subtitleTextAppearance, in.swiggy.android.commonsui.ui.o.TextStyleToolbarSubTitle));
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.viewutils.i.SwiggyToolbar_navigationUpButtonIconAppearance)) {
                setNavigationUpButtonIconAppearance(typedArrayObtainStyledAttributes.getResourceId(in.swiggy.android.viewutils.i.SwiggyToolbar_navigationUpButtonIconAppearance, in.swiggy.android.commonsui.ui.o.DefaultBackButtonIconAppearance));
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.viewutils.i.SwiggyToolbar_showToolbarDivider)) {
                boolean z = typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.viewutils.i.SwiggyToolbar_showToolbarDivider, false);
                in.swiggy.android.viewutils.databinding.a aVar = this.W;
                if (z) {
                    aVar.w.setVisibility(0);
                } else {
                    aVar.w.setVisibility(8);
                }
            }
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.viewutils.i.SwiggyToolbar_animateWhenVisibilityChanged)) {
                setAnimateWhenVisibilityChanged(typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.viewutils.i.SwiggyToolbar_animateWhenVisibilityChanged, false));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.U.z(new in.swiggy.android.mvvm.viewmodels.j(this, 14));
    }

    public final void B(int i2) {
        this.W.A.setImageDrawable(getContext().getDrawable(i2));
        this.W.A.setVisibility(0);
    }

    public final void C(boolean z, boolean z2) {
        in.swiggy.android.viewutils.databinding.a aVar = this.W;
        if (z) {
            aVar.z.setBackgroundColor(getResources().getColor(in.swiggy.android.commonsui.ui.f.white100));
        } else if (z2) {
            aVar.z.setBackgroundColor(getResources().getColor(in.swiggy.android.commonsui.ui.f.slate_101));
        } else {
            aVar.z.setBackgroundColor(getResources().getColor(in.swiggy.android.commonsui.ui.f.black100));
        }
    }

    public final void D() {
        this.W.G.setVisibility(0);
        this.W.I.setVisibility(8);
        this.W.G.setVisibility(0);
        this.W.I.setVisibility(8);
    }

    public void setAnimateWhenVisibilityChanged(boolean z) {
        this.V = z;
    }

    public void setContainerLeftPadding(int i2) {
        ShimmerFrameLayout shimmerFrameLayout = this.W.C;
        shimmerFrameLayout.setPadding(i2, shimmerFrameLayout.getPaddingTop(), this.W.C.getPaddingRight(), this.W.C.getPaddingBottom());
    }

    public void setContentDescription(String str) {
        ObservableField observableField = this.U;
        if (str != null) {
            observableField.f(str);
            return;
        }
        observableField.f(((Object) this.W.I.getText()) + "," + ((Object) this.W.H.getText()));
    }

    public void setContentLoading(boolean z) {
        this.W.C.setContentLoading(z);
        if (z) {
            return;
        }
        setContentDescription((String) null);
    }

    public void setDividerVisibility(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        in.swiggy.android.viewutils.databinding.a aVar = this.W;
        if (zBooleanValue) {
            aVar.w.setVisibility(0);
        } else {
            aVar.w.setVisibility(8);
        }
    }

    public void setHeaderContentDescription(CharSequence charSequence) {
        this.W.x.setContentDescription(charSequence);
    }

    public void setNavigationClickListener(io.reactivex.functions.a aVar) {
        this.W.y.setOnClickListener(new in.swiggy.android.dogallery.views.a(aVar, 7));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon((Drawable) null);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        this.W.y.setOnClickListener(onClickListener);
    }

    public void setNavigationUpButtonIconAppearance(int i2) {
        try {
            this.W.y.setTextAppearance(getContext(), i2);
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(i2, in.swiggy.android.commonsui.ui.p.IconTextView);
            if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.IconTextView_fontIcon)) {
                this.W.y.setFontIcon(typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.IconTextView_fontIcon, 11));
            }
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th) {
            w.l("SwiggyToolbar", th);
            w.l("SwiggyToolbar", th);
        }
    }

    public void setNavigationUpButtonVisibility(int i2) {
        this.W.y.setVisibility(i2);
    }

    public void setSearchIconEndMargin(int i2) {
        ((ViewGroup.MarginLayoutParams) this.W.A.getLayoutParams()).rightMargin = i2;
    }

    public void setSearchIconEndPadding(int i2) {
        AppCompatImageView appCompatImageView = this.W.A;
        appCompatImageView.setPadding(appCompatImageView.getPaddingLeft(), this.W.A.getPaddingTop(), i2, this.W.A.getPaddingBottom());
    }

    public void setSearchNavigationClickListener(io.reactivex.functions.a aVar) {
        this.W.A.setOnClickListener(new in.swiggy.android.dogallery.views.a(aVar, 8));
    }

    public void setShareClickListener(io.reactivex.functions.a aVar) {
        this.W.B.setOnClickListener(new in.swiggy.android.dogallery.views.a(aVar, 9));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
        boolean zA0 = com.bumptech.glide.d.a0(charSequence);
        in.swiggy.android.viewutils.databinding.a aVar = this.W;
        if (zA0) {
            aVar.H.setVisibility(8);
        } else {
            aVar.H.setVisibility(0);
        }
        this.W.H.setText(charSequence);
        setContentDescription((String) null);
    }

    public void setSubtitleColorOfToolbar(int i2) {
        this.W.H.setTextColor(i2);
    }

    public void setSubtitleIcon(int i2) {
        this.W.D.setImageDrawable(getContext().getDrawable(i2));
        this.W.D.setVisibility(0);
    }

    public void setSubtitleIconTint(int i2) {
        this.W.D.setImageTintList(ColorStateList.valueOf(i2));
    }

    public void setSubtitleTextAppearance(int i2) {
        this.W.H.setTextAppearance(i2);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitleTextColor(int i2) {
        int iD = com.facebook.appevents.codeless.i.D(getContext().getTheme(), i2);
        if (iD > 0) {
            this.W.H.setTextColor(ColorStateList.valueOf(getContext().getColor(iD)));
        }
    }

    public void setSubtitleTopMargin(int i2) {
        ((ViewGroup.MarginLayoutParams) this.W.H.getLayoutParams()).topMargin = i2;
    }

    public void setTextColor(TextColor textColor) {
        this.W.G.setTextColor(textColor);
    }

    public void setTextStyle(TextStyleV2 textStyleV2) {
        this.W.G.setTextStyleV2(textStyleV2);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
        this.W.I.setText(charSequence);
        this.W.G.setText(charSequence);
        setContentDescription((String) null);
    }

    public void setTitleAllCaps(boolean z) {
        this.W.I.setAllCaps(z);
    }

    public void setTitleCopyable(boolean z) {
        this.W.I.setTextIsSelectable(z);
    }

    public void setTitleTextAppearance(int i2) {
        this.W.I.setTextAppearance(i2);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleTextColor(int i2) {
        int iD = com.facebook.appevents.codeless.i.D(getContext().getTheme(), i2);
        if (iD > 0) {
            this.W.I.setTextColor(ColorStateList.valueOf(getContext().getColor(iD)));
        }
    }

    public void setTitleTextColorOfToolbar(int i2) {
        this.W.I.setTextColor(i2);
    }

    public void setToolbarItemClickListener(io.reactivex.functions.a aVar) {
        this.W.E.setOnClickListener(new in.swiggy.android.dogallery.views.a(aVar, 6));
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        if (this.V && i2 != 0 && getVisibility() == 0) {
            com.swiggy.gandalf.widgets.v2.h.g(animate().translationY(-getResources().getDimensionPixelSize(in.swiggy.android.viewutils.d.action_bar_size))).setListener(new in.swiggy.android.dash.tracking.map.i(this, i2, 4)).setDuration(300L);
            return;
        }
        if (!this.V || i2 != 0 || getVisibility() == 0) {
            super.setVisibility(i2);
        } else {
            setTranslationY(-getResources().getDimensionPixelSize(in.swiggy.android.viewutils.d.action_bar_size));
            animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setInterpolator(new AccelerateInterpolator()).setListener(new in.swiggy.android.dash.timeline.list.viewModel.a(this, 8)).setDuration(300L);
        }
    }

    public final void z() {
        this.W.C.a();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(int i2) {
        super.setNavigationIcon((Drawable) null);
    }

    public void setTextStyle(TextStyle textStyle) {
        this.W.G.setTextStyle(textStyle);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(int i2) {
        this.W.I.setText(i2);
        this.W.G.setText(i2);
        setContentDescription((String) null);
    }

    public SwiggyToolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.U = new ObservableField("");
        this.V = false;
        A(context, attributeSet);
    }

    public SwiggyToolbar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.U = new ObservableField("");
        this.V = false;
        A(context, attributeSet);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(int i2) {
        setSubtitle(getResources().getString(i2));
    }
}
