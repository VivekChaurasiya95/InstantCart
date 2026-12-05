package in.swiggy.android.services;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.ContextThemeWrapper;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.view.SwiggyToolbar;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Toolbar f64394a;
    public final WeakHashMap b = new WeakHashMap();

    public h(Toolbar toolbar) {
        if (toolbar != null) {
            this.f64394a = toolbar;
        } else {
            com.google.gson.internal.c.t("Toolbar is necessary to create UIComponentService");
            throw null;
        }
    }

    public final void a() {
        Toolbar toolbar = this.f64394a;
        if (toolbar instanceof SwiggyToolbar) {
            toolbar.getClass();
            ((SwiggyToolbar) toolbar).W.w.setVisibility(8);
        }
    }

    public final void b(View.OnClickListener onClickListener) {
        this.f64394a.setNavigationOnClickListener(onClickListener);
    }

    public final void c(int i2) {
        Toolbar toolbar = this.f64394a;
        SwiggyToolbar swiggyToolbar = toolbar instanceof SwiggyToolbar ? (SwiggyToolbar) toolbar : null;
        if (swiggyToolbar != null) {
            swiggyToolbar.setNavigationUpButtonVisibility(i2);
        }
    }

    public final void d(int i2) {
        Toolbar toolbar = this.f64394a;
        if (toolbar instanceof SwiggyToolbar) {
            toolbar.getClass();
            SwiggyToolbar swiggyToolbar = (SwiggyToolbar) toolbar;
            Resources resources = toolbar.getContext().getResources();
            swiggyToolbar.setSearchIconEndMargin(resources != null ? resources.getDimensionPixelSize(i2) : 0);
        }
    }

    public final void e(io.reactivex.functions.a aVar) {
        Toolbar toolbar = this.f64394a;
        if (toolbar instanceof SwiggyToolbar) {
            ((SwiggyToolbar) toolbar).setSearchNavigationClickListener(aVar);
        }
    }

    public final void f(TextColor textColor) {
        textColor.getClass();
        Toolbar toolbar = this.f64394a;
        if (toolbar instanceof SwiggyToolbar) {
            toolbar.getClass();
            ((SwiggyToolbar) toolbar).setTextColor(textColor);
        }
    }

    public final void g(TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        Toolbar toolbar = this.f64394a;
        if (toolbar instanceof SwiggyToolbar) {
            toolbar.getClass();
            ((SwiggyToolbar) toolbar).setTextStyle(textStyleV2);
        }
    }

    public final void h(String str) {
        this.f64394a.setTitle(str);
    }

    public final void i(int i2) {
        Toolbar toolbar = this.f64394a;
        toolbar.setBackgroundColor(toolbar.getContext().getColor(in.swiggy.android.commonsui.ui.f.white100));
        toolbar.getMenu().clear();
        toolbar.m(i2);
        toolbar.setOnMenuItemClickListener(new g(this, new boolean[]{false}));
    }

    public final void j() {
        Toolbar toolbar = this.f64394a;
        if (toolbar instanceof SwiggyToolbar) {
            ((SwiggyToolbar) toolbar).D();
        }
    }

    public final void k(int i2) {
        Toolbar toolbar = this.f64394a;
        if (toolbar instanceof SwiggyToolbar) {
            toolbar.getClass();
            ((SwiggyToolbar) toolbar).B(i2);
        }
    }

    public final void l(ThemeType themeType) {
        themeType.getClass();
        Toolbar toolbar = this.f64394a;
        if (toolbar instanceof SwiggyToolbar) {
            toolbar.getClass();
            SwiggyToolbar swiggyToolbar = (SwiggyToolbar) toolbar;
            if (themeType == ThemeType.DINEOUT_LIGHT || themeType == ThemeType.DINEOUT_DARK) {
                TypedArray typedArrayObtainStyledAttributes = new ContextThemeWrapper(swiggyToolbar.W.z.getContext(), themeType == ThemeType.DINEOUT_DARK ? q.Theme_Swiggy_Dineout_Dark : q.Theme_Swiggy_Dineout_Light).obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.textColorHighestEmphasis, in.swiggy.android.dls.f.textColorHighEmphasis});
                try {
                    int color = typedArrayObtainStyledAttributes.getColor(0, 0);
                    int color2 = typedArrayObtainStyledAttributes.getColor(1, 0);
                    swiggyToolbar.W.I.setTextColor(color);
                    swiggyToolbar.W.H.setTextColor(color2);
                    swiggyToolbar.W.y.setTextColor(color2);
                    swiggyToolbar.W.A.setImageTintList(ColorStateList.valueOf(color2));
                    swiggyToolbar.W.B.setImageTintList(ColorStateList.valueOf(color2));
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            }
            swiggyToolbar.W.G.C(themeType);
        }
    }
}
