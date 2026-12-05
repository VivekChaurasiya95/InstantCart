package in.swiggy.android.dogallery.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.m2;
import androidx.databinding.h;
import com.bumptech.glide.d;
import in.swiggy.android.dash.tracking.map.i;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dogallery.c;
import in.swiggy.android.dogallery.databinding.l;
import in.swiggy.android.dogallery.f;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DineoutToolbarV2 extends Toolbar {
    public static final /* synthetic */ int V = 0;
    public final l U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutToolbarV2(Context context) {
        super(context);
        context.getClass();
        this.U = (l) h.d(LayoutInflater.from(context), f.layout_dineout_toolbar_v2, this, true, null);
        setNavigationIcon((Drawable) null);
        d();
        m2 m2Var = this.t;
        m2Var.f760h = false;
        m2Var.f757e = 0;
        m2Var.f754a = 0;
        m2Var.f758f = 0;
        m2Var.b = 0;
    }

    public final void setFavoriteBg(int i2) {
        View view;
        l lVar = this.U;
        if (lVar == null || (view = lVar.x) == null) {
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
        l lVar = this.U;
        if (lVar == null || (appCompatImageView = lVar.y) == null) {
            return;
        }
        appCompatImageView.setOnClickListener(onClickListener);
    }

    public final void setNavigationUpImageBg(int i2) {
        AppCompatImageView appCompatImageView;
        l lVar = this.U;
        if (lVar == null || (appCompatImageView = lVar.y) == null) {
            return;
        }
        appCompatImageView.setBackgroundResource(i2);
    }

    public final void setShareBg(int i2) {
        AppCompatImageView appCompatImageView;
        l lVar = this.U;
        if (lVar == null || (appCompatImageView = lVar.z) == null) {
            return;
        }
        appCompatImageView.setBackgroundResource(i2);
    }

    public final void setShareClickListener(@NotNull io.reactivex.functions.a aVar) {
        AppCompatImageView appCompatImageView;
        aVar.getClass();
        l lVar = this.U;
        if (lVar == null || (appCompatImageView = lVar.z) == null) {
            return;
        }
        appCompatImageView.setOnClickListener(new a(aVar, 1));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
        DlsTextView dlsTextView;
        DlsTextView dlsTextView2;
        DlsTextView dlsTextView3;
        boolean zA0 = d.a0(charSequence);
        l lVar = this.U;
        if (zA0) {
            if (lVar != null && (dlsTextView3 = lVar.B) != null) {
                dlsTextView3.setVisibility(8);
            }
        } else if (lVar != null && (dlsTextView = lVar.B) != null) {
            dlsTextView.setVisibility(0);
        }
        if (lVar != null && (dlsTextView2 = lVar.B) != null) {
            dlsTextView2.setText(charSequence);
        }
        setContentDescription(null);
    }

    public final void setSubtitleColor(@NotNull TextColor textColor) {
        DlsTextView dlsTextView;
        textColor.getClass();
        l lVar = this.U;
        if (lVar == null || (dlsTextView = lVar.B) == null) {
            return;
        }
        dlsTextView.setTextColor(textColor);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(@NotNull CharSequence charSequence) {
        DlsTextView dlsTextView;
        charSequence.getClass();
        l lVar = this.U;
        if (lVar != null && (dlsTextView = lVar.A) != null) {
            dlsTextView.setText(charSequence);
        }
        setContentDescription(null);
    }

    public final void setTitleColor(@NotNull TextColor textColor) {
        DlsTextView dlsTextView;
        textColor.getClass();
        l lVar = this.U;
        if (lVar == null || (dlsTextView = lVar.A) == null) {
            return;
        }
        dlsTextView.setTextColor(textColor);
    }

    public final void setViewMenuTVClickListener(@NotNull io.reactivex.functions.a aVar) {
        TextButton textButton;
        aVar.getClass();
        l lVar = this.U;
        if (lVar == null || (textButton = lVar.C) == null) {
            return;
        }
        textButton.setOnClickListener(new a(aVar, 0));
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        if (i2 != 0 && getVisibility() == 0) {
            com.swiggy.gandalf.widgets.v2.h.g(animate().translationY(-getResources().getDimensionPixelSize(c.action_bar_size))).setListener(new i(this, i2, 1)).setDuration(300L).getClass();
        } else if (i2 != 0 || getVisibility() == 0) {
            super.setVisibility(i2);
        } else {
            setTranslationY(-getResources().getDimensionPixelSize(c.action_bar_size));
            animate().translationY(b.DEFAULT_ASPECT_RATIO).setInterpolator(new AccelerateInterpolator()).setListener(new in.swiggy.android.dash.timeline.list.viewModel.a(this, 3)).setDuration(300L).getClass();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(int i2) {
        super.setNavigationIcon((Drawable) null);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(int i2) {
        DlsTextView dlsTextView;
        l lVar = this.U;
        if (lVar != null && (dlsTextView = lVar.A) != null) {
            dlsTextView.setText(i2);
        }
        setContentDescription(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutToolbarV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.U = (l) h.d(LayoutInflater.from(context), f.layout_dineout_toolbar_v2, this, true, null);
        setNavigationIcon((Drawable) null);
        d();
        m2 m2Var = this.t;
        m2Var.f760h = false;
        m2Var.f757e = 0;
        m2Var.f754a = 0;
        m2Var.f758f = 0;
        m2Var.b = 0;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(int i2) {
        String string = getResources().getString(i2);
        string.getClass();
        setSubtitle(string);
    }
}
